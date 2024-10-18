package com.sn.platform.module.maintenance.controller.admin.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderEvaluationReqDO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderUpdateReqVO;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -报修管理 - 报修工单流转管理")
@RestController
@RequestMapping("/maintenance/repair-order-flowPath")
@Validated
public class RepairOrderFlowPathController {
    @Resource
    private RepairOrderService repairOrderService;

    @PostMapping("/create")
    @Operation(summary = "报修工单流-创建工单")
    public CommonResult<Boolean> createRepairOrderFlowPath(@Valid @RequestBody RepairOrderCreateReqVO createReqVO) {
        return success(repairOrderService.createRepairOrderFlowPath(createReqVO));
    }
    @PostMapping("/header")
    @Operation(summary = "报修工单流-处理工单")
    public CommonResult<Boolean> headerRepairOrderFlowPath(@Valid @RequestBody RepairOrderUpdateReqVO updateReqVO) {
        return success(repairOrderService.headerRepairOrderFlowPath(updateReqVO));
    }
    @PostMapping("/score")
    @Operation(summary = "报修工单流-评分工单")
    public CommonResult<Boolean> scoreRepairOrderFlowPath(@RequestBody RepairOrderEvaluationReqDO repairEvaluationDO) {
       repairOrderService.scoreRepairOrderFlowPath(repairEvaluationDO);
        return success(true);
    }
    @Operation(summary = "报修工单流-派单-更改状态")
    @GetMapping("/distributionOrder")
    @Parameter(name = "orderId", description = "工单id", required = true)
    public CommonResult distributionOrderFlowPath(@RequestParam("orderId") String orderId,@RequestParam("userId") Long userId,@RequestParam("procTaskId")String procTaskId) {
        repairOrderService.distributionOrderFlowPath(orderId,userId,procTaskId);
        return CommonResult.success("派单成功!");
    }
}
