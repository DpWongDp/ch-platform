package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * 能耗概览API
 * @author LLD
 * @date 2024/1/12
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 能耗概览API")
public interface MeteringOverviewApi {

    String PREFIX = ApiConstants.PREFIX + "/metering-overview";

    @PostMapping(PREFIX+"/metering-overview-analysis")
    @Operation(summary = "设备统计-能耗总体趋势-根据日期类型统计能耗总体趋势(图表)")
    CommonResult<List<MeteringOverviewAnalysisRespDTO>> meteringOverviewAnalysis(@RequestBody MeteringOverviewReqDTO req);

    @PostMapping(PREFIX + "/get-rank-by-type")
    @Operation(summary = "根据类型查询top区域用水、电、气量")
    CommonResult<MeteringCommonRankResDTO> getRankByType(@RequestParam("type") Integer type);

    @PostMapping(PREFIX + "/energy-overview")
    @Operation(summary = "bim-能耗概览")
    CommonResult<MeteringEnergyOverviewRespDTO> getEnergyOverview(@RequestParam("type") List<Integer> type);

    @PostMapping(PREFIX + "/carbon-overview")
    @Operation(summary = "bim-碳排放趋势kg")
    CommonResult<MeteringCarbonTrendRespDTO> getCarbonOverview();

    @PostMapping(PREFIX + "/this-month-energy-overview")
    @Operation(summary = "bim-本月能耗统计")
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisMonthEnergyOverview(@RequestParam("beginTime") String beginTime, @RequestParam("endTime") String endTime);


    @PostMapping(PREFIX + "/this-year-energy-reduction")
    @Operation(summary = "bim-本年节能减排")
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisYearEnergyReduction(@RequestParam("beginTime") String beginTime, @RequestParam("endTime") String endTime);

    @PostMapping(PREFIX + "/green-energy-overview-use")
    @Operation(summary = "bim-本年碳排趋势")
    CommonResult<MeteringCommonProportionDataRespDTO> getGreenEnergyReductioUse(@RequestParam("beginTime")String beginTime, @RequestParam("endTime") String endTime);


    @PostMapping(PREFIX + "/energy-trend")
    @Operation(summary = "bim-本年绿电节能")
    CommonResult<MeteringCommonProportionDataRespDTO> getThisYearEnergySaveTrend(@RequestParam("beginTime")String beginTime,  @RequestParam("endTime") String endTime);


    @PostMapping(PREFIX + "/type-energy-trend")
    @Operation(summary = "bim-能耗趋势")
    CommonResult<MeteringCommonProportionDataRespDTO> getEnergyTrendByType(@RequestParam("type") Integer type);


    @PostMapping(PREFIX + "/type-energy-top")
    @Operation(summary = "bim-能耗排行")
    CommonResult<List<Map<String,Object>>> getEnergyTopByType(@RequestParam("type") Integer type);

    @PostMapping(PREFIX + "/green-energy-overview")
    @Operation(summary = "bim-绿电用能统计")
    CommonResult<MeteringCommonProportionDataRespDTO> getGreenEnergyOverview(@RequestParam("beginTime")String beginTime,  @RequestParam("endTime") String endTime);


    @PostMapping(PREFIX + "/today-overview-photovoltaics")
    @Operation(summary = "bim-今日光伏概况")
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getTodayPhotovoltaics(@RequestParam("beginTime")String beginTime,  @RequestParam("endTime") String endTime);

    @PostMapping(PREFIX + "/power-generation-analysis")
    @Operation(summary = "bim-发电量分析")
    CommonResult<MeteringCommonProportionDataRespDTO> getPowerGenerationAnalysis();


    @PostMapping(PREFIX + "/power-generation-duration")
    @Operation(summary = "bim-发电时长分析")
    CommonResult<MeteringCommonProportionDataRespDTO> getPowerGenerationDuration();


    @PostMapping(PREFIX + "/environmental-monitoring")
    @Operation(summary = "bim-环境监测")
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getEnvironmentalMonitoring();

    @PostMapping(PREFIX + "/electricity-analysis")
    @Operation(summary = "bim-用电分析")
    CommonResult<MeteringCommonProportionDataRespDTO> getElectricityAnalysis();


    @PostMapping(PREFIX + "/benefit-analysis")
    @Operation(summary = "bim-收益分析")
    CommonResult<MeteringCommonProportionDataRespDTO> getBenefitAnalysis();
}
