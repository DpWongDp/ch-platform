package com.sn.platform.module.maintenance.controller.admin.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolMaintenanceReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderHandleReqVO;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -巡检管理 - 巡检工单流转管理")
@RestController
@RequestMapping("/maintenance/patrol-order-flowPath")
@Validated
public class PatrolOrderFlowPathController {

    @Resource
    private PatrolOrderService patrolOrderService;
    @Operation(summary = "巡检工单-审核通过")
    @PostMapping("/approveMaintenance")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<Boolean> approveMaintenance(@RequestBody PatrolMaintenanceReqVO reqVO) {
        return success(patrolOrderService.approveMaintenance(reqVO));
    }
    @Operation(summary = "巡检工单-审核不通过")
    @PostMapping("/rejectMaintenance")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<Boolean> rejectMaintenance(@RequestBody PatrolMaintenanceReqVO reqVO) {
        return success(patrolOrderService.rejectMaintenance(reqVO));
    }

    @Operation(summary = "巡检工单流-处理工单")
    @PostMapping("/handlerMaintenance")
    public CommonResult<String> handlerMaintenance(@RequestBody PatrolOrderHandleReqVO handleReqVO) {
        patrolOrderService.handlerMaintenance(handleReqVO);
        return success("处理工单成功!");
    }

//    @Operation(summary = "巡检工单流-创建工单")
//    @PostMapping("/createMaintenance")
//    public CommonResult<String> createMaintenance(@RequestBody PatrolOrderCreateReqVO createReqVO ) {
//        patrolOrderService.createMaintenance(createReqVO);
//        return success("创建工单成功!");
//    }
    @Operation(summary = "巡检工单流-派单-更改状态")
    @GetMapping("/distributionOrder")
    public CommonResult distributionOrder(@RequestParam("orderId") Long orderId,@RequestParam("userId") Long userId,@RequestParam("procTaskId")String procTaskId) {
        patrolOrderService.distributionMaintenance(orderId,userId,procTaskId);
        return CommonResult.success("派单成功!");
    }
}
