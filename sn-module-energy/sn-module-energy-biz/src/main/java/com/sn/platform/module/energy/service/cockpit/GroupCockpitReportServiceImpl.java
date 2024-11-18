package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.*;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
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
    private final UnitPriceService unitPriceService;
    private final DeviceLevelMapper deviceLevelMapper;
    private final CockpitReportOperator cockpitReportOperator;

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
        List<TenantRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();

        // 2. 计算每个园区的用能量
        List<EnergyUsageProportionVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;

        for (TenantRespDTO tenant : tenants) {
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
                        reqVO.getEnergyType()));

                result.add(new EnergyUsageProportionVO()
                        .setParkName(tenant.getName())
                        .setUsage(usage));

                totalUsage = totalUsage.add(usage);
            }

            // 3. 计算占比
            if (totalUsage.compareTo(BigDecimal.ZERO) > 0) {
                for (EnergyUsageProportionVO vo : result) {
                    BigDecimal proportion = vo.getUsage()
                            //运算时保留较多位数（4位）以保证计算精度
                            //最终显示时使用较少位数（2位）以保证显示美观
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
        List<TenantRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();

        // 3. 遍历园区计算用量
        List<EnergyUsageAnalysisVO> result = new ArrayList<>();
        for (TenantRespDTO tenant : tenants) {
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
                                timeRange[0]), LocalDateTimeUtils.getTimestamp(timeRange[1]), reqVO.getEnergyType()));

                // 上年同期用能量
                LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                previousUsage = previousUsage.add(cockpitReportOperator.calculatePeriodUsage(
                        deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(
                                lastYearStart), LocalDateTimeUtils.getTimestamp(lastYearEnd), reqVO.getEnergyType()));
            }

            // 添加结果
            result.add(new EnergyUsageAnalysisVO()
                    .setParkName(tenant.getName())
                    .setPreviousUsage(previousUsage)
                    .setCurrentUsage(currentUsage));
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

        // 2. 获取当前能源类型的单价 todo 这里的单价按当前时间算 还是按全局入参选中的时间选有待考究
        UnitPriceDO unitPrice = unitPriceService.getEffectUnitPrice(
                LocalDateTime.now(),
                EnergyUnitPriceTypeEnum.fromType(String.valueOf(reqVO.getEnergyType())).getType()
        );
        BigDecimal price = Optional.ofNullable(unitPrice)
                .map(UnitPriceDO::getUnitPrice)
                .filter(StrUtil::isNotBlank)
                .map(BigDecimal::new)
                .orElse(BigDecimal.ZERO);

        // 3. 获取当前租户Id下的子园区或厂房列表
        List<TenantRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();


        // 4. 遍历园区计算成本
        List<EnergyCostStatisticsRespVO> result = new ArrayList<>();
        for (TenantRespDTO tenant : tenants) {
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
                        reqVO.getEnergyType());
                totalCost = totalCost.add(periodCost);
            }

            // 添加结果
            result.add(new EnergyCostStatisticsRespVO()
                    .setParkName(tenant.getName())
                    .setParkEnergyCost(totalCost)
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
        UnitPriceDO unitPrice = unitPriceService.getEffectUnitPrice(
                LocalDateTime.now(),
                EnergyUnitPriceTypeEnum.fromType(String.valueOf(reqVO.getEnergyType())).getType()
        );

        BigDecimal price = Optional.ofNullable(unitPrice)
                .map(UnitPriceDO::getUnitPrice)
                .filter(StrUtil::isNotBlank)
                .map(BigDecimal::new)
                .orElse(BigDecimal.ZERO);


        // 3. 获取符合条件的一级电表(父级表)设备
        List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                new LambdaQueryWrapper<DeviceLevelDO>()
                        .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(reqVO.getTenantId() != null, DeviceLevelDO::getTenantId, reqVO.getTenantId())
        );


        if (CollUtil.isEmpty(devices)) {
            return Collections.emptyList();
        }

        List<String> deviceCodes = devices.stream().map(DeviceLevelDO::getDeviceCode).collect(Collectors.toList());

        String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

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
                    deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                    LocalDateTimeUtils.getTimestamp(timeRange[1]), price, reqVO.getEnergyType());

            // 去年同期成本
            LocalDateTime lastYearStart = timeRange[0].minusYears(1);
            LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
            BigDecimal lastYearCost = cockpitReportOperator.calculatePeriodCost(
                    deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                    LocalDateTimeUtils.getTimestamp(lastYearEnd), price, reqVO.getEnergyType());

            // 添加结果
            result.add(new EnergyCostCompareRespVO()
                    .setTime(LocalDateTimeUtils.getDimensionNameOf(timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval())))
                    .setPreviousCost(lastYearCost)
                    .setCurrentCost(currentCost));
        }
        return result;
    }

}


