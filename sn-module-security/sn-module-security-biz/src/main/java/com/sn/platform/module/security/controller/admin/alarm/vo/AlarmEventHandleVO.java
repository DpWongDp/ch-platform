package com.sn.platform.module.security.controller.admin.alarm.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <h1>安全管理告警工作流审核通过 VO</h1>
 * @see BpmTaskEventTypeEnum#SECURITY_ALARM_MANAGEMENT
 * @author laona
 * @since 2023/11/3
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmEventHandleVO extends BpmTaskHandleReqDTO {

    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.SECURITY_ALARM_MANAGEMENT;
    }
}
