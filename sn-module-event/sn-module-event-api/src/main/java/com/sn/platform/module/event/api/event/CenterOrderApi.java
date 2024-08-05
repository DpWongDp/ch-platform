package com.sn.platform.module.event.api.event;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.event.api.event.dto.*;
import com.sn.platform.module.event.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author ZHH
 * @description
 * @date 2023/11/28 10:30
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 事件中心")
public interface CenterOrderApi {

    String PREFIX = ApiConstants.PREFIX + "/event-rpc";

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "新建事件", description = "供业务方进行调用")
    CommonResult<String> create(@Valid @RequestParam("userId")Long userId, @Valid @RequestBody CenterOrderCreateReqDTO dto);

    @PostMapping(PREFIX + "/update")
    @Operation(summary = "更新事件", description = "供业务方进行调用")
    CommonResult<String> update(@Valid @RequestParam("userId")Long userId, @Valid @RequestBody CenterOrderUpdateReqDTO dto);

    @PostMapping(PREFIX + "/find-event-to-hik")
    @Operation(summary = "事件编码类型获取", description = "供业务方进行调用")
    CommonResult<List<EventCodeHikRespDTO>> findEventToHik(@RequestBody EventCodeHikReqDTO dto);

    @PostMapping(PREFIX + "/update-or-create")
    @Operation(summary = "事件供各个业务调用更新/新增(各个业务汇总)", description = "供业务方进行调用")
    CommonResult<String> updateBusiness(@Valid @RequestBody CenterOrderBusinessReqDTO dto);
    @PostMapping(PREFIX + "/get-order-by-today")
    @Operation(summary = "Bim今日工单统计(根据状态)", description = "供业务方进行调用")
    CommonResult<List<OrderStatusByTodayRespDTO>> getOrderStatusByToday();
    @PostMapping(PREFIX + "/get-order-type-by-today")
    @Operation(summary = "Bim今日工单类型(根据工单类型)", description = "供业务方进行调用")
    CommonResult<List<OrderTypeByTodayRespDTO>> getOrderTypeByToday();
    @PostMapping(PREFIX + "/get-order-vertical-chart")
    @Operation(summary = "Bim今日工单状态(纵向柱状图)", description = "供业务方进行调用")
    CommonResult<OrderVerticalChartRespDTO> getOrderVerticalChart();
    @PostMapping(PREFIX + "/get-order-list-chart")
    @Operation(summary = "Bim今日工单列表", description = "供业务方进行调用")
    CommonResult<List<OrderListChartRespDTO>> getOrderListChart();
    @PostMapping(PREFIX + "/get-order-trend-serven-day")
    @Operation(summary = "Bim近7天工单趋势(折线图-矩阵)", description = "供业务方进行调用")
    CommonResult<OrderTrendServenDayRespDTO> getOrderTrendServenDay();
    @PostMapping(PREFIX + "/get-order-trend-year")
    @Operation(summary = "Bim近一年工单统计(纵向柱状图)", description = "供业务方进行调用")
    CommonResult<OrderTrendYearRespDTO> getOrderTrendYear();
}
