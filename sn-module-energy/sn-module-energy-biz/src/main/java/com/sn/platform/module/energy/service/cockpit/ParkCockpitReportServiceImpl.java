package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.BuildingEnergyUsageVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.EnergyTrendAnalysisRespVO;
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

    private final TenantApi tenantApi;
    private final DeviceLevelMapper deviceLevelMapper;
    private final CockpitReportOperator cockpitReportOperator;
    private final UnitPriceService unitPriceService;


    /**
     * 获取楼宇用能占比数据
     *
     * @param reqVO 请求参数
     * @return 楼宇用能占比数据
     */
    public List<BuildingEnergyUsageVO> getBuildingEnergyUsage(EnergyGroupCountReqVO reqVO) {

        // 1.获取当前租户Id下的子园区或厂房列表
        List<TenantRespDTO> tenants = tenantApi.getParkList(
                TenantContextHolder.getTenantId()).getCheckedData();

        // 2. 遍历园区计算用量
        List<BuildingEnergyUsageVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;

        for (TenantRespDTO tenant : tenants) {
            // 2.1 获取园区下的设备
            List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                    new LambdaQueryWrapper<DeviceLevelDO>()
                            .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                            .eq(DeviceLevelDO::getParentId, 0L)
                            .eq(DeviceLevelDO::getTenantId, tenant.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            // 2.2 获取索引名称
            String indexName = cockpitReportOperator.getIndexName(devices, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(indexName, LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                    LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()), reqVO.getEnergyType());

            result.add(new BuildingEnergyUsageVO()
                    .setName(tenant.getName())
                    .setUsage(usage));

            totalUsage = totalUsage.add(usage);
        }

        // 3. 计算各园区用能占比
        if (totalUsage.compareTo(BigDecimal.ZERO) > 0) {
            for (BuildingEnergyUsageVO vo : result) {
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
    public List<EnergyTrendAnalysisRespVO> getEnergyTrendAnalysis(EnergyGroupCountReqVO reqVO) {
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

        // 3. 获取符合条件的一级设备
        List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                new LambdaQueryWrapper<DeviceLevelDO>()
                        .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(reqVO.getTenantId() != null, DeviceLevelDO::getTenantId, reqVO.getTenantId())
        );

        if (CollUtil.isEmpty(devices)) {
            return Collections.emptyList();
        }

        // 4. 获取索引名称
        String indexName = cockpitReportOperator.getIndexName(devices, reqVO.getEnergyType());
        if (StrUtil.isBlank(indexName)) {
            return Collections.emptyList();
        }

        // 5. 计算每个时间段的用量和成本
        List<EnergyTrendAnalysisRespVO> result = new ArrayList<>();
        for (LocalDateTime[] timeRange : timeRanges) {
            EnergyTrendAnalysisRespVO trendVO = new EnergyTrendAnalysisRespVO()
                    .setTime(LocalDateTimeUtils.getDimensionNameOf(timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval())));

            // 5.1 如果需要统计用量
            if (reqVO.getUsageType() != null) {
                // 计算当期用量（使用高精度）
                BigDecimal currentUsage = cockpitReportOperator.calculatePeriodUsage(
                                indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                LocalDateTimeUtils.getTimestamp(timeRange[1]), reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 计算去年同期用量
                LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                BigDecimal previousUsage = cockpitReportOperator.calculatePeriodUsage(
                                indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                                LocalDateTimeUtils.getTimestamp(lastYearEnd), reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 设置用量数据（转换为显示精度）
                trendVO.setCurrentUsage(currentUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setPreviousUsage(previousUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
            }

            // 5.2 如果需要统计费用
            if (reqVO.getPriceType() != null) {
                // 计算当期成本（使用高精度）
                BigDecimal currentCost = cockpitReportOperator.calculatePeriodCost(
                                indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                LocalDateTimeUtils.getTimestamp(timeRange[1]), price, reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 计算去年同期成本
                LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                BigDecimal previousCost = cockpitReportOperator.calculatePeriodCost(
                                indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                                LocalDateTimeUtils.getTimestamp(lastYearEnd), price, reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 设置成本数据（转换为显示精度）
                trendVO.setCurrentCost(currentCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                        .setPreviousCost(previousCost.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));
            }

            result.add(trendVO);
        }
        return result;
    }
}
