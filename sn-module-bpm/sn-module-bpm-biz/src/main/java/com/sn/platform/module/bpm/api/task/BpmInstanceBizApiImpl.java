package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessTaskInstanceDTO;
import com.sn.platform.module.bpm.convert.task.BpmProcessInstanceConvert;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import jakarta.annotation.Resource;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 流程实例 RPC 实现类
 * @author laona
 * @since 2023/10/27
 */
@RestController
@Validated
public class BpmInstanceBizApiImpl implements BpmInstanceBizApi {

    @Resource
    private BpmProcessInstanceService instanceService;

    @Override
    public CommonResult<BpmProcessInstanceRespDTO> getMyProcessInstance(String id) {
        ProcessInstance processInstance = instanceService.getProcessInstance(id);
        return success(BpmProcessInstanceConvert.INSTANCE.convert(processInstance));
    }

    @Override
    public CommonResult<String> createProcessInstance(BpmProcessInstanceCreateReqDTO instanceCreateReqDTO) {
        return success(instanceService.createProcessInstance(instanceCreateReqDTO));
    }

    @Override
    public CommonResult<Boolean> deleteProcessInstance(String instanceId) {
        return success(instanceService.deleteProcessInstance(instanceId));
    }

    @Override
    public CommonResult<List<BpmProcessTaskInstanceDTO>> getTaskInstance(String instanceId) {
        List<HistoricTaskInstance> processTaskInstancePage = instanceService.getProcessTaskInstancePage(instanceId);
        List<BpmProcessTaskInstanceDTO> taskInstanceList = new ArrayList<>();
        processTaskInstancePage.forEach(taskInstance->{
            // 将 Date 转换为 LocalDateTime
            LocalDateTime startTime = taskInstance.getCreateTime() != null ?
                    taskInstance.getCreateTime().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDateTime() : null;

            BpmProcessTaskInstanceDTO instanceDTO = BpmProcessTaskInstanceDTO.builder()
                    .id(taskInstance.getId())
                    .assignee(taskInstance.getAssignee())
                    .startTime(startTime)
                    .name(taskInstance.getName())
                    .build();
            taskInstanceList.add(instanceDTO);
        });
        return success(taskInstanceList);
    }
}
