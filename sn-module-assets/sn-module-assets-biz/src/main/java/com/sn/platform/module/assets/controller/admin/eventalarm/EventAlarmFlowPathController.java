package com.sn.platform.module.assets.controller.admin.eventalarm;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmCreateReqVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmUpdateReqVO;
import com.sn.platform.module.assets.service.eventalarm.EventAlarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 设备管理告警工作流")
@RestController
@RequestMapping("/assets/event-alarm-flow")
@Validated
public class EventAlarmFlowPathController {
    @Resource
    private EventAlarmService eventAlarmService;
    @PostMapping("/createOrder")
    @Operation(summary = "设备告警工单流-创建工单")
    public CommonResult<Boolean> createEventAlarmOrderFlowPath(@Valid @RequestBody EventAlarmCreateReqVO createReqVO) {
        eventAlarmService.createEventAlarmOrderFlowPath(createReqVO);
        return success(true);
    }
    @PostMapping("/headerOrder")
    @Operation(summary = "设备告警工单流-处理工单")
    public CommonResult<Boolean> headerEventAlarmOrderFlowPath(@Valid @RequestBody EventAlarmUpdateReqVO updateReqVO) {
        eventAlarmService.headerEventAlarmOrderFlowPath(updateReqVO);
        return success(true);
    }
    @Operation(summary = "设备告警工单流-派单-更改状态")
    @GetMapping("/distributionOrder")
    public CommonResult distributionEventAlarmOrderFlowPath(@RequestParam("orderId") Long orderId,@RequestParam("userId") Long userId,@RequestParam("procTaskId")String procTaskId) {
        eventAlarmService.distributionEventAlarmOrderFlowPath(orderId,userId,procTaskId);
        return CommonResult.success("派单成功!");
    }
}
