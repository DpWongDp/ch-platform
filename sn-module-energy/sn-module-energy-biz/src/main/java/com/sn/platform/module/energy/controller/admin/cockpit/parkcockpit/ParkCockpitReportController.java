package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit;


import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.*;
import com.sn.platform.module.energy.service.cockpit.ParkCockpitReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <h1>能效驾驶舱-园区侧报表</h1>
 **/

@Tag(name = "能效驾驶舱-园区侧报表")
@Validated
@RequestMapping("/energy/cockpit/report/park")
@RestController
public class ParkCockpitReportController {
    @Resource
    private ParkCockpitReportServiceImpl parkCockpitService;

    @GetMapping("/energy-overview")
    @Operation(summary = "用水用电概况")
    public CommonResult<List<EnergyUsageOverViewVO>> getBuildingEnergyUsage(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getEnergyUsageOverView(reqVO));
    }


    @GetMapping("/energy-trend")
    @Operation(summary = "用水用电趋势")
    public CommonResult<List<EnergyTrendAnalysisRespVO>> getEnergyTrendAnalysis(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getEnergyTrendAnalysis(reqVO));
    }


    @GetMapping("/low-carbon-overview")
    @Operation(summary = "低碳节能-总览 和集团侧的碳管理共享接口")
    public CommonResult<LowCarbonOverviewRespVO> getLowCarbonOverview(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getLowCarbonOverview(reqVO));
    }

    @GetMapping("/carbon-analysis-photovoltaic")
    @Operation(summary = "碳排分析-光伏  和集团侧的碳管理这个共享接口")
    public CommonResult<PhotovoltaicStatsRespVO> getPhotovoltaicStats(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getPhotovoltaicStats(reqVO));
    }

    @GetMapping("/carbon-analysis-charging-pile")
    @Operation(summary = "碳排分析-充电桩")
    public CommonResult<ChargingPileStatsRespVO> getChargingPileStats(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getChargingPileStats(reqVO));
    }

    @GetMapping("/photovoltaic-electricity-trend")
    @Operation(summary = "清洁能源-光伏")
    public CommonResult<List<CleanEnergyTrendRespVO>> getCleanEnergyTrend(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getCleanEnergyTrend(reqVO));
    }

    @GetMapping("/charging-pile-electricity-trend")
    @Operation(summary = "清洁能源-充电桩")
    public CommonResult<List<ChargingPileTrendRespVO>> getChargingPileTrend(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getChargingPileTrend(reqVO));
    }

    @GetMapping("/carbon-statistics")
    @Operation(summary = "碳排统计")
    public CommonResult<CarbonEmissionStatisticsRespVO> getCarbonEmissionStatistics(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getCarbonEmissionStatistics(reqVO));
    }

    @GetMapping("/energy-peak-valley-analysis")
    @Operation(summary = "能耗峰平谷分析")
    public CommonResult<List<ElectricityPeriodAnalysisRespVO>> getEnergyPeakValleyAnalysis(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getEnergyPeakValleyAnalysis(reqVO));
    }

    @GetMapping("/subitem-electricity-top")
    @Operation(summary = "分项用电")
    public CommonResult<List<SubitemElectricityVO>> getSubitemElectricityTop(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getSubitemElectricityTop(reqVO));
    }




}
