package com.sn.platform.module.bpm.api.task.dto;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * <h1>任务响应结果DTO</h1>
 * @author laona
 * @since 2023/11/2
 */
@NoArgsConstructor
@Getter
@Setter
public class TaskRespResultDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -7381278193510578528L;
    /**
     * 任务事件类型
     * @see BpmTaskEventTypeEnum
     */
    private BpmTaskEventTypeEnum eventType;

    /**
     * 流程实例的编号
     */
    @NotNull(message = "流程实例的编号不能为空")
    private String id;
    /**
     * 流程实例的 key
     */
    @NotNull(message = "流程实例的 key 不能为空")
    private String processDefinitionKey;
    /**
     * 流程实例的结果
     * 当前结果为请求类型的结果，固定：
     * 通过: {"result": 1}
     * 拒绝: {"result": 0}
     */
    @NotNull(message = "流程实例的结果不能为空")
    private Map<String, Object> resultMap;
    /**
     * 流程实例对应的业务标识
     * 例如说，请假
     */
    private String businessKey;

    public TaskRespResultDTO(BpmTaskEventTypeEnum eventType,
                             String instanceId,
                             String processDefinitionKey,
                             Map<String, Object> resultMap,
                             String businessKey) {
        this.eventType = eventType;
        this.id = instanceId;
        this.processDefinitionKey = processDefinitionKey;
        this.resultMap = resultMap;
        this.businessKey = businessKey;
    }

    public static TaskRespResultDTO of(BpmTaskEventTypeEnum eventType,
                                       String instanceId,
                                       String processDefinitionKey,
                                       Map<String, Object> resultMap,
                                       String businessKey) {
        return new TaskRespResultDTO(eventType, instanceId, processDefinitionKey, resultMap, businessKey);
    }

    /**
     * <h2>通过的结果响应</h2>
     * @return {"result": 1}
     */
    public static Map<String, Object> approveResultMap() {
        return MapUtil.of(TaskVariableEnum.RESULT.getKey(), TaskResultEnum.APPROVE.getResult());
    }

    /**
     * <h2>拒绝的结果响应</h2>
     * @return {"result": 0}
     */
    public static Map<String, Object> rejectResultMap() {
        return MapUtil.of(TaskVariableEnum.RESULT.getKey(), TaskResultEnum.REJECT.getResult());
    }

    /**
     * 判断流程使用处理完成
     * @return 结果
     */
    public Boolean isSuccess() {
        return CollectionUtil.isNotEmpty(getResultMap())
                && TaskResultEnum.APPROVE.getResult() == (int) getResultMap().get(TaskVariableEnum.RESULT.getKey());
    }
}
