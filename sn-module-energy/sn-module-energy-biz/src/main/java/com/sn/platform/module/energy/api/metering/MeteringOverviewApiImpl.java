package com.sn.platform.module.energy.api.metering;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyUsageOverViewDTO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.enums.DateIntervalEnum;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.cockpit.CockpitReportOperator;
import com.sn.platform.module.energy.utils.CalUtils;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.AggregatorFactories;
import org.elasticsearch.search.aggregations.BucketOrder;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 能耗概览API
 *
 * @author LLD
 * @date 2024/1/12
 */
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeteringOverviewApiImpl implements MeteringOverviewApi {

    private final LocationMapper locationMapper;
    private final LocationDeviceRelationMapper locationDeviceRelationMapper;
    private final DeviceApi deviceApi;
    private final CockpitReportOperator cockpitReportOperator;
    private final DeviceLevelMapper deviceLevelMapper;
    private final EsUtils esUtils;
    private final ElectricMeterMapper electricMeterMapper;
    private final WaterMeterMapper waterMeterMapper;
    private final GasMeterMapper gasMeterMapper;

    public MeteringOverviewApiImpl(LocationMapper locationMapper, LocationDeviceRelationMapper locationDeviceRelationMapper,
                                   DeviceApi deviceApi, CockpitReportOperator cockpitReportOperator, DeviceLevelMapper deviceLevelMapper,
                                   EsUtils esUtils, ElectricMeterMapper electricMeterMapper, WaterMeterMapper waterMeterMapper, GasMeterMapper gasMeterMapper) {
        this.locationMapper = locationMapper;
        this.locationDeviceRelationMapper = locationDeviceRelationMapper;
        this.deviceApi = deviceApi;
        this.cockpitReportOperator = cockpitReportOperator;
        this.deviceLevelMapper = deviceLevelMapper;
        this.esUtils = esUtils;
        this.electricMeterMapper = electricMeterMapper;
        this.waterMeterMapper = waterMeterMapper;
        this.gasMeterMapper = gasMeterMapper;
    }

    @Override
    public CommonResult<List<EnergyUsageOverViewDTO>> getTimeEnergyUsage(Integer energyType,
                                                                         LocalDateTime startTime,
                                                                         LocalDateTime endTime,
                                                                         Long tenantId) {
        if (ObjectUtil.isNotNull(tenantId)) {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(tenantId);
        } else {
            TenantContextHolder.setIgnore(true);
        }

        List<DeviceLevelDO> parentLevels = deviceLevelMapper.selectList(new LambdaQueryWrapper<DeviceLevelDO>()
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, energyType));

        // 获取设备Ids
        Set<String> deviceIds = parentLevels.stream().map(DeviceLevelDO::getDeviceId).collect(Collectors.toSet());
        if (CollUtil.isEmpty(deviceIds)) {
            log.warn("没有找到需要查询的设备ID");
            return CommonResult.success(Collections.emptyList());
        }
        List<DeviceRespDTO> deviceRespList = deviceApi.getDeviceListByIds(deviceIds).getCheckedData();

        // 根据设备类型直接获取对应索引名
        Set<String> indexNames;
        switch (EnergyTypeConstants.ofKey(energyType)) {
            case ELECT -> indexNames = esUtils.indexNamesToElectric(deviceRespList.stream()
                    .map(DeviceRespDTO::getProductId).collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            case WATER -> indexNames = esUtils.indexNamesToWater(deviceRespList.stream()
                    .map(DeviceRespDTO::getProductId).collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            case GAS -> indexNames = esUtils.indexNamesToGas(deviceRespList.stream()
                    .map(DeviceRespDTO::getProductId).collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            default -> indexNames = null;
        };

        if (ArrayUtil.isEmpty(indexNames) || indexNames.isEmpty()) {
            log.warn("没有找到需要查询的设备索引");
            return CommonResult.success(Collections.emptyList());
        }

        return CommonResult.success(countEnergyUsage(deviceRespList.stream().map(DeviceRespDTO::getId).collect(Collectors.toSet()),
                indexNames.toArray(String[]::new), LocalDateTimeUtils.getTimestamp(startTime),
                LocalDateTimeUtils.getTimestamp(endTime), energyType));
    }

    /**
     * 按天查询能源使用量
     * @param deviceIds 设备ids
     * @param indexNames 索引
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param energyType 能源类型
     * @return 结果
     */
    private List<EnergyUsageOverViewDTO> countEnergyUsage(Set<String> deviceIds, String[] indexNames, Long startTime,
                                  Long endTime, Integer energyType) {
        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexNames);
        queryWrapper.in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
        queryWrapper.between(ElectricMeterDocument::getTimestamp, startTime, endTime);

        final String dateHist = "date_hist";
        final String sumValue = "sum_value";
        final String sumCost = "sum_cost";
        final String maxTimestamp = "max_timestamp";

        ParsedDateHistogram dateHistogram = null;
        switch (EnergyTypeConstants.ofKey(energyType)) {
            case ELECT -> {
                SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
                subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
                subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));
                subAggregations.addAggregator(AggregationBuilders.topHits(maxTimestamp)
                        .sort(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)), SortOrder.DESC)
                        .size(1));

                DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                        .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                        .order(BucketOrder.key(true))
                        .calendarInterval(CalUtils.getDateHistogramInterval("1d"))
                        .timeZone(ZoneId.of("Asia/Shanghai"))
                        .subAggregations(subAggregations)
                        .extendedBounds(new LongBounds(startTime, endTime));
                searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);
                queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);

                dateHistogram = searchResponse.getAggregations().get(dateHist);
            }
            case WATER -> {
                SearchSourceBuilder searchSourceBuilder = waterMeterMapper.getSearchSourceBuilder(queryWrapper);

                AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
                subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
                subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));
                subAggregations.addAggregator(AggregationBuilders.topHits(maxTimestamp)
                        .sort(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)), SortOrder.DESC)
                        .size(1));

                DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                        .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                        .order(BucketOrder.key(true))
                        .calendarInterval(CalUtils.getDateHistogramInterval("1d"))
                        .timeZone(ZoneId.of("Asia/Shanghai"))
                        .subAggregations(subAggregations)
                        .extendedBounds(new LongBounds(startTime, endTime));
                searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);
                queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                SearchResponse searchResponse = waterMeterMapper.search(queryWrapper);

                dateHistogram = searchResponse.getAggregations().get(dateHist);
            }
            case GAS -> {
                SearchSourceBuilder searchSourceBuilder = gasMeterMapper.getSearchSourceBuilder(queryWrapper);

                AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
                subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
                subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));
                subAggregations.addAggregator(AggregationBuilders.topHits(maxTimestamp)
                        .sort(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)), SortOrder.DESC)
                        .size(1));

                DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                        .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                        .order(BucketOrder.key(true))
                        .calendarInterval(CalUtils.getDateHistogramInterval("1d"))
                        .timeZone(ZoneId.of("Asia/Shanghai"))
                        .subAggregations(subAggregations)
                        .extendedBounds(new LongBounds(startTime, endTime));
                searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);
                queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                SearchResponse searchResponse = gasMeterMapper.search(queryWrapper);

                dateHistogram = searchResponse.getAggregations().get(dateHist);
            }
            default -> log.debug("default");
        }
        DateTimeFormatter formatter = DateIntervalEnum.getCustomFormatter("dd");
        return dateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = (dh.getDocCount() == 0)
                            ? BigDecimal.ZERO
                            : Optional.of(dh.getAggregations())
                            .map(agg -> ((ParsedSum) agg.get(sumValue)))
                            .map(ParsedSum::getValue)
                            .map(BigDecimal::valueOf)
                            .orElse(BigDecimal.ZERO)
                            .setScale(2, RoundingMode.HALF_UP);
                    EnergyUsageOverViewDTO dto = new EnergyUsageOverViewDTO();
                    dto.setName(_time);
                    dto.setUsage(_value);
                    return dto;
                })
                .toList();
    }

    @Override
    @TenantIgnore
    public CommonResult<List<EnergyUsageOverViewDTO>> getBuildingEnergyUsage(Integer energyType,
                                                                             LocalDateTime startTime,
                                                                             LocalDateTime endTime) {
        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getParentId, 0L)
        );

        // 2. 遍历园区下计算用量
        List<EnergyUsageOverViewDTO> result = new ArrayList<>();

        for (LocationDO parentLocation : parentLocations) {
            // 2.1 获取该园区下的区域用能配置关联关系
            List<LocationDeviceRelationDO> devices = locationDeviceRelationMapper.selectList(
                    new LambdaQueryWrapper<LocationDeviceRelationDO>()
                            .eq(LocationDeviceRelationDO::getType, energyType)
                            .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                result.add(new EnergyUsageOverViewDTO()
                        .setName(parentLocation.getName())
                        .setUsage(BigDecimal.ZERO));
                continue;
            }

            List<String> deviceIds = devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                log.warn("没有找到需要查询的设备ID");
                return CommonResult.success(Collections.emptyList());
            }

            List<DeviceRespDTO> deviceRespList = deviceApi.getDeviceListByIds(deviceIds).getCheckedData();

            // 转换为设备编码
            List<String> deviceCodes = CollUtil.isEmpty(deviceRespList) ? Collections.emptyList() :
                    deviceRespList.stream()
                            .map(DeviceRespDTO::getDeviceCode)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());
            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

            // 2.2 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, energyType);
            if (StrUtil.isBlank(indexName)) {
                result.add(new EnergyUsageOverViewDTO()
                        .setName(parentLocation.getName())
                        .setUsage(BigDecimal.ZERO));
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(startTime),
                    LocalDateTimeUtils.getTimestamp(endTime), energyType);

            result.add(new EnergyUsageOverViewDTO()
                    .setName(parentLocation.getName())
                    .setUsage(usage));
        }

        return CommonResult.success(result);
    }


}
