package com.sn.platform.module.maintenance.controller.admin.templateorder;

import cn.hutool.core.map.MapUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.ApproveMaintenanceReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderHandleReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderHandlingReqVo;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -保养管理 - 维保工单流转管理")
@RestController
@RequestMapping("/maintenance/template-order-flowPath")
@Validated
public class TemplateOrderFlowPathController {

    @Resource
    private TemplateOrderService templateOrderService;
    @Operation(summary = "维保工单-审核通过")
    @PostMapping("/approveMaintenance")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<Boolean> approveMaintenance(@RequestBody ApproveMaintenanceReqVO maintenanceRespVO) {
        //测试数据
        TemplateOrderHandlingReqVo reqDTO=new TemplateOrderHandlingReqVo();
        reqDTO.setId(maintenanceRespVO.getProcTaskId());
        reqDTO.setResult(1);
        reqDTO.setReason(maintenanceRespVO.getReason());
        reqDTO.setBusinessId(maintenanceRespVO.getId());
        reqDTO.setVariables(
                MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", "235"))
        );
        return success(templateOrderService.approveMaintenance(reqDTO));
    }
    @Operation(summary = "维保工单-审核不通过")
    @PostMapping("/rejectMaintenance")
    public CommonResult<Boolean> rejectMaintenance(@RequestBody TemplateOrderHandlingReqVo reqDTO) {
        return success(templateOrderService.rejectMaintenance(reqDTO));
    }
    @Operation(summary = "维保工单流-处理工单")
    @PostMapping("/handlerMaintenance")
    public CommonResult<Boolean> handlerMaintenance(@RequestBody TemplateOrderHandleReqVO handleReqVO) {
        templateOrderService.handlerMaintenance(handleReqVO);
        return success(true);
    }
//    @Operation(summary = "维保工单流-创建工单")
//    @PostMapping("/createMaintenance")
//    public CommonResult<String> createMaintenance(@RequestBody TemplateOrderCreateReqVO createReqVO ) {
//        templateOrderService.createMaintenance(createReqVO);
//        return success("创建工单成功!");
//    }
    @Operation(summary = "工单流-派单-更改状态")
    @GetMapping("/distributionOrder")
    @Parameter(name = "orderId", description = "工单id", required = true)
    @Parameter(name = "userId", description = "用户id", required = true)
    @Parameter(name = "procTaskId", description = "流程任务主键ID", required = true)
    public CommonResult<Boolean> distributionOrder(@RequestParam("orderId") Long orderId,@RequestParam("userId") Long userId,@RequestParam("procTaskId")String procTaskId) {
          templateOrderService.distributionMaintenance(orderId,userId,procTaskId);
        return CommonResult.success(true);
    }
}
