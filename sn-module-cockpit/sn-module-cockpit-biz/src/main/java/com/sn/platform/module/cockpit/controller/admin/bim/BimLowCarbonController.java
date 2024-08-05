package com.sn.platform.module.cockpit.controller.admin.bim;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.module.cockpit.service.bim.BimLowCarbonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;

/**
 * 低碳能耗
 * @author LLD
 * @date 2024/1/12
 */
@Tag(name = "BIM-低碳能耗")
@RestController
@RequestMapping("/bim/low-carbon")
@Validated
public class BimLowCarbonController {

    @Resource
    private BimLowCarbonService bimLowCarbonService;

    @PostMapping("/energy-overview")
    @Operation(summary = "报表-能耗概览-左侧")
    @PermitAll
    public JSONObject getEnergyOverview(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getEnergyOverview());
    }
    @PostMapping("/carbon-trend")
    @Operation(summary = "报表-碳排放趋势kg-左侧")
    @PermitAll
    public JSONObject getCarbonTrend(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getCarbonTrend());
    }

    @PostMapping("/energy-trend")
    @Operation(summary = "报表-能耗趋势-左侧")
    @PermitAll
    public JSONObject getEnergyTrend(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getEnergyTrend());
    }

    @PostMapping("/elect-proportion")
    @Operation(summary = "报表-用电能耗排行Top5-右侧")
    @PermitAll
    public JSONObject getElectProportion(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getElectProportion());
    }

    @PostMapping("/water-proportion")
    @Operation(summary = "报表-用水能耗排行Top5-右侧")
    @PermitAll
    public JSONObject getWaterProportion(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getWaterProportion());
    }

    @PostMapping("/gas-rank")
    @Operation(summary = "报表-用气能耗排行Top5-右侧")
    @PermitAll
    public JSONObject getGasRank(){
        return (JSONObject) JSON.toJSON(bimLowCarbonService.getGasRank());
    }
}
