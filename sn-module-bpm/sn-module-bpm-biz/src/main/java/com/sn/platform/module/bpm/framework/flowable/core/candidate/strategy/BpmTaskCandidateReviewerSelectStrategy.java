package com.sn.platform.module.bpm.framework.flowable.core.candidate.strategy;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.bpm.framework.flowable.core.candidate.BpmTaskCandidateStrategy;
import com.sn.platform.module.bpm.framework.flowable.core.enums.BpmTaskCandidateStrategyEnum;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import jakarta.annotation.Resource;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.TASK_ASSIGN_SCRIPT_NOT_EXISTS;

/**
 * 审批人自选 {@link BpmTaskCandidateUserStrategy} 实现类
 * @author WYS
 * @date 2024.08.20
 */
@Component
public class BpmTaskCandidateReviewerSelectStrategy implements BpmTaskCandidateStrategy {

    @Resource
    @Lazy
    private BpmProcessInstanceService processInstanceService;

    @Override
    public BpmTaskCandidateStrategyEnum getStrategy() {
        return BpmTaskCandidateStrategyEnum.REVIEWER_SELECT;
    }

    @Override
    public void validateParam(String param) {}

    @Override
    public Set<Long> calculateUsers(DelegateExecution execution, String param) {
        ProcessInstance processInstance = processInstanceService.getProcessInstance(execution.getProcessInstanceId());
        Map<String, Object> processVariables = processInstance.getProcessVariables();
        if(ObjectUtil.isEmpty(processVariables.get(TaskVariableEnum.ASSIGNS.getKey()))){
            //下一步处理人没有获取到
            throw exception(TASK_ASSIGN_SCRIPT_NOT_EXISTS, "参数assigns");
        }
        return JsonUtils.parseObject(String.valueOf(processVariables.get(TaskVariableEnum.ASSIGNS.getKey())),
                new TypeReference<>() {});
    }

    @Override
    public boolean isParamRequired() {
        return false;
    }
}
