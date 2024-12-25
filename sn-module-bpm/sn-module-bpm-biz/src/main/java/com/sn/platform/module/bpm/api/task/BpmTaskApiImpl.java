package com.sn.platform.module.bpm.api.task;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageItemRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskTodoPageReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.controller.admin.task.vo.task.BpmTaskTransferReqVO;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import com.sn.platform.module.bpm.service.task.BpmTaskService;
import jakarta.annotation.Resource;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.web.core.util.WebFrameworkUtils.getLoginUserId;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.TASK__NOT_NULL;

/**
 * 流程任务 RPC 实现类
 *
 * @author LLD
 * @date 2023/11/3
 */
@RestController
@Validated
public class BpmTaskApiImpl implements BpmTaskApi {

    @Resource
    private BpmTaskService taskService;
    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Override
    public CommonResult<TaskRespResultDTO> approveResult(BpmTaskHandleReqDTO reqDTO) {
        if (ObjectUtil.isEmpty(reqDTO.getVariables())) {
            reqDTO.setVariables(MapUtil.newHashMap(4));
        }
        if (ObjectUtil.isEmpty(reqDTO.getResult())) {
            reqDTO.getVariables().put(TaskVariableEnum.RESULT.getKey(), TaskResultEnum.APPROVE.getResult());
        } else if (reqDTO.getResult() >= 0) {
            reqDTO.getVariables().put(TaskVariableEnum.RESULT.getKey(), reqDTO.getResult());
        } else {
            throw new IllegalArgumentException("result 值不能小于 0!");
        }
        return success(taskService.approveResult(getLoginUserId(), reqDTO));
    }

    @Override
    public CommonResult<TaskRespResultDTO> rejectResult(BpmTaskHandleReqDTO reqDTO) {
        if (ObjectUtil.isEmpty(reqDTO.getVariables())) {
            reqDTO.setVariables(MapUtil.newHashMap(4));
        }
        reqDTO.getVariables().put(TaskVariableEnum.RESULT.getKey(), TaskResultEnum.REJECT.getResult());
        return success(taskService.approveResult(getLoginUserId(), reqDTO));
    }

    @Override
    public CommonResult<Boolean> transferTask(String id, String reason, Long assigneeUserId, Long assigneeOldUserId) {
        BpmTaskTransferReqVO reqVO = new BpmTaskTransferReqVO();
        reqVO.setId(id);
        reqVO.setReason(reason);
        reqVO.setAssigneeUserId(assigneeUserId);
        taskService.transferTask(assigneeOldUserId, reqVO);
        return success(true);
    }

    @Override
    public CommonResult<String> approveTaskApi(Long userId, BpmTaskHandleReqDTO bpmTaskHandleReqDto) {
        if (ObjectUtil.isEmpty(bpmTaskHandleReqDto.getVariables())) {
            bpmTaskHandleReqDto.setVariables(MapUtil.newHashMap(4));
        }
        if (ObjectUtil.isEmpty(bpmTaskHandleReqDto.getResult())) {
            bpmTaskHandleReqDto.getVariables().put(TaskVariableEnum.RESULT.getKey(), TaskResultEnum.APPROVE.getResult());
        } else {
            bpmTaskHandleReqDto.getVariables().put(TaskVariableEnum.RESULT.getKey(), bpmTaskHandleReqDto.getResult());
        }
        //TODO 暂定
        taskService.approveTaskApi(userId, bpmTaskHandleReqDto);
        return success("true");
    }

    @Override
    public CommonResult<BpmTaskTodoPageItemRespDTO> getTaskApi(BpmTaskTodoPageReqDTO bpmTaskTodoPageReqDTO) {
        PageResult<Task> taskApi = taskService.getTaskApi(bpmTaskTodoPageReqDTO.getProcessInstanceId());
        if (taskApi.getList().size() > 0) {
            Task task = taskApi.getList().get(0);
            ProcessInstance processInstance = processInstanceService.getProcessInstance(task.getProcessInstanceId());
            BpmTaskTodoPageItemRespDTO bpmTaskTodoPageItemRespDTO = new BpmTaskTodoPageItemRespDTO();
            BeanUtils.copyProperties(processInstance, bpmTaskTodoPageItemRespDTO);
            return CommonResult.success(bpmTaskTodoPageItemRespDTO);
        } else {
            return CommonResult.error(TASK__NOT_NULL);
        }
    }
}
