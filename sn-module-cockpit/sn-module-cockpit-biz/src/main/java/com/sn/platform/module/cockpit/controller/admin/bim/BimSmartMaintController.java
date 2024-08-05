package com.sn.platform.module.cockpit.controller.admin.bim;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.module.cockpit.service.bim.BimSmartMaintService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;


/**
 * 智慧运维
 * @author lg
 * @date 2024/1/25
 */
@Tag(name = "BIM-智慧运维")
@RestController
@RequestMapping("/bim/smart-maint")
@Validated
public class BimSmartMaintController {
    @Resource
    private BimSmartMaintService bimSmartMaintService;
    @PostMapping("/get-Order-status-today")
    @Operation(summary = "报表-今日工单统计")
    @PermitAll
    public JSONObject getOrderStatisticsByToday(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderStatisticsByToday());
    }
    @PostMapping("/get-order-type-today")
    @Operation(summary = "报表-今日工单类型统计")
    @PermitAll
    public JSONObject getOrderTypeStatisticsByToday(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderTypeStatisticsByToday());
    }
    @PostMapping("/get-order-vertical-chart")
    @Operation(summary = "报表-今日工单状态-纵向柱状图-统计")
    @PermitAll
    public JSONObject getOrderVerticalChart(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderVerticalChart());
    }
    @PostMapping("/get-order-list-chart")
    @Operation(summary = "报表-今日工单列表统计")
    @PermitAll
    public JSONObject getOrderListChart(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderListChart());
    }

    @PostMapping("/get-order-trend-serven-day")
    @Operation(summary = "报表-近7天工单趋势统计")
    @PermitAll
    public JSONObject getOrderTrendServenDay(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderTrendServenDay());
    }
    @PostMapping("/get-order-trend-year")
    @Operation(summary = "报表-近一年工单趋势统计")
    @PermitAll
    public JSONObject getOrderTrendYear(){
        return (JSONObject) JSON.toJSON(bimSmartMaintService.getOrderTrendYear());
    }
}
