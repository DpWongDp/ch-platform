package com.sn.platform.module.security.enums.alarmrecord;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 告警处理结果枚举类
 * @author LLD
 * @date 2024/10/30
 */
@Getter
@AllArgsConstructor
public enum AlarmHandleResultEnum {

    /**
     * 告警处理结果枚举类
     */
    systemMistake("系统误判"),

    autoCancel("自动消警"),

    manualCancel("手动消警"),

    manualDelivery("手动派单"),
    ;

    private final String label;
    
    public Integer getCode() {
        return ordinal();
    }
}
