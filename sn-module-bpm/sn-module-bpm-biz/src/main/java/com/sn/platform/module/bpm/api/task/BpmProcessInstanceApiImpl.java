package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessDefinitionRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.controller.admin.definition.vo.process.BpmProcessDefinitionRespVO;
import com.sn.platform.module.bpm.controller.admin.task.vo.instance.BpmProcessInstanceCancelReqVO;
import com.sn.platform.module.bpm.convert.definition.BpmProcessDefinitionConvert;
import com.sn.platform.module.bpm.dal.dataobject.definition.BpmProcessDefinitionInfoDO;
import com.sn.platform.module.bpm.framework.flowable.core.candidate.strategy.BpmTaskCandidateStartUserSelectStrategy;
import com.sn.platform.module.bpm.service.definition.BpmProcessDefinitionService;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.bpmn.model.UserTask;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * Flowable 流程实例 Api 实现类
 *
 * @author 芋道源码
 * @author jason
 */
@RestController
@Validated
public class BpmProcessInstanceApiImpl implements BpmProcessInstanceApi {

    @Resource
    private BpmProcessInstanceService processInstanceService;
    @Resource
    private BpmProcessDefinitionService processDefinitionService;

    @Override
    public CommonResult<String> createProcessInstance(@Valid BpmProcessInstanceCreateReqDTO reqDTO) {
        return success(processInstanceService.createProcessInstance(reqDTO));
    }

    @Override
    public CommonResult<BpmProcessDefinitionRespDTO> getProcessDefinition(
            @RequestParam(value = "id", required = false) String id,
            @RequestParam(value = "key", required = false) String key) {
        ProcessDefinition processDefinition = id != null ? processDefinitionService.getProcessDefinition(id)
                : processDefinitionService.getActiveProcessDefinition(key);
        if (processDefinition == null) {
            return success(null);
        }
        BpmProcessDefinitionInfoDO processDefinitionInfo = processDefinitionService.getProcessDefinitionInfo(processDefinition.getId());
        BpmnModel bpmnModel = processDefinitionService.getProcessDefinitionBpmnModel(processDefinition.getId());
        List<UserTask> userTaskList = BpmTaskCandidateStartUserSelectStrategy.getStartUserSelectUserTaskList(bpmnModel);
        BpmProcessDefinitionRespVO bpmProcessDefinitionRespVO = BpmProcessDefinitionConvert.INSTANCE.buildProcessDefinition(
                processDefinition, null, processDefinitionInfo, null, null, bpmnModel, userTaskList);
        BpmProcessDefinitionRespDTO bpmProcessDefinitionRespDTO = BeanUtils.toBean(bpmProcessDefinitionRespVO, BpmProcessDefinitionRespDTO.class);
        return success(bpmProcessDefinitionRespDTO);
    }

    @Override
    public CommonResult<Boolean> cancelProcessInstanceByStartUser(String id, String reason) {
        BpmProcessInstanceCancelReqVO cancelReqVO = new BpmProcessInstanceCancelReqVO();
        cancelReqVO.setId(id);
        cancelReqVO.setReason(reason);
        processInstanceService.cancelProcessInstanceByStartUser(getLoginUserId(), cancelReqVO);
        return success(true);
    }

}
