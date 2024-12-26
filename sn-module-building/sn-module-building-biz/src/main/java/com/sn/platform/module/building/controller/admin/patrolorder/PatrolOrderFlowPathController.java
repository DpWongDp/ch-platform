package com.sn.platform.module.building.controller.admin.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderHandleReqVO;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderSaveReqVO;
import com.sn.platform.module.building.service.patrolorder.PatrolOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -资产模块 - 巡更工单流转管理")
@RestController
@RequestMapping("/building/property/patrol-order-flowPath")
@Validated
public class PatrolOrderFlowPathController {

    @Resource
    private PatrolOrderService patrolOrderService;
    @Operation(summary = "巡更工单-取消工单")
    @PostMapping("/cancel-order")
    public CommonResult<Boolean> cancelOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(patrolOrderService.cancelOrder(createReqVO));
    }
    @Operation(summary = "巡更工单-派单")
    @PostMapping("/dispatch-order")
    public CommonResult<Boolean> dispatchOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(patrolOrderService.dispatchTransferOrder(createReqVO));
    }
    @Operation(summary = "巡更工单-转单")
    @PostMapping("/transfer-order")
    public CommonResult<Boolean> transferOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(patrolOrderService.transferOrder(createReqVO));
    }

    @Operation(summary = "巡更工单流-处理工单")
    @PostMapping("/handlerMaintenance")
    public CommonResult<String> handlerMaintenance(@RequestBody PatrolOrderHandleReqVO handleReqVO) {
        patrolOrderService.handlerMaintenance(handleReqVO);
        return success("处理工单成功!");
    }
    @Operation(summary = "巡更工单-巡更开始")
    @PostMapping("/handler-start-order")
    public CommonResult<Boolean> handlerStartsOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(patrolOrderService.handlerStartsOrder(createReqVO));
    }
    @Operation(summary = "巡更工单流-处理巡更报告工单")
    @PostMapping("/handler-patrol-report")
    public CommonResult<String> handlerPatrolReport(@RequestBody PatrolOrderHandleReqVO handleReqVO) {
        patrolOrderService.handlerPatrolReport(handleReqVO);
        return success("处理工单成功!");
    }
    @Operation(summary = "巡更工单流-测试处理超时未完成的工单")
    @PostMapping("/handler-completed")
    public CommonResult<String> handlerCompleted() {
        patrolOrderService.handlerCompleted();
        return success("处理工单成功!");
    }
}
