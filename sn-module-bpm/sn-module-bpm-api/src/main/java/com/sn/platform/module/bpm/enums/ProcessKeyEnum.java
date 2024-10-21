package com.sn.platform.module.bpm.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>流程定义 KEY 统一管理</h1>
 * @author LLD
 * @since 2023/11/2
 */
@AllArgsConstructor
@Getter
public enum ProcessKeyEnum {

    /**
     * 流程定义 KEY 统一管理
     */
    // ============随手拍流程================
    RISK_CASUAL_PHOTO_PROC("risk_casual_photo_proc", "随手拍处理流程"),

    // ============安全管理流程================
    AI_ALARM_PROCESSING("security_manager", "AI告警处理"),

    // ============安全风险分级管理流程================
    RISK_ASSESS_FLOW("risk_assess_flow", "安全风险评估流程"),
    RISK_TASK_FLOW("risk_task_flow", "安全风险任务流程"),
    RISK_YEAR_REPORT_FLOW("risk_year_report_flow", "安全风险年度报告流程"),

    // ============安全隐患处理流程================
    RISK_VULNERABILITY_HANDING_PROC("risk_vulnerability_handing_proc", "安全隐患处理流程"),

    MAINTENANCE_TASK_FLOW("maintenance_task_flow", "维保保养巡检处理流程"),

    MAINTENANCE_REPAIR_TASK_FLOW("manintenance_repair_task_flow", "设备保修工单处理流程"),

    DEVICE_ALARM_TASK_FLOW("device_alarm_task_flow", "设备告警工单处理流程"),

    // ============访客预约流程================
    VISITOR_APPOINTMENT_FLOW("visitor_appointment_flow", "访客预约流程"),

    
    // ==============生成告警工单==================
    ALARM_EVENT_TO_ORDER_RECORD("alarm_event_to_order_record", "告警记录转工单"),
    ;
    
    /**
     * 流程模型的流程表示
     */
    private final String key;
    /**
     *  流程名称(建议使用: 流程模型的流程名称)
     */
    private final String remark;

}
