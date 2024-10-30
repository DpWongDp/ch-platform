package com.sn.platform.module.security.controller.admin.appointment.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author LLD
 * @date 2024/10/16
 */
@Schema(description = "管理后台 - 访客预约处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VisitorAppointmentHandleReqVO extends BpmTaskHandleReqDTO {

    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.VISITOR_APPOINTMENT_FLOW;
    }
}
