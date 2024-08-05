package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.service.metering.MeteringOverviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 能耗概览")
@RestController
@RequestMapping("/energy/metering-overview")
@Validated
@Slf4j
public class MeteringOverviewController {
    @Resource
    private MeteringOverviewService meteringOverviewService;
    @GetMapping("/metering-overview-year")
    @Operation(summary = "设备统计-能耗统计-统计本年各能源的统计")
    public CommonResult<List<MeteringOverviewYearRespVO>> meteringOverviewYear() {
        try {
            List<MeteringOverviewYearRespVO> result = meteringOverviewService.meteringOverviewYear();
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计统计本年各能源的统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @PostMapping("/metering-overview-analysis")
    @Operation(summary = "设备统计-能耗总体趋势-根据日期类型统计能耗总体趋势(图表)")
    public CommonResult<List<MeteringOverviewAnalysisRespVO>> meteringOverviewAnalysis(@RequestBody MeteringOverviewReqVO reqVO) {
        try {
            List<MeteringOverviewAnalysisRespVO> result = meteringOverviewService.meteringOverviewAnalysis(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("根据日期类型统计能耗总体趋势(图表)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/metering-overview-analysis-base-value")
    @Operation(summary = "设备统计-能耗总体趋势-本年基准值对比")
    public CommonResult<List<MeteringOverviewByBaseRespVO>> meteringOverviewAnalysisByBaseValue() {
        try {
            List<MeteringOverviewByBaseRespVO> result = meteringOverviewService.meteringOverviewAnalysisByBaseValue();
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("本年基准值对比统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @PostMapping("/metering-past-seven-analysis")
    @Operation(summary = "低碳工厂-生产工艺流程-能耗趋势-统计近七天(图表)")
    public CommonResult<List<MeteringCountRespVO>> meteringOverviewSevenAnalysis(@RequestBody MeteringCountReqVO meteringCountReqVO) {
        try {
            List<MeteringCountRespVO> result = meteringOverviewService.meteringOverviewSevenAnalysis(meteringCountReqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("根据日期类型统计能耗总体趋势(图表)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/metering-overview-carbon-analysis")
    @Operation(summary = "设备统计-能耗统计-碳排量分析")
    @Parameter(name = "dateType", description = "时间类型(week/month/year)", required = true)
    public CommonResult<MeteringCarbonAnalysisRespVO> meteringOverviewCarbonAnalysis(@RequestParam("dateType")  String dateType) {
        try {
            MeteringCarbonAnalysisRespVO result = meteringOverviewService.meteringOverviewCarbonAnalysis(dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计统计本年各能源的统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/metering-overview-energy-generation")
    @Operation(summary = "设备统计-能耗统计-清洁能源发电量")
    @Parameter(name = "dateType", description = "时间类型(day/week/month/year)", required = true)
    public CommonResult<MeteringEnergyGenerationRespVO> meteringOverviewEnergyGeneration(@RequestParam("dateType")  String dateType) {
        try {
            MeteringEnergyGenerationRespVO result = meteringOverviewService.meteringOverviewEnergyGeneration(dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计统计本年各能源的统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/metering-overview-energy-ranking")
    @Operation(summary = "低碳工厂-能耗统计-车间能耗排行")
    @Parameter(name = "dateType", description = "时间类型(day/week/month/year)", required = true)
    public CommonResult<List<MeteringEnergyRankingRespVO>> meteringOverviewEnergyRanking(@RequestParam("dateType")  String dateType) {
        try {
            List<MeteringEnergyRankingRespVO> result = meteringOverviewService.meteringOverviewEnergyRanking(dateType);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计车间能耗排行异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
}
