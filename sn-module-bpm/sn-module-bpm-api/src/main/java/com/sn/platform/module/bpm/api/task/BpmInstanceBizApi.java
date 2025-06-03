package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessTaskInstanceDTO;
import com.sn.platform.module.bpm.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * <h1>流程实例 RPC API</h1>
 * @author laona
 * @since 2023/10/27
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 流程实例")
public interface BpmInstanceBizApi {

    String PREFIX = ApiConstants.PREFIX + "/instance";

    // 获取所有已经发布的流程实例
    @GetMapping(PREFIX + "/get")
    @Operation(summary = "获取工作流中的实例信息", description = "供业务方进行调用")
    CommonResult<BpmProcessInstanceRespDTO> getMyProcessInstance(@Valid @RequestParam("id") String id);


    // 通过用户创建流程实例
    @PostMapping(PREFIX + "/create")
    @Operation(summary = "创建工作流中的实例", description = "供业务方进行调用")
    CommonResult<String> createProcessInstance(@Valid @RequestBody BpmProcessInstanceCreateReqDTO instanceCreateReqDTO);

    @DeleteMapping("/delete")
    @Operation(summary = "删除工作流中的实例和历史", description = "供业务方进行调用")
    CommonResult<Boolean> deleteProcessInstance(@Valid @RequestParam("instanceId") String instanceId);

    @GetMapping(PREFIX + "/get-task-instance")
    @Operation(summary = "获取工作流中的流程信息", description = "供业务方进行调用")
    CommonResult<List<BpmProcessTaskInstanceDTO>> getTaskInstance(@Valid @RequestParam(value = "instanceId") String instanceId);

}
