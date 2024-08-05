package com.sn.platform.module.event.enums.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 事件类型 需与event_type字典同步
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum EventTypeEnum {
    
    /**
     * 规则告警记录
     */
    RULES_ALARM_RECORD(13, "规则告警记录", "RAR"),
    MAINTENANCE_TEMPLATE(12, "维保工单告警", "WB"),
    DEVICE_ALARM(11, "设备工单告警", "SG"),
    MAINTENANCE_REPAIR(10, "报修工单告警", "BX"),
    MAINTENANCE_PATROL(9, "巡检工单告警", "XJ"),
    SAFETY_EXAM(8, "安全教育考试", "SE"),
    SAFETY_TRAINING(7, "安全教育培训", "ST"),
    EMERGENCY_DRILL(6, "应急演练", "ED"),
    DEFECT_TREATMENT(5, "隐患处理", "DT"),
    SAFETY_INSPECTION(4, "安全检查", "SI"),
    RISK_ASSESS(3, "风险辨识评估", "RA"),
    SAFE_SNAP(2,"安全随手拍", "SS"),
    AI_ALARM(1, "AI告警处理", "AI"),;

    private final Integer value;
    private final String code;
    private final String describe;

}
