package com.sn.platform.module.security.enums.alarmrecord;

/**
 * 告警处理状态枚举类
 * @author LLD
 * @date 2024/10/30
 */
public enum AlarmRecordStatusEnum {

    /**
     * 告警处理状态枚举类
     */
    UNAFFIRM("未确认"),

    AFFIRM("已确认"),
    ;

    private String label;

    AlarmRecordStatusEnum(String label) {
    }
}
