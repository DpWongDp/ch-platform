package com.sn.platform.module.energy.api.metering;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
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
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.api.metering.vo.LocationEnergyUsageRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationSubitemEnergyUsageRespVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceReportReqVO;
import com.sn.platform.module.energy.api.metering.vo.SubitemDeviceBannerRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceReportReqVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.enums.DateIntervalEnum;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.cockpit.CockpitReportOperator;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceReportService;
import com.sn.platform.module.energy.service.metering.MeteringService;
import com.sn.platform.module.energy.service.subitemdevicerelation.SubitemDeviceRelationService;
import com.sn.platform.module.energy.service.subitemdevicerelation.SubitemDeviceReportService;
import com.sn.platform.module.energy.service.subitemlevel.SubitemLevelService;
import com.sn.platform.module.energy.utils.CalUtils;
import com.xingyuv.captcha.util.StringUtils;
import jakarta.annotation.Resource;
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
import java.util.stream.IntStream;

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
    private final MeteringService meteringService;
    private final SubitemLevelService subitemLevelService;
    private final SubitemDeviceRelationService subitemDeviceRelationService;
    @Resource
    private LocationDeviceReportService reportService;
    @Resource
    private SubitemDeviceReportService subitemDeviceReportService;

    public MeteringOverviewApiImpl(LocationMapper locationMapper,
                                   LocationDeviceRelationMapper locationDeviceRelationMapper,
                                   DeviceApi deviceApi,
                                   CockpitReportOperator cockpitReportOperator,
                                   DeviceLevelMapper deviceLevelMapper,
                                   EsUtils esUtils,
                                   ElectricMeterMapper electricMeterMapper,
                                   WaterMeterMapper waterMeterMapper,
                                   GasMeterMapper gasMeterMapper,
                                   MeteringService meteringService,
                                   SubitemLevelService subitemLevelService,
                                   SubitemDeviceRelationService subitemDeviceRelationService) {
        this.locationMapper = locationMapper;
        this.locationDeviceRelationMapper = locationDeviceRelationMapper;
        this.deviceApi = deviceApi;
        this.cockpitReportOperator = cockpitReportOperator;
        this.deviceLevelMapper = deviceLevelMapper;
        this.esUtils = esUtils;
        this.electricMeterMapper = electricMeterMapper;
        this.waterMeterMapper = waterMeterMapper;
        this.gasMeterMapper = gasMeterMapper;
        this.meteringService = meteringService;
        this.subitemLevelService = subitemLevelService;
        this.subitemDeviceRelationService = subitemDeviceRelationService;
    }

    @Override
    public CommonResult<EnergyTendencyDTO> countAnalysisByLocation(Long tenantId, Integer energyType) {
        if (ObjectUtil.isNotNull(tenantId)) {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(tenantId);
        } else {
            TenantContextHolder.setIgnore(true);
        }
        EnergyTendencyDTO dto = EnergyTendencyDTO.of();
        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getParentId, 0L)
        );

        // 2. 遍历园区下计算用量
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal cost = BigDecimal.ZERO;
        BigDecimal currentYear = BigDecimal.ZERO;
        BigDecimal lastYear = BigDecimal.ZERO;
        BigDecimal currentMonth = BigDecimal.ZERO;
        BigDecimal lastMonth = BigDecimal.ZERO;
        for (LocationDO parentLocation : parentLocations) {
            // 2.1 获取该园区下的区域用能配置关联关系
            List<String> deviceIds = locationDeviceRelationMapper.selectList(
                            new LambdaQueryWrapper<LocationDeviceRelationDO>()
                                    .eq(LocationDeviceRelationDO::getType, energyType)
                                    .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
                    ).stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                continue;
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
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            total = total.add(cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    null, null, energyType));

            cost = cost.add(cockpitReportOperator.calculatePeriodCost(deviceCodes, indexName,
                    null, null,null, energyType));

            // 本年
            LocalDateTime[] thisYearTime = LocalDateTimeUtils.thisYear();
            LocalDateTime[] lastYearTime = LocalDateTimeUtils.lastYear();
            currentYear = currentYear.add(cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(thisYearTime[0]), LocalDateTimeUtils.getTimestamp(thisYearTime[1]), energyType));
            lastYear = lastYear.add(cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(lastYearTime[0]), LocalDateTimeUtils.getTimestamp(lastYearTime[1]), energyType));

            // 本月
            LocalDateTime[] thisMonthTime = LocalDateTimeUtils.thisMonth();
            LocalDateTime[] lastMonthTime = LocalDateTimeUtils.lastMonth();
            currentMonth = currentMonth.add(cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(thisMonthTime[0]), LocalDateTimeUtils.getTimestamp(thisMonthTime[1]), energyType));
            lastMonth = lastMonth.add(cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(lastMonthTime[0]), LocalDateTimeUtils.getTimestamp(lastMonthTime[1]), energyType));
        }
        dto.setTotal(String.valueOf(total));
        dto.setCost(String.valueOf(cost));
        dto.setCurrentYear(String.valueOf(currentYear));
        dto.setLastYear(String.valueOf(lastYear));
        dto.setCurrentMonth(String.valueOf(currentMonth));
        dto.setLastMonth(String.valueOf(lastMonth));
        dto.setTotalY2y(String.valueOf(lastYear.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                currentYear.subtract(lastYear).multiply(BigDecimal.valueOf(100))
                        .divide(lastYear, 4, RoundingMode.HALF_UP)));
        dto.setTotalM2m(String.valueOf(lastMonth.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                currentMonth.subtract(lastMonth).multiply(BigDecimal.valueOf(100))
                        .divide(lastMonth, 4, RoundingMode.HALF_UP)));
        return CommonResult.success(dto);
    }

    @Override
    public CommonResult<List<EnergyRealTimeDTO>> meteringDeviceReport(Integer energyType) {
        DeviceLevelPageReqVO reqVO = new DeviceLevelPageReqVO();
        reqVO.setPageNo(1);
        reqVO.setPageSize(1000);
        reqVO.setType(energyType);
        PageResult<DeviceLevelRespVO> pageResult = meteringService.mixEnergyList(reqVO);
        List<DeviceLevelRespVO> list = pageResult.getList();
        List<EnergyRealTimeDTO> result = new ArrayList<>();
        list.forEach(item -> {
            EnergyRealTimeDTO dto = new EnergyRealTimeDTO();
            dto.setTotal(String.valueOf(Optional.ofNullable(item.getTotal()).orElse(BigDecimal.ZERO)));
            dto.setDeviceCode(item.getDeviceCode());
            dto.setDeviceName(item.getDeviceName());
            dto.setCreateTime(LocalDateTimeUtil.formatNormal(item.getCreateTime()));
            dto.setLocationName(StringUtils.isNotBlank(item.getSpaceName()) ? item.getSpaceName() : "");
            dto.setParentLocationName(String.valueOf(item.getTenantId()));
            result.add(dto);
        });
        return CommonResult.success(result);
    }

    @Override
    public CommonResult<BigDecimal> countByLocation(String deviceLocationCode, Integer energyType,
                                                    LocalDateTime startTime, LocalDateTime endTime) {
        TenantContextHolder.setIgnore(true);
        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getCode, deviceLocationCode)
        );

        if(CollUtil.isEmpty(parentLocations)){
            return CommonResult.success(BigDecimal.ZERO);
        }

        // 2 获取该园区下的区域用能配置关联关系
        List<String> deviceIds = locationDeviceRelationMapper.selectList(
                        new LambdaQueryWrapper<LocationDeviceRelationDO>()
                                .eq(LocationDeviceRelationDO::getType, energyType)
                                .eq(LocationDeviceRelationDO::getLocationId, parentLocations.get(0).getId())
                ).stream()
                .map(LocationDeviceRelationDO::getDeviceId)
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(deviceIds)) {
            return CommonResult.success(BigDecimal.ZERO);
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
            return CommonResult.success(BigDecimal.ZERO);
        }

        // 2.3 计算园区用能量并累加总量
        BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                LocalDateTimeUtils.getTimestamp(startTime),
                LocalDateTimeUtils.getTimestamp(endTime), energyType);

        return CommonResult.success(usage);
    }

    @Override
    public CommonResult<EnergyUsageCountDTO> countByLocationParentCode(Integer energyType,Long tenantId) {
        if (ObjectUtil.isNotNull(tenantId)) {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(tenantId);
        } else {
            TenantContextHolder.setIgnore(true);
        }
        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getParentId, 0L)
        );

        EnergyUsageCountDTO dto = new EnergyUsageCountDTO();
        // 2. 遍历园区下计算用量
        List<String> xAxisList = new ArrayList<>();
        List<BigDecimal> data = new ArrayList<>();

        for (LocationDO parentLocation : parentLocations) {
            xAxisList.add(parentLocation.getName());

            // 2.1 获取该园区下的区域用能配置关联关系
            List<String> deviceIds = locationDeviceRelationMapper.selectList(
                            new LambdaQueryWrapper<LocationDeviceRelationDO>()
                                    .eq(LocationDeviceRelationDO::getType, energyType)
                                    .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
                    ).stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                data.add(BigDecimal.ZERO);
                continue;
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
                data.add(BigDecimal.ZERO);
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    null, null, energyType);

            data.add(usage);
        }
        dto.setData(data);
        dto.setXAxisList(xAxisList);

        return CommonResult.success(dto);
    }

    @Override
    public CommonResult<List<EnergyUsageOverViewDTO>> getTimeEnergyUsage(Integer energyType, LocalDateTime startTime,
                                                                         LocalDateTime endTime,
                                                                         Long tenantId, String interval, String dateformat,
                                                                         String locationId) {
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

        if (StrUtil.isNotBlank(locationId)) {
            // 获取该位置下的设备列表
            List<DeviceTenantRespDTO> deviceTenantRespDTOList = deviceApi.getDeviceListByLocation(locationId).getCheckedData();

            // 提取设备ID列表并转换为Set
            Set<String> locationDeviceIds = deviceTenantRespDTOList.stream()
                    .map(DeviceTenantRespDTO::getId)
                    .collect(Collectors.toSet());

            // 取交集：保留同时存在于deviceIds和locationDeviceIds中的设备ID
            deviceIds.retainAll(locationDeviceIds);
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
                LocalDateTimeUtils.getTimestamp(endTime), energyType, interval, dateformat));
    }

    @Override
    public CommonResult<LocationDeviceReportRespVO> getTimeEnergyUsageForBim(Integer energyType, LocalDateTime startTime, LocalDateTime endTime, Long tenantId, String interval, String dateformat, String locationId) {
        LocationDeviceReportReqVO reqVO = LocationDeviceReportReqVO.of();
        reqVO.setType(energyType);
        reqVO.setInterval(interval);
        reqVO.setLocationId(locationId);
        reqVO.setStartTime(startTime);
        reqVO.setEndTime(endTime);
        return CommonResult.success(reportService.getDataList(reqVO));
    }

    /**
     * 按天查询能源使用量
     * @param deviceIds 设备ids
     * @param indexNames 索引
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param energyType 能源类型
     * @param interval 维度
     * @return 结果
     */
    private List<EnergyUsageOverViewDTO> countEnergyUsage(Set<String> deviceIds, String[] indexNames, Long startTime,
                                  Long endTime, Integer energyType, String interval, String dateformat) {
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
                        .calendarInterval(CalUtils.getDateHistogramInterval(interval))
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
                        .calendarInterval(CalUtils.getDateHistogramInterval(interval))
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
                        .calendarInterval(CalUtils.getDateHistogramInterval(interval))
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
        DateTimeFormatter formatter = DateIntervalEnum.getCustomFormatter(dateformat);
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

            Long startTimeStamp = null;
            Long endTimeStamp = null;
            // 2.3 计算园区用能量并累加总量
            if (ObjectUtil.isNotNull(startTime) && ObjectUtil.isNotNull(endTime)){
                startTimeStamp= LocalDateTimeUtils.getTimestamp(startTime);
                endTimeStamp = LocalDateTimeUtils.getTimestamp(endTime);
            }
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    startTimeStamp,
                    endTimeStamp, energyType);

            result.add(new EnergyUsageOverViewDTO()
                    .setName(parentLocation.getName())
                    .setUsage(usage));
        }

        return CommonResult.success(result);
    }

    @Override
    @TenantIgnore
    public CommonResult<List<EnergyUsageOverViewDTO>> getItemizationEnergyUsage(Integer energyType) {
        List<EnergyUsageOverViewDTO> result = new ArrayList<>();
        List<SubitemLevelDO> directChildren = subitemLevelService.getDirectChildren();
        for (SubitemLevelDO subitemLevelDO : directChildren) {
            List<SubitemDeviceRelationDO> subItemDeviceRelationDOS = subitemDeviceRelationService.selectAllRelatedDevices(subitemLevelDO.getId());
            List<String> deviceIdList = subItemDeviceRelationDOS.stream().map(SubitemDeviceRelationDO::getDeviceId).toList();
            if (CollUtil.isEmpty(deviceIdList)){
                result.add(new EnergyUsageOverViewDTO()
                        .setName(subitemLevelDO.getName())
                        .setUsage(BigDecimal.ZERO));
                continue;
            }
            List<DeviceRespDTO> deviceRespList = deviceApi.getDeviceListByIds(deviceIdList).getCheckedData();
            // 转换为设备编码
            List<String> deviceCodes = CollUtil.isEmpty(deviceRespList) ? Collections.emptyList() :
                    deviceRespList.stream()
                            .map(DeviceRespDTO::getDeviceCode)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());
            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

            // 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, energyType);
            if (StrUtil.isBlank(indexName)) {
                result.add(new EnergyUsageOverViewDTO()
                        .setName(subitemLevelDO.getName())
                        .setUsage(BigDecimal.ZERO));
                continue;
            }

            Long startTimeStamp = LocalDateTimeUtils.getTimestamp(LocalDateTimeUtils.beginOfMonth(LocalDateTime.now()));
            Long endTimeStamp = LocalDateTimeUtils.getTimestamp(LocalDateTimeUtils.endOfMonth(LocalDateTime.now()));
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    startTimeStamp,
                    endTimeStamp, energyType);

            result.add(new EnergyUsageOverViewDTO()
                    .setName(subitemLevelDO.getName())
                    .setUsage(usage));
        }

        // 对result根据usage进行倒序排序
        result.sort(Comparator.comparing(EnergyUsageOverViewDTO::getUsage).reversed());
        return CommonResult.success(result);
    }

    @Override
    public CommonResult<List<LocationEnergyUsageRespVO>> getBuildingEnergyLocationForBim(LocationDeviceReportReqDTO reqDTO) {
        List<String> locationIdList = reqDTO.getLocationIdList();
        List<String> locationNameList = reqDTO.getLocationNameList();

        if (CollUtil.isEmpty(locationIdList)) {
            return CommonResult.success(Collections.emptyList());
        }

        List<LocationEnergyUsageRespVO> resultList = IntStream.range(0, locationIdList.size())
                .mapToObj(i -> {
                    String locationId = locationIdList.get(i);
                    String locationName = (locationNameList != null && i < locationNameList.size())
                            ? locationNameList.get(i) : null;

                    LocationDeviceReportReqVO reqVO = LocationDeviceReportReqVO.of();
                    BeanUtil.copyProperties(reqDTO, reqVO);
                    reqVO.setLocationId(locationId);
                    reqVO.setLocationName(locationName);

                    try {
                        LocationDeviceBannerRespVO bannerRespVO = reportService.getFixedBanner(reqVO);
                        return LocationEnergyUsageRespVO.of(locationId, locationName, bannerRespVO);
                    } catch (Exception e) {
                        log.error("统计区域[{}]能源使用数据失败", locationId, e);
                        return LocationEnergyUsageRespVO.of(locationId, locationName, LocationDeviceBannerRespVO.of());
                    }
                })
                .sorted() // 使用Comparable接口的compareTo方法排序
                .collect(Collectors.toList());

        return CommonResult.success(resultList);
    }

    @Override
    public CommonResult<List<LocationSubitemEnergyUsageRespVO>> getBuildingEnergyUsageForBim(LocationDeviceReportReqDTO reqDTO) {
        List<String> locationIdList = reqDTO.getLocationIdList();
        List<String> locationNameList = reqDTO.getLocationNameList();

        if (CollUtil.isEmpty(locationIdList)) {
            return CommonResult.success(Collections.emptyList());
        }

        List<LocationSubitemEnergyUsageRespVO> resultList = IntStream.range(0, locationIdList.size())
                .mapToObj(i -> {
                    String locationId = locationIdList.get(i);
                    String locationName = (locationNameList != null && i < locationNameList.size())
                            ? locationNameList.get(i) : null;

                    SubitemDeviceReportReqVO reqVO = new SubitemDeviceReportReqVO();
                    BeanUtil.copyProperties(reqDTO, reqVO);
                    reqVO.setId(Long.valueOf(locationId));
                    reqVO.setName(locationName);
                    reqVO.setEnergyType(reqDTO.getType());

                    try {
                        SubitemDeviceBannerRespVO bannerRespVO = subitemDeviceReportService.getFixedBanner(reqVO);
                        return LocationSubitemEnergyUsageRespVO.of(locationId, locationName, bannerRespVO);
                    } catch (Exception e) {
                        log.error("统计区域[{}]分项能源使用数据失败", locationId, e);
                        return LocationSubitemEnergyUsageRespVO.of(locationId, locationName, SubitemDeviceBannerRespVO.of());
                    }
                })
                .sorted() // 使用Comparable接口的compareTo方法排序
                .collect(Collectors.toList());

        return CommonResult.success(resultList);
    }

}
