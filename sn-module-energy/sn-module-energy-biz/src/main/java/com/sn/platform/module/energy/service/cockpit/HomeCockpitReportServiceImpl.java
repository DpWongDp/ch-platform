package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.HomeEnergyStatisticsRespVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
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
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

    public List<HomeEnergyStatisticsRespVO> statisticsYearValue(Integer energyType){
        //数据准备
        List<HomeEnergyStatisticsRespVO> energyDataList = new ArrayList<>();
        LocalDateTime[] dateTimes = LocalDateTimeUtils.last12months();
        Set<String> indexNameList = Set.of();
        if (EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            //电
            //获取设备
            List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyTypeEnum.ELECTRICITY.getValue()));
            //获取产品
            if (CollUtil.isEmpty(deviceList)){
                return energyDataList;
            }
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).toList()).getCheckedData();
            if(CollUtil.isEmpty(productList)){
                return energyDataList;
            }
            //获取索引
            indexNameList = esUtils.indexNames(productList.stream()
                    .map(product -> String.valueOf(product.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        }else if (EnergyTypeEnum.WATER.getValue().equals(energyType)){
            //水
            //获取设备
            List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyTypeEnum.WATER.getValue()));
            //获取产品
            if (CollUtil.isEmpty(deviceList)){
                return energyDataList;
            }
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).toList()).getCheckedData();
            if(CollUtil.isEmpty(productList)){
                return energyDataList;
            }
            //获取索引
            indexNameList = esUtils.indexNames(productList.stream()
                    .map(product -> String.valueOf(product.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        }
        //聚合查询
        if(CollUtil.isNotEmpty(indexNameList)){
            //构建查询条件
            LambdaEsQueryWrapper<ElectricMeterDocument> wrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNameList.toArray(new String[0]))
                    .between(ElectricMeterDocument::getCollectionTime,
                            LocalDateTimeUtils.getTimestamp(dateTimes[0]),
                            LocalDateTimeUtils.getTimestamp(dateTimes[1]));
            //构建聚合条件
            SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(wrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogramAggregation")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime)))
                            .calendarInterval(DateHistogramInterval.MONTH)
                            .minDocCount(0)
                            .timeZone(ZoneId.of("Asia/Shanghai"))
                            .extendedBounds(
                                    new LongBounds(
                                            LocalDateTimeUtils.getTimestamp(dateTimes[0]),
                                            LocalDateTimeUtils.getTimestamp(dateTimes[1]))
                            )
                            .subAggregation(AggregationBuilders
                                    .sum("sumValue")
                                    .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                            )
            );
            wrapper.setSearchSourceBuilder(searchSourceBuilder);
            //执行查询
            try{
                SearchResponse response = electricMeterMapper.search(wrapper);
                Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
                ParsedDateHistogram dateHistogramAggregation = (ParsedDateHistogram) aggregationMap.get("dateHistogramAggregation");
                if (ObjectUtil.isEmpty(dateHistogramAggregation)){
                    return energyDataList;
                }
                for (Histogram.Bucket bucket : dateHistogramAggregation.getBuckets()){

                    String time = bucket.getKeyAsString();
                    HomeEnergyStatisticsRespVO energyStatisticsRespVO = HomeEnergyStatisticsRespVO.builder()
                            .label(time)
                            .value(BigDecimal.valueOf(((ParsedSum) bucket.getAggregations().get("sumValue")).getValue()))
                            .build();
                    energyDataList.add(energyStatisticsRespVO);
                }
            }catch (Exception e){
                log.error("[statisticsYearValue]-日期直方图信息获取失败，异常信息为：{}",e.getMessage());
                throw exception("总能耗获取失败");
            }
        }
        return energyDataList;
    }

}
