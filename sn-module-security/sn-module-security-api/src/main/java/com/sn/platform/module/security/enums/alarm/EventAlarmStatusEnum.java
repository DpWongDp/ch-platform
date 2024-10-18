package com.sn.platform.module.security.enums.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>告警记录状态枚举类</h1>
 * @author laona
 * @since 2024-10-18
 */
@Getter
@AllArgsConstructor
public enum EventAlarmStatusEnum {
    
    unconfirmed("未确认"),
    
    confirmed("已确认"),
    ;
    
    /**
     * 描述信息
     */
    private final String description;
    
    public String getId() {
        return name();
    }
    
    public Integer getCode() {
        return ordinal();
    }
}
