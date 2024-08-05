package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.alibaba.nacos.shaded.com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.service.bim.BimLowCarbonService;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonProportionDataRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringEnergyOverviewDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @description 能耗统计
 * @date 2024/5/20 11:22
 */
@Tag(name = "BIM-能耗统计")
@RestController
@RequestMapping("/bim/low-carbon/statistics")
@Validated
public class BimEnergyController {

    @Resource
    private BimLowCarbonService bimLowCarbonService;

    @PostMapping("/this-month-energy-overview")
    @Operation(summary = "报表-本月能耗统计-左侧-上")
    @PermitAll
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisMonthEnergyOverview(){
        return bimLowCarbonService.getThisMonthEnergyOverview();
    }

    @PostMapping("/green-energy-overview")
    @Operation(summary = "报表-绿电用能统计-左侧-下")
    @PermitAll
    public CommonResult<Map<String, Object>> getGreenEnergyOverview(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getGreenEnergyOverview();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/this-year-energy-reduction")
    @Operation(summary = "报表-本年节能减排-右侧-上")
    @PermitAll
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisYearEnergyReduction(){
        return success(bimLowCarbonService.getThisYearEnergyReduction());
    }


    @PostMapping("/green-energy-overview-use")
    @Operation(summary = "报表-本年碳排趋势-右侧-中")
    @PermitAll
    public CommonResult<Map<String, Object>> getGreenEnergyReductioUse(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getGreenEnergyReductioUse();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("data", result.getChartdata());
        return success(resultMap);
    }


    @PostMapping("/energy-trend")
    @Operation(summary = "报表-本年绿电节能-右侧-下")
    @PermitAll
    public CommonResult<Map<String, Object>> getThisYearEnergySaveTrend(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getThisYearEnergySaveTrend();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }


    @PostMapping("/type-energy-trend")
    @Operation(summary = "报表-能耗趋势")
    @PermitAll
    @Parameter(name = "type", description = "由左上下往右上下1-6", required = true)
    public CommonResult<Map<String, Object>> getEnergyTrendByType(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("type");
        Integer type = null;
        if (!Objects.isNull(processTypeObject)) {
            type = Integer.valueOf(JSONUtil.parseObj(param).get("type").toString());
        }
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getEnergyTrendByType(type);
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("data", result.getChartdata());
        return success(resultMap);
    }


    @PostMapping("/type-energy-top")
    @Operation(summary = "报表-能耗排行")
    @PermitAll
    public CommonResult<List<Map<String,Object>>> getEnergyTopByType(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("type");
        Integer type = null;
        if (!Objects.isNull(processTypeObject)) {
            type = Integer.valueOf(JSONUtil.parseObj(param).get("type").toString());
        }
        return  success(bimLowCarbonService.getEnergyTopByType(type));
    }


    @PostMapping("/today-overview-photovoltaics")
    @Operation(summary = "报表-今日光伏概况-左侧-上")
    @PermitAll
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getTodayPhotovoltaics(){
        return bimLowCarbonService.getTodayPhotovoltaics();
    }

    @PostMapping("/power-generation-analysis")
    @Operation(summary = "报表-发电量分析-左侧-中")
    @PermitAll
    public CommonResult<Map<String, Object>> getPowerGenerationAnalysis(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getPowerGenerationAnalysis();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/power-generation-duration")
    @Operation(summary = "报表-发电时长分析-左侧-下")
    @PermitAll
    public CommonResult<Map<String, Object>> getPowerGenerationDuration(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getPowerGenerationDuration();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("data", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/environmental-monitoring")
    @Operation(summary = "报表-环境监测-右侧-上")
    @PermitAll
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getEnvironmentalMonitoring(){
        return bimLowCarbonService.getEnvironmentalMonitoring();
    }


    @PostMapping("/electricity-analysis")
    @Operation(summary = "报表-用电分析-右侧-中")
    @PermitAll
    public CommonResult<Map<String, Object>> getElectricityAnalysis(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getElectricityAnalysis();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/benefit-analysis")
    @Operation(summary = "报表-收益分析-右侧-下")
    @PermitAll
    public CommonResult<Map<String, Object>> getBenefitAnalysis(){
        MeteringCommonProportionDataRespDTO result = bimLowCarbonService.getBenefitAnalysis();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("data", result.getChartdata());
        return success(resultMap);
    }

}
