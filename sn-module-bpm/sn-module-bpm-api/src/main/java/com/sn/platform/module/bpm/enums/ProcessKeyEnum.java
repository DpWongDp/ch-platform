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
    // ============安全管理流程================
    AI_ALARM_PROCESSING("security_manager", "AI告警处理"),

    // ============维保模块流程================
    MAINTENANCE_TASK_FLOW("maintenance_task_flow", "保养工单处理流程"),

    MAINTENANCE_REPAIR_TASK_FLOW("maintenance_repair_task_flow", "设备报修工单处理流程"),

    PATROL_TASK_FLOW("patrol_task_flow", "巡检工单流程"),

    DEVICE_ALARM_TASK_FLOW("device_alarm_task_flow", "设备告警工单处理流程"),

    // ============访客预约流程================
    VISITOR_APPOINTMENT_FLOW("visitor_appointment_flow", "访客预约流程"),
    // ============盘点任务流程================
    PROPERTY_CHECK_PLAN_FLOW("property_check_plan_flow", "盘点任务流程"),
    // ============巡更任务流程================
    PROPERTY_PATROL_ORDER_FLOW("property_patrol_order_flow", "巡更任务流程"),


    // ==============生成告警工单==================
    ALARM_EVENT_TO_ORDER_RECORD("alarm_event_to_order_record", "告警记录转工单"),
    // ==============生成报废报丢工单==================
    PROPERTY_SCRAP_AND_LOST_FLOW("property_scrap_and_lost_flow", "报废报丢流程"),
    // ==============生成领用退库工单==================
    PROPERTY_USE_BILL_FLOW("property_use_bill_flow", "领用退库流程"),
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
