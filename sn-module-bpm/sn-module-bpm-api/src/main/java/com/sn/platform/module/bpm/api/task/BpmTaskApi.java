package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageItemRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


/**
 * <h1>流程任务 RPC API</h1>
 * @author laona
 * @since 2023/10/27
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 流程任务")
public interface BpmTaskApi {

    String PREFIX = ApiConstants.PREFIX + "/task";

    @PostMapping(PREFIX + "/approveTaskApi")
    @Operation(summary = "审核工作流实例", description = "供业务方进行调用")
    CommonResult<String> approveTaskApi(@Valid @RequestParam("userId")Long userId, @Valid @RequestBody BpmTaskHandleReqDTO dto);

    @PostMapping(PREFIX + "/getTaskApi")
    @Operation(summary = "根据流程实例id 用户id查询Task id", description = "供业务方进行调用")
    CommonResult<BpmTaskTodoPageItemRespDTO> getTaskApi(@Valid @RequestBody BpmTaskTodoPageReqDTO  dto);

    /**
     * <h1>审核通过操作</h1>
     * reqDTO 中有 result 值，则使用携带过来的参数值，如果没有则默认为 1
     * @param reqDTO {@link BpmTaskHandleReqDTO} 通过/拒绝流程任务的 Request DTO
     */
    @PutMapping(PREFIX + "/approve-result")
    @Operation(summary = "通过任务并返回结果", description = "供业务方进行调用")
    CommonResult<TaskRespResultDTO> approveResult(@Valid @RequestBody BpmTaskHandleReqDTO reqDTO);

    /**
     * <h1>审核拒绝操作</h1>
     * reqDTO 中有 result 值默认为 0
     * @param reqDTO {@link BpmTaskHandleReqDTO} 通过/拒绝流程任务的 Request DTO
     */
    @PutMapping(PREFIX + "/reject-result")
    @Operation(summary = "拒绝任务并返回结果", description = "供业务方进行调用")
    CommonResult<TaskRespResultDTO> rejectResult(@Valid @RequestBody BpmTaskHandleReqDTO reqDTO);

    /**
     * 转派任务
     */
    @PutMapping("/transfer")
    @Operation(summary = "转派任务", description = "用于【流程详情】的【转派】按钮")
    CommonResult<Boolean> transferTask(@RequestParam(value = "id", required = false) String id,
                                       @RequestParam(value = "reason", required = false) String reason,
                                       @RequestParam(value = "assigneeUserId", required = false) Long assigneeUserId,
                                       @RequestParam(value = "assigneeOldUserId", required = false) Long assigneeOldUserId);
}
