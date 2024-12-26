package com.sn.platform.module.building.controller.admin.checkorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderHandleRespVO;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderSaveReqVO;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -资产模块 - 盘点工单流转管理")
@RestController
@RequestMapping("/building/property/check-order-flowPath")
@Validated
public class CheckOrderFlowPathController {

    @Resource
    private CheckOrderService checkOrderService;

    @Operation(summary = "盘点工单-取消工单")
    @PostMapping("/cancel-order")
    public CommonResult<Boolean> cancelOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(checkOrderService.cancelOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-派单")
    @PostMapping("/dispatch-order")
    public CommonResult<Boolean> dispatchOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(checkOrderService.dispatchTransferOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-暂停")
    @PostMapping("/suspend-order")
    public CommonResult<Boolean> suspendOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(checkOrderService.suspendOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-恢复")
    @PostMapping("/recovery-order")
    public CommonResult<Boolean> recoveryOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(checkOrderService.recoveryOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-转单")
    @PostMapping("/transfer-order")
    public CommonResult<Boolean> transferOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(checkOrderService.transferOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-开始盘点工单")
    @PostMapping("/handler-status-order")
    public CommonResult<String> handlerStatusOrder(@RequestBody CheckOrderHandleRespVO handleReqVO) {
        checkOrderService.handlerStatusOrder(handleReqVO);
        return success("处理工单成功!");
    }

    @Operation(summary = "盘点工单-处理工单")
    @PostMapping("/handlerMaintenance")
    public CommonResult<String> handlerMaintenance(@RequestBody CheckOrderHandleRespVO handleReqVO) {
        checkOrderService.handlerMaintenance(handleReqVO);
        return success("处理工单成功!");
    }

    @Operation(summary = "盘点工单-批量暂停工单")
    @PostMapping("/suspend-batch-order")
    public CommonResult<Boolean> suspendBatchOrder(@RequestBody List<PatrolOrderSaveReqVO> createReqVO) {
        return success(checkOrderService.suspendBatchOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-批量恢复工单")
    @PostMapping("/recovery-batch-order")
    public CommonResult<Boolean> recoveryBatchOrder(@RequestBody List<PatrolOrderSaveReqVO> createReqVO) {
        return success(checkOrderService.recoveryBatchOrder(createReqVO));
    }

    @Operation(summary = "盘点工单-批量取消工单")
    @PostMapping("/cancel-batch-order")
    public CommonResult<Boolean> cancelBatchOrder(@RequestBody List<PatrolOrderSaveReqVO> createReqVO) {
        return success(checkOrderService.cancelBatchOrder(createReqVO));
    }

    @GetMapping("/test-pend")
    @Operation(summary = "test资产盘点-生成待处理工单")
    public CommonResult<Boolean> updatePatrolPendPlanTest() {
        checkOrderService.updatePatrolOrderStatus();
        return success(true);
    }

    @Operation(summary = "盘点工单流-测试处理超时未完成的工单")
    @PostMapping("/handler-completed")
    public CommonResult<String> handlerCompleted() {
        checkOrderService.handlerCompleted();
        return success("处理工单成功!");
    }
}
