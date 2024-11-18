package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.EnergyTrendAnalysisRespVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.EnergyUsageOverViewVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.enums.metering.EnergyMetricTypeEnum;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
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

    private final TenantApi tenantApi;
    private final DeviceLevelMapper deviceLevelMapper;
    private final CockpitReportOperator cockpitReportOperator;
    private final UnitPriceService unitPriceService;
    private final LocationMapper locationMapper;
    private final LocationDeviceRelationMapper locationDeviceRelationMapper;
    private final DeviceApi deviceApi;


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
                        .eq(reqVO.getTenantId() != null, LocationDO::getTenantId, reqVO.getTenantId())
        );

        // 2. 遍历园区下计算用量
        List<EnergyUsageOverViewVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;


        for (LocationDO parentLocation : parentLocations) {
            // 2.1 获取该园区下的区域用能配置关联关系
            List<LocationDeviceRelationDO> devices = locationDeviceRelationMapper.selectList(
                    new LambdaQueryWrapper<LocationDeviceRelationDO>()
                            .eq(LocationDeviceRelationDO::getType, reqVO.getEnergyType())
                            .eq(reqVO.getTenantId() != null, LocationDeviceRelationDO::getTenantId, parentLocation.getTenantId())
                            .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
            );


            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<Long> deviceIds = devices.stream()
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
    public List<EnergyTrendAnalysisRespVO> getEnergyTrendAnalysis(EnergyGroupCountReqVO reqVO) {
        // 1. 获取时间范围列表
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getInterval());

        // 2. 获取当前能源类型的单价 后续要看是否要和租户校验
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

        List<String> deviceCodes = devices.stream().map(DeviceLevelDO::getDeviceCode).collect(Collectors.toList());

        String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

        // 4. 获取索引名称
        String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqVO.getEnergyType());
        if (StrUtil.isBlank(indexName)) {
            return Collections.emptyList();
        }

        // 5. 计算每个时间段的用量和成本
        List<EnergyTrendAnalysisRespVO> result = new ArrayList<>();
        for (LocalDateTime[] timeRange : timeRanges) {
            EnergyTrendAnalysisRespVO trendVO = new EnergyTrendAnalysisRespVO()
                    .setTime(LocalDateTimeUtils.getDimensionNameOf(timeRange[0], DateIntervalEnum.valueOf(reqVO.getInterval())));

            // 5.1 如果需要统计用量
            if (reqVO.getMetricType() != null) {

                boolean isCalculateUsage = EnergyMetricTypeEnum.ELECTRICITY_USAGE.getCode().equals(reqVO.getMetricType())
                        || EnergyMetricTypeEnum.WATER_USAGE.getCode().equals(reqVO.getEnergyType());

                if (isCalculateUsage) {
                    // 计算当期用量（使用高精度）
                    BigDecimal currentUsage = cockpitReportOperator.calculatePeriodUsage(
                                    deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                    LocalDateTimeUtils.getTimestamp(timeRange[1]), reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);


                    // 计算去年同期用量
                    LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                    LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                    BigDecimal previousUsage = cockpitReportOperator.calculatePeriodUsage(
                                    deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
                                    LocalDateTimeUtils.getTimestamp(lastYearEnd), reqVO.getEnergyType())
                            .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                    // 设置用量数据（转换为显示精度）
                    trendVO.setCurrentUsage(currentUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP))
                            .setPreviousUsage(previousUsage.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP));

                }
            } else {
                // 5.2 如果需要统计费用
                // 计算当期成本（使用高精度）
                BigDecimal currentCost = cockpitReportOperator.calculatePeriodCost(
                                deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(timeRange[0]),
                                LocalDateTimeUtils.getTimestamp(timeRange[1]), price, reqVO.getEnergyType())
                        .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);

                // 计算去年同期成本
                LocalDateTime lastYearStart = timeRange[0].minusYears(1);
                LocalDateTime lastYearEnd = timeRange[1].minusYears(1);
                BigDecimal previousCost = cockpitReportOperator.calculatePeriodCost(
                                deviceCodes, indexName, LocalDateTimeUtils.getTimestamp(lastYearStart),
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
