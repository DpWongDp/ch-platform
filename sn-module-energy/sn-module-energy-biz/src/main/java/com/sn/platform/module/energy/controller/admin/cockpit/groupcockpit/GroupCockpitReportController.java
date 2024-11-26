package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.*;
import com.sn.platform.module.energy.service.cockpit.GroupCockpitReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <h1>能效驾驶舱-集团侧报表</h1>
 *
 * @author laona
 * @since 2024-10-29
 */
@Tag(name = "能效驾驶舱-集团侧报表")
@Validated
@RequestMapping("/energy/cockpit/report/group")
@RestController
public class GroupCockpitReportController {

    @Resource
    private GroupCockpitReportServiceImpl groupReportService;

    @GetMapping("/energy-usage-proportion")
    @Operation(summary = "能耗统计-园区用能占比")
    public CommonResult<List<EnergyUsageProportionVO>> getEnergyUsageProportion(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyUsageProportion(reqVO));
    }

    @GetMapping("/energy-usage-analysis")
    @Operation(summary = "能耗分析-用能分析")
    public CommonResult<List<EnergyUsageAnalysisVO>> getEnergyUsageAnalysis(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyUsageAnalysis(reqVO));
    }


    @GetMapping("/energy-cost-statistics")
    @Operation(summary = "能耗分析-用能成本统计")
    public CommonResult<List<EnergyCostStatisticsRespVO>> getEnergyCostAnalysis(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyCostStatistics(reqVO));
    }

    @GetMapping("/energy-cost-compare")
    @Operation(summary = "能耗分析-用能成本对比")
    public CommonResult<List<EnergyCostCompareRespVO>> getEnergyCostCompare(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyCostAnalysis(reqVO));
    }


    @GetMapping("/carbon-statistics")
    @Operation(summary = "碳排统计-饼图")
    public CommonResult<List<CarbonEmissionVO>> getCarbonStatPie(CarbonEmissionGroupReqVO reqVO) {
        return CommonResult.success(groupReportService.getCarbonStatPie(reqVO));
    }

    @GetMapping("/carbon-analysis")
    @Operation(summary = "碳排分析")
    public CommonResult<List<CarbonEmissionVO>> getCarbonAnalysis(EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getCarbonStats(reqVO));
    }

    @GetMapping("/unit-energy-statistics")
    @Operation(summary = "碳排统计-单位能耗统计柱状图")
    public CommonResult<List<EnergyEmissionStatsRespVO>> getUnitEnergyStatistics(EnergyEmissionGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getUnitEnergyStatistics(reqVO));
    }
}
