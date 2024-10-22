package com.sn.platform.module.security.controller.admin.eventalarm.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.elasticsearch.core.Map;

import java.util.Optional;

/**
 * @author laona
 * @since 2024-10-22
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderHandleReqVO extends BpmTaskHandleReqDTO {
    
    @Schema(description = "告警记录ID")
    private String id;
    
    @Schema(description = "工单说明")
    private String orderRemarks;
    
    /**
     * 工单附件(json)
     */
    @Schema(description = "工单附件(json)")
    private String orderAttach;
    
    @Schema(description = "任务编号")
    @NotEmpty(message = "任务编号不能为空")
    private String taskId;
    
    
    public BpmTaskHandleReqDTO getBpmTaskHandleReqDTO() {
        BpmTaskHandleReqDTO bpmTaskHandleReqDTO = new BpmTaskHandleReqDTO();
        bpmTaskHandleReqDTO.setId(this.getTaskId());
        bpmTaskHandleReqDTO.setReason(Optional.ofNullable(orderRemarks).orElse("通过审批!"));
        bpmTaskHandleReqDTO.setVariables(Map.of());
        bpmTaskHandleReqDTO.setResult(TaskResultEnum.APPROVE.getResult());
        bpmTaskHandleReqDTO.setEventType(BpmTaskEventTypeEnum.SECURITY_ALARM_MANAGEMENT);
        return bpmTaskHandleReqDTO;
    }
}
