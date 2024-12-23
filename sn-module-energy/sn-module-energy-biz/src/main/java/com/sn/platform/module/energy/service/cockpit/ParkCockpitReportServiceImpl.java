package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.*;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExportReqVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.dal.mysql.subitemdevicerelation.SubitemDeviceRelationMapper;
import com.sn.platform.module.energy.dal.mysql.subitemlevel.SubitemLevelMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.enums.metering.EnergyMetricTypeEnum;
import com.sn.platform.module.energy.enums.standard.StandardConstants;
import com.sn.platform.module.energy.service.standard.StandardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.CALCULATION_SCALE;
import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.DISPLAY_SCALE;


/**
 * <h1>能效驾驶舱-园区侧报表</h1>
 * 不需要接口层
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ParkCockpitReportServiceImpl {

    //等效植树 = 碳减排量 / 0.73
    private static final BigDecimal TREE_COEFFICIENT = new BigDecimal("0.73");
    // 等效标煤 = 发电量 * 0.7143
    private static final BigDecimal COAL_COEFFICIENT = new BigDecimal("0.7143");
    private final CockpitReportOperator cockpitReportOperator;
    private final LocationMapper locationMapper;
    private final LocationDeviceRelationMapper locationDeviceRelationMapper;
    private final DeviceApi deviceApi;
    private final StandardService standardService;
    private final SubitemLevelMapper subitemLevelMappers;
    private final SubitemDeviceRelationMapper subitemDeviceRelationMapper;

    /**
     * 用水用电概况
     *
     * @param reqVO 请求参数
     * @return 用水用电概况
     */
    public List<EnergyUsageOverViewVO> getEnergyUsageOverView(EnergyGroupCountReqVO reqVO) {

        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getParentId, 0L)
        );

        // 2. 遍历园区下计算用量
        List<EnergyUsageOverViewVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;


        for (LocationDO parentLocation : parentLocations) {
            // 2.1 获取该园区下的区域用能配置关联关系
            List<LocationDeviceRelationDO> devices = locationDeviceRelationMapper.selectList(
                    new LambdaQueryWrapper<LocationDeviceRelationDO>()
                            .eq(LocationDeviceRelationDO::getType, reqVO.getEnergyType())
                            .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
            );


            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<String> deviceIds = devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                log.warn("没有找到需要查询的设备ID");
                return Collections.emptyList();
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
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                    LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()), reqVO.getEnergyType());

            result.add(new EnergyUsageOverViewVO()
                    .setName(parentLocation.getName())
                    .setUsage(usage));

            totalUsage = totalUsage.add(usage);
        }

        // 3. 计算各园区用能占比
        if (totalUsage.compareTo(BigDecimal.ZERO) > 0) {
            for (EnergyUsageOverViewVO vo : result) {
                // 计算占比：用能量/总量*100，保留指定小数位
                BigDecimal proportion = vo.getUsage()
                        .divide(totalUsage, CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal("100"))
                        .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
                vo.setProportion(proportion);
            }
        }

        return result;
    }


    /**
     * 用水用电趋势
     *
     * @param reqVO 请求参数
     * @return 用能趋势数据
     */
    public List<EnergyTrendAnalysisRespVO> getEnergyTrendAnalysis(EnergyTrendRepVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2. 获取当前能源类型的单价
        BigDecimal price = cockpitReportOperator.getUnitPrice(reqVO.getEndTime(), reqVO.getEnergyType());

        // 3. 获取符合条件的一级设备
        List<String> parentDeviceCodes = cockpitReportOperator.getParentDeviceCodes(reqVO.getEnergyType());

        String firstDeviceCode = parentDeviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

        // 4. 获取索引名称
        String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
        if (StrUtil.isBlank(indexName)) {
            return Collections.emptyList();
        }

        boolean isCalculateUsage = EnergyMetricTypeEnum.USAGE.getKey().equals(reqVO.getMetricType());
        boolean isCalculateCost = EnergyMetricTypeEnum.COST.getKey().equals(reqVO.getMetricType());

        // 5. 计算每个时间段的用量和成本
        List<EnergyTrendAnalysisRespVO> result = new ArrayList<>();
        for (LocalDateTime[] timeRange : timeRanges) {
            EnergyTrendAnalysisRespVO trendVO = new EnergyTrendAnalysisRespVO()
                    .setTime(LocalDateTimeUtils.getDimensionNameOf(timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval())));

            if (ObjectUtils.isNotEmpty(reqVO.getMetricType())) {

                if (isCalculateUsage) {
                    BigDecimal currentUsage = cockpitReportOperator.calculatePeriodUsage(
                                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                    LocalDateTimeUtils.getTimestamp(timeRange[1]), reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);


                    // 计算去年同期用量
                    LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                    LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                    BigDecimal previousUsage = cockpitReportOperator.calculatePeriodUsage(
                                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                                    LocalDateTimeUtils.getTimestamp(lastYearEnd), reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                    trendVO.setCurrentUsage(currentUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                            .setPreviousUsage(previousUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));

                } else if (isCalculateCost) {
                    // 5.2 如果需要统计费用
                    BigDecimal currentCost = cockpitReportOperator.calculatePeriodCost(
                                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                    LocalDateTimeUtils.getTimestamp(timeRange[1]), price, reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                    // 计算去年同期成本
                    LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                    LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                    BigDecimal previousCost = cockpitReportOperator.calculatePeriodCost(
                                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                                    LocalDateTimeUtils.getTimestamp(lastYearEnd), price, reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                    trendVO.setCurrentCost(currentCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                            .setPreviousCost(previousCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
                }
            }

            result.add(trendVO);
        }
        return result;
    }


    /**
     * 低碳总览统计
     */
    public LowCarbonOverviewRespVO getLowCarbonOverview(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围
        try {
            List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                    reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

            LowCarbonOverviewRespVO lowCarbonOverviewRespVO = new LowCarbonOverviewRespVO()
                    .setCarbonReduction(BigDecimal.ZERO)
                    .setEquivalentTrees(BigDecimal.ZERO)
                    .setEnergySaving(BigDecimal.ZERO)
                    .setEquivalentCoal(BigDecimal.ZERO)
                    .setCostSaving(BigDecimal.ZERO);

            // 3. 遍历租户,累加各项指标
            BigDecimal totalGeneration = BigDecimal.ZERO;
            BigDecimal totalSelfUse = BigDecimal.ZERO;

            // 3.1 获取逆变器产品和设备
            List<ProductSimpleInfoDTO> inverterProducts = deviceApi.getProductListByCode(
                    DataTypeConstants.INVERTER).getCheckedData();

            if (CollUtil.isEmpty(inverterProducts)) {
                log.warn("[园区侧能效驾驶舱-低碳节能-总览]] 未找到逆变器产品列表");
                return lowCarbonOverviewRespVO;
            }

            String inverterProductId = String.valueOf(inverterProducts.get(0).getId());
            List<DeviceRespDTO> inverterDevices = deviceApi.getDeviceList(
                            DeviceQueryRespDTO.of()
                                    .setProductId(inverterProductId))
                    .getCheckedData();

            // 3.2 获取逆变器设备ID列表
            List<String> inverterDeviceIds = inverterDevices.stream()
                    .map(device -> device.getId().toString())
                    .collect(Collectors.toList());

            // 3.3 获取索引名
            String indexName = cockpitReportOperator.getPropEsIndexName(
                    inverterDevices.get(0).getId());

            // 3.4 累加发电量和自用量
            for (LocalDateTime[] timeRange : timeRanges) {
                Long startTime = LocalDateTimeUtils.getTimestamp(timeRange[0]);
                Long endTime = LocalDateTimeUtils.getTimestamp(timeRange[1]);

                // 发电量(WP)
                BigDecimal generation = cockpitReportOperator.calculatePropPeriodUsage(
                        inverterDeviceIds, indexName, startTime, endTime, DataTypeConstants.WP);
                totalGeneration = totalGeneration.add(generation);
            }

            // 4. 计算各项指标 这里暂时只统计电的碳排因子
            BigDecimal carbonFactor = cockpitReportOperator.getCarbonFactor(EnergyTypeConstants.ELECT.getKey());

            BigDecimal price = cockpitReportOperator.getUnitPrice(reqVO.getStartTime(), EnergyTypeConstants.ELECT.getKey());


            // 5. 计算碳减排相关指标
            // 碳减排量 = 发电量 * 碳排因子
            BigDecimal carbonReduction = totalGeneration.multiply(carbonFactor)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
            // 等效植树 = 碳减排量 / 0.73
            BigDecimal equivalentTrees = carbonReduction.divide(TREE_COEFFICIENT,
                    CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
            // 等效标煤 = 发电量 * 0.7143
            BigDecimal equivalentCoal = totalGeneration.multiply(COAL_COEFFICIENT)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
            // 节约费用 = 自用量 * 平均电价
            BigDecimal costSaving = totalSelfUse.multiply(price)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);


            // 6. 返回结果
            return lowCarbonOverviewRespVO
                    .setCarbonReduction(NumberUtil.nullToZero(carbonReduction).setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEquivalentTrees(NumberUtil.nullToZero(equivalentTrees).setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEquivalentCoal(NumberUtil.nullToZero(equivalentCoal).setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEnergySaving(NumberUtil.nullToZero(totalSelfUse).setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setCostSaving(costSaving.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));
        } catch (Exception e) {
            log.error("[园区侧能效驾驶舱-低碳节能-总览] 统计异常", e);
            return new LowCarbonOverviewRespVO()
                    .setCarbonReduction(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEquivalentTrees(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEquivalentCoal(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setEnergySaving(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setCostSaving(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));
        }
    }


    /**
     * 碳排分析-光伏
     */
    public PhotovoltaicStatsRespVO getPhotovoltaicStats(EnergyGroupCountReqVO reqVO) {

        log.info("[园区侧能效驾驶舱-碳排分析-光伏] 开始统计, 参数:{}", JSONUtil.toJsonStr(reqVO));

        PhotovoltaicStatsRespVO photovoltaicStatsResp = new PhotovoltaicStatsRespVO();
        // 1. 获取时间范围
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 3. 遍历租户,累加各项指标
        BigDecimal totalGeneration = BigDecimal.ZERO;
        BigDecimal totalIncome = BigDecimal.ZERO;
        int totalSiteCount = 0;
        int totalPanelCount = 0;

        // 3.1 获取逆变器产品和设备
        List<ProductSimpleInfoDTO> inverterProducts = deviceApi.getProductListByCode(
                DataTypeConstants.INVERTER).getCheckedData();
        if (CollUtil.isEmpty(inverterProducts)) {
            log.warn("[园区侧能效驾驶舱-碳排分析-光伏] 未找到逆变器产品");
            return photovoltaicStatsResp;
        }

        String inverterProductId = String.valueOf(inverterProducts.get(0).getId());
        List<DeviceRespDTO> inverterDevices = deviceApi.getDeviceList(
                        DeviceQueryRespDTO.of()
                                .setProductId(inverterProductId))
                .getCheckedData();

        // 3.2 获取光伏面板产品和设备
        List<ProductSimpleInfoDTO> panelProducts = deviceApi.getProductListByCode(
                DataTypeConstants.PHOTOVOLTAIC_PANELS_METER).getCheckedData();

        if (CollUtil.isEmpty(panelProducts)) {
            log.warn("[园区侧能效驾驶舱-碳排分析-光伏] 未找到光伏板产品");
            return photovoltaicStatsResp;
        }

        String panelProductId = CollUtil.isNotEmpty(panelProducts) ?
                String.valueOf(panelProducts.get(0).getId()) : null;
        List<DeviceRespDTO> panelDevices = CollUtil.isNotEmpty(panelProducts) ?
                deviceApi.getDeviceList(DeviceQueryRespDTO.of()
                                .setProductId(panelProductId))
                        .getCheckedData() :
                Collections.emptyList();

        // 3.3 获取逆变器设备ID列表 - 用于查询发电量和收益
        List<String> inverterDeviceIds = inverterDevices.stream()
                .map(device -> device.getId().toString())
                .collect(Collectors.toList());

        // 注: 光伏面板设备ID列表目前不需要,因为:
        // 1. 发电量(WP)来自逆变器
        // 2. 收益(ELECT)也来自逆变器
        // 3. 面板数量直接用size()统计即可
        // 如果后续需要从面板获取其他指标,再使用panelDeviceIds

        // 3.4 获取索引名
        String indexName = cockpitReportOperator.getPropEsIndexName(
                inverterDevices.get(0).getId());
        if (StrUtil.isBlank(indexName)) {
            log.warn("[园区侧能效驾驶舱-碳排分析-光伏] 未找到有效ES索引");
            return photovoltaicStatsResp;
        }

        // 3.5 累加该租户的发电量和收益
        for (LocalDateTime[] timeRange : timeRanges) {
            Long startTime = LocalDateTimeUtils.getTimestamp(timeRange[0]);
            Long endTime = LocalDateTimeUtils.getTimestamp(timeRange[1]);

            // 发电量
            BigDecimal generation = cockpitReportOperator.calculatePropPeriodUsage(
                    inverterDeviceIds, indexName, startTime, endTime, DataTypeConstants.WP);
            totalGeneration = totalGeneration.add(generation);

            // 收益
            BigDecimal income = cockpitReportOperator.calculatePropPeriodUsage(
                    inverterDeviceIds, indexName, startTime, endTime, DataTypeConstants.ELECT);
            totalIncome = totalIncome.add(income);
        }

        // 3.6 累加基础信息
        totalSiteCount += inverterDevices.size();
        totalPanelCount += panelDevices.size();

        // 4. 返回结果
        return new PhotovoltaicStatsRespVO()
                .setSiteCount(totalSiteCount)
                .setPanelCount(totalPanelCount)
                .setInstalledCapacity(BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setTotalGeneration(totalGeneration.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setTotalIncome(totalIncome.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));
    }


    /**
     * 碳排分析-充电桩
     */
    public ChargingPileStatsRespVO getChargingPileStats(EnergyGroupCountReqVO reqVO) {
        ChargingPileStatsRespVO chargingPileStatsRespVO = new ChargingPileStatsRespVO();
        // 1. 获取时间范围
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 3. 遍历租户,累加各项指标
        BigDecimal totalChargingPower = BigDecimal.ZERO;
        BigDecimal totalChargingFee = BigDecimal.ZERO;
        BigDecimal totalChargingTime = BigDecimal.ZERO;
        int totalPileCount = 0;

        // 3.1 获取充电桩产品和设备
        List<ProductSimpleInfoDTO> chargingProducts = deviceApi.getProductListByCode(
                DataTypeConstants.CHARGING_STATION_METER).getCheckedData();
        if (CollUtil.isEmpty(chargingProducts)) {
            log.warn("[园区侧能效驾驶舱-碳排分析-充电桩] 未找到充电桩产品");
            return chargingPileStatsRespVO;
        }

        String chargingProductId = String.valueOf(chargingProducts.get(0).getId());
        List<DeviceRespDTO> chargingDevices = deviceApi.getDeviceList(
                        DeviceQueryRespDTO.of()
                                .setProductId(chargingProductId))
                .getCheckedData();

        // 3.2 获取充电桩设备ID列表
        List<String> chargingDeviceIds = chargingDevices.stream()
                .map(device -> device.getId().toString())
                .collect(Collectors.toList());

        // 3.3 获取索引名
        String indexName = cockpitReportOperator.getPropEsIndexName(
                chargingDevices.get(0).getId());
        if (StrUtil.isBlank(indexName)) {
            log.warn("[园区侧能效驾驶舱-碳排分析-充电桩] 未找到充电桩ES索引");
            return chargingPileStatsRespVO;
        }

        // 3.4 累加该租户的充电量、费用和时长
        for (LocalDateTime[] timeRange : timeRanges) {
            Long startTime = LocalDateTimeUtils.getTimestamp(timeRange[0]);
            Long endTime = LocalDateTimeUtils.getTimestamp(timeRange[1]);

            // 充电量(CH_CAPACITY)
            BigDecimal chargingPower = cockpitReportOperator.calculatePropPeriodUsage(
                    chargingDeviceIds, indexName, startTime, endTime, DataTypeConstants.CH_CAPACITY);
            totalChargingPower = totalChargingPower.add(chargingPower);

            // 充电费用(CH_FEE)
            BigDecimal chargingFee = cockpitReportOperator.calculatePropPeriodUsage(
                    chargingDeviceIds, indexName, startTime, endTime, DataTypeConstants.CH_FEE);
            totalChargingFee = totalChargingFee.add(chargingFee);

            // 充电时长(CH_TIME)
            BigDecimal chargingTime = cockpitReportOperator.calculatePropPeriodUsage(
                    chargingDeviceIds, indexName, startTime, endTime, DataTypeConstants.CH_TIME);
            totalChargingTime = totalChargingTime.add(chargingTime);
        }

        // 3.5 累加设备数量
        totalPileCount += chargingDevices.size();

        // 4. 返回结果
        return new ChargingPileStatsRespVO()
                .setPileCount(totalPileCount)
                .setChargingPower(totalChargingPower.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setIncome(totalChargingFee.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setChargingDuration(totalChargingTime.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));
    }

    /**
     * 清洁能源-光伏
     */
    public List<CleanEnergyTrendRespVO> getCleanEnergyTrend(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        List<CleanEnergyTrendRespVO> result = new ArrayList<>();

        // 3. 按时间点统计数据
        for (LocalDateTime[] timeRange : timeRanges) {
            BigDecimal totalGeneration = BigDecimal.ZERO;
            BigDecimal totalSelfUse = BigDecimal.ZERO;

            // 3.1 遍历累加数据

            // 获取逆变器产品和设备
            List<ProductSimpleInfoDTO> inverterProducts = deviceApi.getProductListByCode(
                    DataTypeConstants.INVERTER).getCheckedData();
            if (CollUtil.isEmpty(inverterProducts)) {
                continue;
            }

            String inverterProductId = String.valueOf(inverterProducts.get(0).getId());
            List<DeviceRespDTO> inverterDevices = deviceApi.getDeviceList(
                            DeviceQueryRespDTO.of()
                                    .setProductId(inverterProductId))
                    .getCheckedData();

            List<String> inverterDeviceIds = inverterDevices.stream()
                    .map(device -> device.getId().toString())
                    .collect(Collectors.toList());

            String indexName = cockpitReportOperator.getPropEsIndexName(
                    inverterDevices.get(0).getId());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            Long startTime = LocalDateTimeUtils.getTimestamp(timeRange[0]);
            Long endTime = LocalDateTimeUtils.getTimestamp(timeRange[1]);

            // 发电量(WP)
            BigDecimal generation = cockpitReportOperator.calculatePropPeriodUsage(
                    inverterDeviceIds, indexName, startTime, endTime, DataTypeConstants.WP);
            totalGeneration = totalGeneration.add(generation);

            // 自用量(FAP)
            BigDecimal selfUse = cockpitReportOperator.calculatePropPeriodUsage(
                    inverterDeviceIds, indexName, startTime, endTime, DataTypeConstants.FAP);
            totalSelfUse = totalSelfUse.add(selfUse);

            // 3.2 计算售电量(发电量-自用量)
            BigDecimal gridSales = totalGeneration.subtract(totalSelfUse)
                    .max(BigDecimal.ZERO)
                    .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP);

            // 3.3 格式化时间点
            String timePoint = LocalDateTimeUtils.getDimensionNameOf(
                    timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval()));


            // 3.4 添加数据点
            result.add(new CleanEnergyTrendRespVO()
                    .setTime(timePoint)
                    .setGridSales(gridSales)
                    .setSelfUse(totalSelfUse.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setGeneration(totalGeneration.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
            );
        }

        return result;
    }


    /**
     * 清洁能源-充电桩
     */
    public List<ChargingPileTrendRespVO> getChargingPileTrend(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());


        List<ChargingPileTrendRespVO> result = new ArrayList<>();

        // 3. 按时间点统计数据
        for (LocalDateTime[] timeRange : timeRanges) {
            BigDecimal totalChargingPower = BigDecimal.ZERO;

            // 3.1 遍历租户累加数据

            // 获取充电桩产品和设备
            List<ProductSimpleInfoDTO> chargingProducts = deviceApi.getProductListByCode(
                    DataTypeConstants.CHARGING_STATION_METER).getCheckedData();
            if (CollUtil.isEmpty(chargingProducts)) {
                continue;
            }

            String chargingProductId = String.valueOf(chargingProducts.get(0).getId());
            List<DeviceRespDTO> chargingDevices = deviceApi.getDeviceList(
                            DeviceQueryRespDTO.of()
                                    .setProductId(chargingProductId))
                    .getCheckedData();

            List<String> chargingDeviceIds = chargingDevices.stream()
                    .map(device -> device.getId().toString())
                    .collect(Collectors.toList());

            String indexName = cockpitReportOperator.getPropEsIndexName(
                    chargingDevices.get(0).getId());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            Long startTime = LocalDateTimeUtils.getTimestamp(timeRange[0]);
            Long endTime = LocalDateTimeUtils.getTimestamp(timeRange[1]);

            // 充电量
            BigDecimal chargingPower = cockpitReportOperator.calculatePropPeriodUsage(
                    chargingDeviceIds, indexName, startTime, endTime, DataTypeConstants.CH_CAPACITY);
            totalChargingPower = totalChargingPower.add(chargingPower);

            // 3.2 格式化时间点
            String timePoint = LocalDateTimeUtils.getDimensionNameOf(
                    timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval()));

            // 3.3 添加数据点
            result.add(new ChargingPileTrendRespVO()
                    .setTime(timePoint)
                    .setChargingPower(totalChargingPower.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
            );
        }

        return result;
    }


    /**
     * 园区侧碳排统计
     */
    public CarbonEmissionStatisticsRespVO getCarbonEmissionStatistics(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 3. 获取碳排因子配置
        BigDecimal carbonFactor = cockpitReportOperator.getCarbonFactor(EnergyTypeConstants.ELECT.getKey());

        // 4. 获取标准数据
        List<StandardDO> standards = standardService.getStandardList(
                new StandardExportReqVO().setStatus(1));

        BigDecimal totalPeople = standards.stream()
                .filter(s -> Objects.equals(s.getStandardType(), StandardConstants.PERSON_COUNT.getKey()))
                .map(s -> BigDecimal.valueOf(s.getStandardValue()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        BigDecimal totalArea = standards.stream()
                .filter(s -> Objects.equals(s.getStandardType(), StandardConstants.AREA.getKey()))
                .map(s -> BigDecimal.valueOf(s.getStandardValue()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 5. 计算用能
        BigDecimal totalElectricity = BigDecimal.ZERO;
        BigDecimal totalWater = BigDecimal.ZERO;

        for (LocalDateTime[] timeRange : timeRanges) {
            // 电量计算
            List<String> electricDeviceCodes = cockpitReportOperator.getParentDeviceCodes(EnergyTypeConstants.ELECT.getKey());

            String firstElectricDeviceCode = electricDeviceCodes.stream()
                    .filter(StrUtil::isNotBlank)
                    .findFirst()
                    .orElse(null);

            String electricIndexName = cockpitReportOperator.getEsIndexName(
                    firstElectricDeviceCode, EnergyTypeConstants.ELECT.getKey());

            if (StrUtil.isNotBlank(electricIndexName)) {
                BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(
                        electricDeviceCodes,
                        electricIndexName,
                        LocalDateTimeUtils.getTimestamp(timeRange[0]),
                        LocalDateTimeUtils.getTimestamp(timeRange[1]),
                        EnergyTypeConstants.ELECT.getKey()
                );
                totalElectricity = totalElectricity.add(usage);
            }

            // 水量计算
            List<String> waterDeviceCodes = cockpitReportOperator.getParentDeviceCodes(EnergyTypeConstants.WATER.getKey());

            String firstWaterDeviceCode = waterDeviceCodes.stream()
                    .filter(StrUtil::isNotBlank)
                    .findFirst()
                    .orElse(null);

            String waterIndexName = cockpitReportOperator.getEsIndexName(
                    firstWaterDeviceCode, EnergyTypeConstants.WATER.getKey());

            if (StrUtil.isNotBlank(waterIndexName)) {
                BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(
                        waterDeviceCodes,
                        waterIndexName,
                        LocalDateTimeUtils.getTimestamp(timeRange[0]),
                        LocalDateTimeUtils.getTimestamp(timeRange[1]),
                        EnergyTypeConstants.WATER.getKey()
                );
                totalWater = totalWater.add(usage);
            }
        }

        // 6. 计算总碳排放量
        BigDecimal totalCarbonEmission = totalElectricity.multiply(carbonFactor)
                .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);

        // 7. 设置结果
        CarbonEmissionStatisticsRespVO result = new CarbonEmissionStatisticsRespVO();

        // 设置总量
        result.setCarbonEmission(NumberUtil.nullToZero(totalCarbonEmission).setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setElectricityUsage(totalElectricity.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP))
                .setWaterUsage(totalWater.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        // 8. 计算人均指标
        result.setPerCapitaCarbonEmission(totalPeople.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalCarbonEmission)
                        .divide(totalPeople, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        result.setPerCapitaElectricityUsage(totalPeople.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalElectricity)
                        .divide(totalPeople, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        result.setPerCapitaWaterUsage(totalPeople.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalWater)
                        .divide(totalPeople, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        // 9. 计算单位面积指标
        result.setUnitAreaCarbonEmission(totalArea.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalCarbonEmission)
                        .divide(totalArea, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        result.setUnitAreaElectricityUsage(totalArea.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalElectricity)
                        .divide(totalArea, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        result.setUnitAreaWaterUsage(totalArea.compareTo(BigDecimal.ZERO) > 0 ?
                NumberUtil.nullToZero(totalWater)
                        .divide(totalArea, CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP) :
                BigDecimal.ZERO.setScale(CockpitReportOperator.DISPLAY_SCALE, RoundingMode.HALF_UP));

        return result;
    }


    /**
     * 获取能耗尖峰平谷分析数据
     *
     * @param reqVO 请求参数
     * @return 峰平谷分析数据
     */
    public List<ElectricityPeriodAnalysisRespVO> getEnergyPeakValleyAnalysis(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2. 获取能源设备父级数据
        List<String> parentDeviceCodes = cockpitReportOperator.getParentDeviceCodes(EnergyTypeConstants.ELECT.getKey());

        // 3. 获取ES索引名称
        String indexName = cockpitReportOperator.getEsIndexName(
                parentDeviceCodes.get(0),
                EnergyTypeConstants.ELECT.getKey()
        );

        if (StrUtil.isBlank(indexName)) {
            return Collections.emptyList();
        }

        // 4. 遍历时间范围，统计每个时间段的峰平谷用电量
        return timeRanges.stream()
                .map(timeRange -> {
                    ElectricityPeriodAnalysisRespVO vo = new ElectricityPeriodAnalysisRespVO();
                    ElectricityPeriodAnalysisRespVO stats = cockpitReportOperator.peakValleyTimeStats(
                            parentDeviceCodes,
                            indexName,
                            LocalDateTimeUtils.getTimestamp(timeRange[0]),
                            LocalDateTimeUtils.getTimestamp(timeRange[1]),
                            EnergyTypeConstants.ELECT.getKey()
                    );
                    // 设置默认值
                    vo.setPeakUsage(BigDecimal.ZERO);
                    vo.setHighUsage(BigDecimal.ZERO);
                    vo.setNormalUsage(BigDecimal.ZERO);
                    vo.setValleyUsage(BigDecimal.ZERO);

                    if (ObjectUtil.isNotNull(stats)) {
                        vo.setPeakUsage(ObjectUtil.defaultIfNull(stats.getPeakUsage(), BigDecimal.ZERO));
                        vo.setHighUsage(ObjectUtil.defaultIfNull(stats.getHighUsage(), BigDecimal.ZERO));
                        vo.setNormalUsage(ObjectUtil.defaultIfNull(stats.getNormalUsage(), BigDecimal.ZERO));
                        vo.setValleyUsage(ObjectUtil.defaultIfNull(stats.getValleyUsage(), BigDecimal.ZERO));
                    }
                    return vo;
                })
                .collect(Collectors.toList());

    }

    /**
     * 分项用电
     *
     * @param reqVO
     * @return
     */
    public List<SubitemElectricityVO> getSubitemElectricityTop(EnergyGroupCountReqVO reqVO) {
        // 1. 参数校验
        if (ObjectUtil.hasNull(reqVO.getStartTime(), reqVO.getEndTime())) {
            return Collections.emptyList();
        }

        // 2. 获取分项列表
        List<SubitemLevelDO> subitemLevels = subitemLevelMappers.selectList(
                new LambdaQueryWrapper<SubitemLevelDO>()
                        .eq(SubitemLevelDO::getParentId, 0L)
        );

        if (CollUtil.isEmpty(subitemLevels)) {
            return Collections.emptyList();
        }

        // 3. 统计每个分项的用电量
        List<SubitemElectricityVO> resultList = new ArrayList<>();
        for (SubitemLevelDO subitem : subitemLevels) {
            // 3.1 获取分项关联的设备
            List<String> deviceIds = subitemDeviceRelationMapper.selectList(
                            new LambdaQueryWrapper<SubitemDeviceRelationDO>()
                                    .eq(SubitemDeviceRelationDO::getSubitemId, subitem.getId())
                                    .eq(SubitemDeviceRelationDO::getType, EnergyTypeConstants.ELECT.getKey())
                    ).stream()
                    .map(SubitemDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                continue;
            }

            // 3.2 获取设备编码
            List<String> deviceCodes = deviceApi.getDeviceListByIds(deviceIds)
                    .getCheckedData().stream()
                    .map(DeviceRespDTO::getDeviceCode)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceCodes)) {
                continue;
            }

            // 3.3 获取ES索引
            String indexName = cockpitReportOperator.getEsIndexName(
                    deviceCodes.get(0),
                    EnergyTypeConstants.ELECT.getKey()
            );

            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 3.4 计算总用电量
            BigDecimal totalUsage = BigDecimal.ZERO;
            for (LocalDateTime[] timeRange : LocalDateTimeUtils.getDateRangeList(
                    reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval())) {

                BigDecimal periodUsage = cockpitReportOperator.calculatePeriodUsage(
                        deviceCodes,
                        indexName,
                        LocalDateTimeUtils.getTimestamp(timeRange[0]),
                        LocalDateTimeUtils.getTimestamp(timeRange[1]),
                        EnergyTypeConstants.ELECT.getKey()
                );
                totalUsage = totalUsage.add(NumberUtil.nullToZero(periodUsage));
            }

            // 3.5 添加结果
            resultList.add(new SubitemElectricityVO()
                    .setName(subitem.getName())
                    .setValue(totalUsage));
        }

        // 4. 按用电量排序并返回
        return resultList.stream()
                .filter(vo -> NumberUtil.nullToZero(vo.getValue()).compareTo(BigDecimal.ZERO) > 0)
                .sorted((o1, o2) -> NumberUtil.nullToZero(o2.getValue()).compareTo(NumberUtil.nullToZero(o1.getValue())))
                .collect(Collectors.toList());
    }
}
