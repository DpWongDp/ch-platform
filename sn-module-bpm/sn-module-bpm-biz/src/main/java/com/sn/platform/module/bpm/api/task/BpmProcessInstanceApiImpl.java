package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.bpm.api.task.dto.*;
import com.sn.platform.module.bpm.convert.task.BpmProcessInstanceConvert;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import com.sn.platform.module.bpm.service.task.BpmTaskService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * Flowable 流程实例 Api 实现类
 *
 * @author ""
 * @author jason
 */
@Service
@Validated
public class BpmProcessInstanceApiImpl implements BpmProcessInstanceApi {

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Override
    public String createProcessInstance(Long userId, @Valid BpmProcessInstanceCreateReqDTO reqDTO) {
        return processInstanceService.createProcessInstance(userId, reqDTO);
    }

    @Override
    public CommonResult<PageResult<BpmTaskDonePageItemRespDTO>> getDoneTaskPage(BpmTaskDonePageReqDTO pageReqDTO) {
        return bpmTaskService.getDoneTaskPageApi(pageReqDTO.getUserId(), pageReqDTO);
    }

    @Override
    public CommonResult<PageResult<BpmTaskTodoPageItemRespDTO>> getTodoTaskPage(BpmTaskTodoPageReqDTO pageReqDTO) {
        return bpmTaskService.getTodoTaskPageApi(pageReqDTO.getUserId(), pageReqDTO);
    }

    @Override
    public CommonResult<BpmProcessInstanceRespDTO> getMyProcessInstance(String id) {
        ProcessInstance processInstance = processInstanceService.getProcessInstance(id);
        return success(BpmProcessInstanceConvert.INSTANCE.convert(processInstance));
    }
}
