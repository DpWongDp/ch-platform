package com.sn.platform.module.security.enums.alarmrecord;

/**
 * 告警处理结果枚举类
 * @author LLD
 * @date 2024/10/30
 */
public enum AlarmHandleResultEnum {

    /**
     * 告警处理结果枚举类
     */
    SYSTEM_MISTAKE("系统误判"),

    AUTO_ALARM("自动消警"),

    ARTIFICIAL_ALARM("手动消警"),

    ARTIFICIAL_ORDER("手动派单"),
    ;

    private String label;

    AlarmHandleResultEnum(String label) {
    }
}
