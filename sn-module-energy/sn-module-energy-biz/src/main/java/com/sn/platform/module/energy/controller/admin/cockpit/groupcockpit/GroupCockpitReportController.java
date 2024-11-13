package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.*;
import com.sn.platform.module.energy.service.cockpit.GroupCockpitReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    // 能耗统计-各园区用电占比
//    @PostMapping("/statistic/each-park-electric")
//    @Operation(
//            summary = "能耗统计-各园区用电占比",
//            description = """
//                [{"key":"摩登大厦", "value": "1000"}, {"key":"京广协同中心", "value": "2000"}]
//            """
//    )
//    public CommonResult<List<KeyValue<String, Object>>> statisticEachParkElectric(EnergyGroupCountReqVO reqVO) {
//        // TODO: 2024年11月4日 -> 开发前需要和前端约定相关的数据返回格式
//
//         return CommonResult.success(groupReportService.statisticEachParkElectric());
////        throw ServiceExceptionUtil.exception("尚未开发");
//    }


    @PostMapping("/analysis/energy-usage-proportion")
    @Operation(summary = "能耗分析-园区用能占比")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<EnergyUsageProportionVO>> getEnergyUsageProportion(
            @RequestBody EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyUsageProportion(reqVO));
    }

    // 用能分析
    @PostMapping("/analysis/energy-usage-analysis")
    @Operation(summary = "能耗分析-用能分析")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<EnergyUsageAnalysisVO>> getEnergyUsageAnalysis(
            @RequestBody EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyUsageAnalysis(reqVO));
    }


    // 用能成本统计
    @PostMapping("/analysis/energy-cost-statistics")
    @Operation(summary = "能耗分析-用能成本统计")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<EnergyCostStatisticsRespVO>> getEnergyCostAnalysis(
            @RequestBody EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyCostStatistics(reqVO));
    }

    // 用能成本对比
    @PostMapping("/analysis/energy-cost-compare")
    @Operation(summary = "能耗分析-用能成本对比")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<EnergyCostCompareRespVO>> getEnergyCostCompare(
            @RequestBody @Validated EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(groupReportService.getEnergyCostAnalysis(reqVO));
    }


    // 碳管理

    // 能源统计(碳排量)

    // 能源统计(碳减排)

    // 能碳统计-碳排放

    // 能碳统计-用电

    // 能碳统计-用水

    // 碳排分析
}
