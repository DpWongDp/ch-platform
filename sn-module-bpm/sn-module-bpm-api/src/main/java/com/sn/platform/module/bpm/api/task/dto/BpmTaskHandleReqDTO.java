package com.sn.platform.module.bpm.api.task.dto;

import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

/**
 * 管理后台 - 通过/拒绝流程任务的 Request DTO
 * @author LLD
 * @since 2023/11/3
 */
@Schema(description = "管理后台 - 通过/拒绝流程任务的 Request DTO")
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class BpmTaskHandleReqDTO {

    @NotEmpty(message = "任务编号不能为空")
    private String id;

    @NotEmpty(message = "审批意见不能为空")
    private String reason;

    @NotNull(message = "业务Id不能为空")
    private Long businessId;

    private Integer result;

    /**
     * 变量实例
     * assigns 字段为下一个节点的审核人
     */
    private Map<String, Object> variables;

    /**
     * 事件类型
     */
    private BpmTaskEventTypeEnum eventType;
}
