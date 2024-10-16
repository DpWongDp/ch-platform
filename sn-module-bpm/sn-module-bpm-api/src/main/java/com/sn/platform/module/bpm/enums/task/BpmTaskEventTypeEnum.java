package com.sn.platform.module.bpm.enums.task;

import lombok.Getter;

/**
 * <h1>工作流任务事件类型枚举类</h1>
 * 需要调用工作流的任务，需要携带当前参数，否则后续回调无法判断类别。
 * @author laona
 * @since 2023/11/2
 */
@Getter
public enum BpmTaskEventTypeEnum {

    RISK_CASUAL_PHOTO_TASK(1, "随手拍任务"),
    RISK_ASSESSMENT_TASK(2, "风险评估"),
    SECURITY_ALARM_MANAGEMENT(3, "安全管理告警"),
    RISK_ASSESSMENT_TASK_RISK(4, "风险评估任务"),
    RISK_REPORT(5, "风险评估报告"),
    RISK_VULNERABILITY_HANDING_TASK(6, "安全隐患处理任务"),
    MAINTENANCE_REPAIR_TASK(7, "报修工单处理任务"),
    MAINTENANCE_TASK(8, "维保工单处理任务"),
    VISITOR_APPOINTMENT_FLOW(8, "访客预约流程"),
    ;


    private final Integer code;
    private final String description;

    BpmTaskEventTypeEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
