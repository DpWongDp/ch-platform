package com.sn.platform.module.security.enums.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>告警记录处理结果枚举类</h1>
 * @author laona
 * @since 2024-10-15
 */
@Getter
@AllArgsConstructor
public enum AlarmHandleResultEnum {
    
    // 自动消警、系统误报、手动消警、手动派单;
    autoCancel("自动消警"),
    systemMistake("系统误报"),
    manualCancel("手动消警"),
    manualDelivery("手动派单")
    ;
    
    private final String description;
    
    
    public String getId() {
        return name();
    }
    
    public Integer getCode() {
        return ordinal() + 1;
    }
}
