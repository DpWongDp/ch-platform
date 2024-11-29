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
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.*;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.CarbonEmissionStatisticsRespVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.enums.metering.CarbonEmissionTypeEnum;
import com.sn.platform.module.energy.enums.metering.EnergyTypeEnum;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.CALCULATION_SCALE;
import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.DISPLAY_SCALE;

//TODO 后面记得把精度 //运算时保留较多位数（4位）以保证计算精度 最终显示时使用较少位数（2位）以保证显示美观

/**
 * <h1>能效驾驶舱-集团侧报表</h1>
 * 不需要接口层
 *
 * @author laona
 * @since 2024-10-29
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GroupCockpitReportServiceImpl {

    private final TenantApi tenantApi;
    private final DeviceLevelMapper deviceLevelMapper;
    private final CockpitReportOperator cockpitReportOperator;
    private final ParkCockpitReportServiceImpl parkCockpitReportService;


    /**
     * 获取园区用能占比数据
     *
     * @param reqVO 请求参数
     * @return 园区用能占比数据
     */
    public List<EnergyUsageProportionVO> getEnergyUsageProportion(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 1.获取当前租户Id下的子园区或厂房列表
        List<TenantSimpleRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();

        // 2. 计算每个园区的用能量
        List<EnergyUsageProportionVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;

        for (TenantSimpleRespDTO tenant : tenants) {

            TenantContextHolder.setTenantId(tenant.getId());
            TenantContextHolder.setIgnore(false);
            // 获取园区下的设备
            List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                    new LambdaQueryWrapper<DeviceLevelDO>()
                            .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                            .eq(DeviceLevelDO::getParentId, 0L)
                            .eq(DeviceLevelDO::getTenantId, tenant.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<String> deviceCodes = devices.stream().map(DeviceLevelDO::getDeviceCode).collect(Collectors.toList());

            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);


            // 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 计算园区用能量
            BigDecimal usage = BigDecimal.ZERO;
            for (LocalDateTime[] timeRange : timeRanges) {
                usage = usage.add(cockpitReportOperator.calculatePeriodUsage(
                        deviceCodes, indexName,
                        LocalDateTimeUtils.getTimestamp(timeRange[0]),
                        LocalDateTimeUtils.getTimestamp(timeRange[1]),
                        reqVO.getEnergyType()).setScale(CALCULATION_SCALE, RoundingMode.HALF_UP));


                result.add(new EnergyUsageProportionVO()
                        .setParkName(tenant.getName())
                        .setUsage(usage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP)));


                totalUsage = totalUsage.add(usage);
            }

            // 3. 计算占比
            if (totalUsage.compareTo(BigDecimal.ZERO) > 0) {
                for (EnergyUsageProportionVO vo : result) {
                    BigDecimal proportion = vo.getUsage()
                            .divide(totalUsage, CALCULATION_SCALE, RoundingMode.HALF_UP)
                            .multiply(new BigDecimal("100"))
                            .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
                    vo.setProportion(proportion);
                }
            }


        }
        return result;
    }


    /**
     * 能耗分析-用水用电能耗分析
     *
     * @param reqVO 请求参数
     * @return echarts数据格式
     */
    public List<EnergyUsageAnalysisVO> getEnergyUsageAnalysis(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2.获取当前租户Id下的子园区或厂房列表
        List<TenantSimpleRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();

        // 3. 遍历园区计算用量
        List<EnergyUsageAnalysisVO> result = new ArrayList<>();
        for (TenantSimpleRespDTO tenant : tenants) {

            TenantContextHolder.setTenantId(tenant.getId());
            TenantContextHolder.setIgnore(false);
            // 获取园区下的设备
            List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                    new LambdaQueryWrapper<DeviceLevelDO>()
                            .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                            .eq(DeviceLevelDO::getParentId, 0L)
                            .eq(DeviceLevelDO::getTenantId, tenant.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<String> deviceCodes = devices.stream().map(DeviceLevelDO::getDeviceCode).collect(Collectors.toList());
            //返回deviceCodes 第一个不为空的
            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

            // 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 4. 计算本期和上年同期用能量
            BigDecimal currentUsage = BigDecimal.ZERO;
            BigDecimal previousUsage = BigDecimal.ZERO;
            for (LocalDateTime[] timeRange : timeRanges) {
                // 本期用能量
                currentUsage = currentUsage.add(cockpitReportOperator.calculatePeriodUsage(
                        deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(
                                timeRange[0]), LocalDateTimeUtils.getTimestamp(timeRange[1]), reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP));


                // 上年同期用能量
                LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                previousUsage = previousUsage.add(cockpitReportOperator.calculatePeriodUsage(
                        deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(
                                lastYearStart), LocalDateTimeUtils.getTimestamp(lastYearEnd), reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP));

            }

            result.add(new EnergyUsageAnalysisVO()
                    .setParkName(tenant.getName())
                    .setPreviousUsage(previousUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setCurrentUsage(currentUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP)));
        }

        return result;
    }


    /**
     * 获取园区用能成本统计数据
     *
     * @param reqVO 请求参数
     * @return 园区用能成本统计数据
     */
    public List<EnergyCostStatisticsRespVO> getEnergyCostStatistics(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2. 获取当前能源类型的单价
        BigDecimal price = cockpitReportOperator.getUnitPrice(reqVO.getEndTime(), reqVO.getEnergyType());


        // 3. 获取当前租户Id下的子园区或厂房列表
        List<TenantSimpleRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();


        // 4. 遍历园区计算成本
        List<EnergyCostStatisticsRespVO> result = new ArrayList<>();
        for (TenantSimpleRespDTO tenant : tenants) {

            TenantContextHolder.setTenantId(tenant.getId());
            TenantContextHolder.setIgnore(false);
            // 获取园区下的设备
            List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                    new LambdaQueryWrapper<DeviceLevelDO>()
                            .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                            .eq(DeviceLevelDO::getParentId, 0L)
                            .eq(DeviceLevelDO::getTenantId, tenant.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<String> deviceCodes = devices.stream().map(DeviceLevelDO::getDeviceCode).collect(Collectors.toList());

            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

            // 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 5. 计算该园区在时间范围内的总成本
            BigDecimal totalCost = BigDecimal.ZERO;
            for (LocalDateTime[] timeRange : timeRanges) {
                BigDecimal periodCost = cockpitReportOperator.calculatePeriodCost(
                        deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                        LocalDateTimeUtils.getTimestamp(timeRange[1]), price,
                        reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);
                totalCost = totalCost.add(periodCost);
            }

            // 添加结果
            result.add(new EnergyCostStatisticsRespVO()
                    .setParkName(tenant.getName())
                    .setParkEnergyCost(totalCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setTenantId(tenant.getId()));
        }
        return result;
    }

    /**
     * 获取能源成本对比
     *
     * @param reqVO 请求参数
     * @return 成本对比数据
     */
    public List<EnergyCostCompareRespVO> getEnergyCostAnalysis(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2. 获取当前能源类型的单价
        BigDecimal price = cockpitReportOperator.getUnitPrice(reqVO.getEndTime(), reqVO.getEnergyType());

        // 3. 获取符合条件的一级电表(父级表)设备
        List<String> parentDeviceCodes = cockpitReportOperator.getParentDeviceCodes(reqVO.getEnergyType());

        String firstDeviceCode = parentDeviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

        // 4. 获取索引名称
        String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
        if (StrUtil.isBlank(indexName)) {
            return Collections.emptyList();
        }

        // 5. 计算每个时间段的成本
        List<EnergyCostCompareRespVO> result = new ArrayList<>();
        for (LocalDateTime[] timeRange : timeRanges) {
            // 当期成本
            BigDecimal currentCost = cockpitReportOperator.calculatePeriodCost(
                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                    LocalDateTimeUtils.getTimestamp(timeRange[1]), price, reqVO.getEnergyType())
                    .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);


            // 去年同期成本
            LocalDateTime lastYearStart = timeRange[0].minusYears(1);
            LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
            BigDecimal lastYearCost = cockpitReportOperator.calculatePeriodCost(
                    parentDeviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                    LocalDateTimeUtils.getTimestamp(lastYearEnd), price, reqVO.getEnergyType())
                    .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

            // 添加结果
            result.add(new EnergyCostCompareRespVO()
                    .setTime(LocalDateTimeUtils.getDimensionNameOf(timeRange[0],
                            DateIntervalEnum.valueOf(reqVO.getInterval())))
                    .setPreviousCost(lastYearCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                    .setCurrentCost(currentCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP)));
        }

        return result;
    }

    /**
     * 集团侧碳排分析(柱状图)
     */
    public List<CarbonEmissionVO> getCarbonStats(EnergyGroupCountReqVO reqVO) {
        log.info("[集团侧能效驾驶舱-碳排分析] 开始统计, 参数:{}", JSONUtil.toJsonStr(reqVO));

        // 1. 参数校验
        if (ObjectUtil.hasNull(reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval())) {
            return Collections.emptyList();
        }

        // 2. 获取租户列表
        List<TenantSimpleRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(tenants)) {
            log.warn("[集团侧能效驾驶舱-碳排分析] 未找到有效租户");
            return Collections.emptyList();
        }

        // 3. 遍历租户统计数据
        List<CarbonEmissionVO> result = new ArrayList<>();
        for (TenantSimpleRespDTO tenant : tenants) {
            try {
                // 切换租户上下文
                TenantContextHolder.setTenantId(tenant.getId());
                TenantContextHolder.setIgnore(false);

                // 3.1 获取符合条件的一级电表设备
                List<String> parentDeviceCodes = cockpitReportOperator.getParentDeviceCodes(EnergyTypeConstants.ELECT.getKey());
                if (CollUtil.isEmpty(parentDeviceCodes)) {
                    continue;
                }

                // 3.2 获取索引名称
                String indexName = cockpitReportOperator.getEsIndexName(
                        parentDeviceCodes.get(0),
                        EnergyTypeConstants.ELECT.getKey()
                );
                if (StrUtil.isBlank(indexName)) {
                    continue;
                }

                // 3.3 获取碳排放因子
                BigDecimal carbonFactor = cockpitReportOperator.getCarbonFactor(EnergyTypeConstants.ELECT.getKey());
                if (carbonFactor.compareTo(BigDecimal.ZERO) == 0) {
                    continue;
                }

                // 3.4 计算总用能量
                BigDecimal totalUsage = BigDecimal.ZERO;
                List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                        reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

                for (LocalDateTime[] timeRange : timeRanges) {
                    BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(
                            parentDeviceCodes,
                            indexName,
                            LocalDateTimeUtils.getTimestamp(timeRange[0]),
                            LocalDateTimeUtils.getTimestamp(timeRange[1]),
                            EnergyTypeConstants.ELECT.getKey()
                    );
                    totalUsage = totalUsage.add(NumberUtil.nullToZero(usage));
                }

                // 3.5 获取光伏和充电桩的减排数据
                BigDecimal photovoltaicGeneration = NumberUtil.nullToZero(
                        parkCockpitReportService.getPhotovoltaicStats(reqVO).getTotalGeneration());
                BigDecimal chargingPower = NumberUtil.nullToZero(
                        parkCockpitReportService.getChargingPileStats(reqVO).getChargingPower());
                BigDecimal totalReduction = photovoltaicGeneration.add(chargingPower);

                // 3.6 计算碳排放量和减排量
                BigDecimal emission = totalUsage.multiply(carbonFactor)
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);
                BigDecimal reduction = totalReduction.multiply(carbonFactor)
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 3.7 添加结果
                result.add(new CarbonEmissionVO()
                        .setName(tenant.getName())
                        .setEmission(NumberUtil.nullToZero(emission).setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setReduction(NumberUtil.nullToZero(reduction).setScale(DISPLAY_SCALE, RoundingMode.HALF_UP)));

            } catch (Exception e) {
                log.error("[集团侧能效驾驶舱-碳排分析] 计算租户:{} 碳排放量失败", tenant.getName(), e);
            }
        }

        return result;
    }


    public List<CarbonEmissionVO> getCarbonStatPie(CarbonEmissionGroupReqVO reqVO) {
        log.info("[集团侧能效驾驶舱-碳排统计-饼图] 开始统计 Carbon Baseline, 参数:{}", JSONUtil.toJsonStr(reqVO));
        // 1. 获取所有碳排数据
        List<CarbonEmissionVO> allStats = getCarbonStats(reqVO);

        // 2. 根据碳排类型筛选数据
        return allStats.stream()
                .map(stat -> {
                    CarbonEmissionVO result = new CarbonEmissionVO().setName(stat.getName());
                    // 根据类型返回对应的值
                    if (CarbonEmissionTypeEnum.CARBON_EMISSION.getKey().equals(reqVO.getCarbonEmissionType())) {
                        result.setEmission(stat.getEmission());
                    } else if (CarbonEmissionTypeEnum.CARBON_REDUCTION.getKey().equals(reqVO.getCarbonEmissionType())) {
                        result.setReduction(stat.getReduction());
                    }
                    return result;
                })
                .collect(Collectors.toList());

    }

    public List<EnergyEmissionStatsRespVO> getUnitEnergyStatistics(EnergyEmissionGroupCountReqVO reqVO) {
        log.info("[集团侧能效驾驶舱-能碳统计-单位能耗统计柱状图] 开始统计 Carbon Baseline, 参数:{}", JSONUtil.toJsonStr(reqVO));

        List<EnergyEmissionStatsRespVO> result = new ArrayList<>();
        List<TenantSimpleRespDTO> tenants = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();

        if (CollUtil.isEmpty(tenants)) {
            log.warn("[集团侧能效驾驶舱-能碳统计-单位能耗统计柱状图] 未找到有效租户");
            return result;
        }
        for (TenantSimpleRespDTO tenant : tenants) {
            if (ObjectUtils.isNull(tenant.getId())) {
                continue;
            }
            //切换租户上下文
            TenantContextHolder.setTenantId(tenant.getId());
            TenantContextHolder.setIgnore(false);
            reqVO.setTenantId(tenant.getId());

            // 获取园区侧租户碳排数据
            CarbonEmissionStatisticsRespVO stats = parkCockpitReportService.getCarbonEmissionStatistics(reqVO);

            // 构建统计结果
            EnergyEmissionStatsRespVO statsVO = new EnergyEmissionStatsRespVO()
                    .setParkName(tenant.getName());

            // 根据排放类型设置数据
            if (EnergyTypeEnum.ELECTRICITY.getValue().equals(reqVO.getEmissionType())) {
                statsVO.setPerCapitaEnergyEmission(NumberUtil.nullToZero(stats.getPerCapitaElectricityUsage())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setUnitAreaEnergyEmission(NumberUtil.nullToZero(stats.getUnitAreaElectricityUsage())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
            } else if (EnergyTypeEnum.WATER.getValue().equals(reqVO.getEmissionType())) {
                statsVO.setPerCapitaEnergyEmission(NumberUtil.nullToZero(stats.getPerCapitaWaterUsage())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setUnitAreaEnergyEmission(NumberUtil.nullToZero(stats.getUnitAreaWaterUsage())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
            } else if (EnergyTypeEnum.GAS_TYPE_1.getValue().equals(reqVO.getEmissionType())) {
                statsVO.setPerCapitaEnergyEmission(NumberUtil.nullToZero(stats.getPerCapitaCarbonEmission())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setUnitAreaEnergyEmission(NumberUtil.nullToZero(stats.getUnitAreaCarbonEmission())
                                .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
            }

            result.add(statsVO);
        }

        return result;
    }

}


