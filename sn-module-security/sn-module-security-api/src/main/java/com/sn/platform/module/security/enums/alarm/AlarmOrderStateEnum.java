package com.sn.platform.module.security.enums.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>告警工单状态枚举类</h1>
 * @author laona
 * @since 2024-11-04
 */
@Getter
@AllArgsConstructor
public enum AlarmOrderStateEnum {
    /**
     * 待提交
     */
    uncommit,
    /**
     * 处理中
     */
    handling,
    /**
     * 已处理
     */
    handled
    ;
    
    public Integer getCode() {
        return ordinal();
    }
}
