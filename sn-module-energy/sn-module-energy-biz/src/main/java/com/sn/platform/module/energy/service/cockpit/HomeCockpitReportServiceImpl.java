package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.ElectricityStatisticsVO;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.HomeEnergyStatisticsRespVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.enums.carbondataconfiguration.EnergyDeviceTypeEnum;
import com.sn.platform.module.energy.enums.metering.EnergyTypeEnum;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.Histogram;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-能效报表服务类，不需要接口类
 * @date 2024/12/26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HomeCockpitReportServiceImpl {

    @Resource
    private DeviceLevelMapper deviceLevelMapper;

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private EsUtils esUtils;

    @Resource
    private ElectricMeterMapper electricMeterMapper;

    /**
     * 统计能耗用量（水、电）
     *
     * @param energyType 能源类型
     * @return 结果
     */
    public ElectricityStatisticsVO statisticsDosage(Integer energyType) {
        ElectricityStatisticsVO vo = new ElectricityStatisticsVO();
        Date date = new Date();
        if (EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)) {
            // 电
            vo.setDayTotal(countElectricityDosage(DateUtil.beginOfDay(date), DateUtil.endOfDay(date)));
            vo.setMonthTotal(countElectricityDosage(DateUtil.beginOfMonth(date), DateUtil.endOfMonth(date)));
            vo.setYearTotal(countElectricityDosage(DateUtil.beginOfYear(date), DateUtil.endOfYear(date)));
        } else if (EnergyTypeEnum.WATER.getValue().equals(energyType)) {
            // 水
            vo.setDayTotal(countWaterDosage(DateUtil.beginOfDay(date), DateUtil.endOfDay(date)));
            vo.setMonthTotal(countWaterDosage(DateUtil.beginOfMonth(date), DateUtil.endOfMonth(date)));
            vo.setYearTotal(countWaterDosage(DateUtil.beginOfYear(date), DateUtil.endOfYear(date)));
        } else {
            throw exception("未知能源类型");
        }
        return vo;
    }

    public BigDecimal countElectricityDosage(LocalDateTime startTime, LocalDateTime endTime) {
        // 本月用电量
        List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有电表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));

        List<DeviceProductInfoDTO> productList;
        Set<String> indexNames;

        if (CollectionUtil.isNotEmpty(deviceList)) {
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();

            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            // 如果没有索引则全部赋0
            if (CollectionUtil.isNotEmpty(indexNames)) {
                SearchResponse thisMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(
                                ElectricMeterDocument::getDeviceId,
                                deviceList.stream()
                                        .map(DeviceLevelDO::getDeviceId)
                                        .filter(ObjectUtil::isNotNull)
                                        .collect(Collectors.toSet())
                        )
                        .between(ElectricMeterDocument::getCollectionTime, LocalDateTimeUtil.format(startTime, "yyyy-MM-dd HH:mm:ss"),
                                LocalDateTimeUtil.format(endTime, "yyyy-MM-dd HH:mm:ss"))
                        .sum(ElectricMeterDocument::getValue));
                return BigDecimal.valueOf(((ParsedSum) thisMonth.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal countElectricityDosage(DateTime startTime, DateTime endTime) {
        return countElectricityDosage(startTime.toLocalDateTime(), endTime.toLocalDateTime());
    }

    public BigDecimal countWaterDosage(LocalDateTime startTime, LocalDateTime endTime) {
        // 本月用水量
        List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有水表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));

        List<DeviceProductInfoDTO> productList;
        Set<String> indexNames;
        if (CollectionUtil.isNotEmpty(deviceList)) {
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();

            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            // 如果没有索引则全部赋0
            if (CollectionUtil.isNotEmpty(indexNames)) {
                SearchResponse thisMonthWater = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(
                                ElectricMeterDocument::getDeviceId,
                                deviceList.stream()
                                        .map(DeviceLevelDO::getDeviceId)
                                        .filter(ObjectUtil::isNotNull)
                                        .collect(Collectors.toSet())
                        )
                        .between(ElectricMeterDocument::getCollectionTime, LocalDateTimeUtil.format(startTime, "yyyy-MM-dd HH:mm:ss"),
                                LocalDateTimeUtil.format(endTime, "yyyy-MM-dd HH:mm:ss"))
                        .sum(ElectricMeterDocument::getValue));
                return BigDecimal.valueOf(((ParsedSum) thisMonthWater.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal countWaterDosage(DateTime startTime, DateTime endTime) {
        return countWaterDosage(startTime.toLocalDateTime(), endTime.toLocalDateTime());
    }

    public List<HomeEnergyStatisticsRespVO> statisticsValue(Integer energyType, DateHistogramInterval interval,
                                                            LocalDateTime[] dateTimes, String format) {
        // 数据准备
        List<HomeEnergyStatisticsRespVO> energyDataList = new LinkedList<>();
        Set<String> indexNameList = Set.of();
        Set<String> deviceIdList = Set.of();
        if (EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)) {
            // 电
            // 获取设备
            List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyTypeEnum.ELECTRICITY.getValue()));
            // 获取产品
            if (CollUtil.isEmpty(deviceList)) {
                return energyDataList;
            }
            // 获得设备ID
            deviceIdList = deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId)
                    .filter(ObjectUtil::isNotNull)
                    .collect(Collectors.toSet());
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getUncheckedData();
            if (CollUtil.isEmpty(productList)) {
                return energyDataList;
            }
            // 获取索引
            indexNameList = esUtils.indexNames(productList.stream()
                    .map(product -> String.valueOf(product.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeEnum.WATER.getValue().equals(energyType)) {
            // 水
            // 获取设备
            List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyTypeEnum.WATER.getValue()));
            // 获取产品
            if (CollUtil.isEmpty(deviceList)) {
                return energyDataList;
            }
            // 获得设备ID
            deviceIdList = deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId)
                    .filter(ObjectUtil::isNotNull)
                    .collect(Collectors.toSet());
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getCheckedData();
            if (CollUtil.isEmpty(productList)) {
                return energyDataList;
            }
            // 获取索引
            indexNameList = esUtils.indexNames(productList.stream()
                    .map(product -> String.valueOf(product.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        }
        // 聚合查询
        if (CollUtil.isNotEmpty(indexNameList)) {
            // 构建查询条件

            LambdaEsQueryWrapper<ElectricMeterDocument> wrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNameList.toArray(new String[0]))
                    .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                    .between(ElectricMeterDocument::getCollectionTime,
                            LocalDateTimeUtil.format(dateTimes[0], "yyyy-MM-dd HH:mm:ss"),
                            LocalDateTimeUtil.format(dateTimes[1], "yyyy-MM-dd HH:mm:ss"));
            // 构建聚合条件
            SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(wrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogramAggregation")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime)))
                            .calendarInterval(interval)
                            .minDocCount(0)
                            .extendedBounds(
                                    new LongBounds(LocalDateTimeUtil.format(dateTimes[0], "yyyy-MM-dd HH:mm:ss"),
                                            LocalDateTimeUtil.format(dateTimes[1], "yyyy-MM-dd HH:mm:ss"))
                            )
                            .subAggregation(AggregationBuilders
                                    .sum("sumValue")
                                    .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                            )
            );
            wrapper.setSearchSourceBuilder(searchSourceBuilder)
                    .orderByAsc(FieldUtils.val(ElectricMeterDocument::getCollectionTime));
            // 执行查询
            try {
                SearchResponse response = electricMeterMapper.search(wrapper);
                Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
                ParsedDateHistogram dateHistogramAggregation = (ParsedDateHistogram) aggregationMap.get("dateHistogramAggregation");
                if (ObjectUtil.isEmpty(dateHistogramAggregation)) {
                    return energyDataList;
                }
                for (Histogram.Bucket bucket : dateHistogramAggregation.getBuckets()) {
                    String time = bucket.getKeyAsString();
                    HomeEnergyStatisticsRespVO energyStatisticsRespVO = HomeEnergyStatisticsRespVO.builder()
                            .label(DateUtil.format(DateUtil.parse(time), format))
                            .value(BigDecimal.valueOf(((ParsedSum) bucket.getAggregations().get("sumValue")).getValue())
                                    .setScale(2, RoundingMode.HALF_UP))
                            .build();
                    energyDataList.add(energyStatisticsRespVO);
                }
            } catch (Exception e) {
                log.error("[statisticsYearValue]-日期直方图信息获取失败，异常信息为：{}", e.getMessage());
                throw exception("总能耗获取失败");
            }
        }
        return energyDataList;
    }

}
