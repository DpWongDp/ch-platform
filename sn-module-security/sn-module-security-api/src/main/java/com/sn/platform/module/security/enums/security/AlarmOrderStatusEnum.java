package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author laona
 * @since 2024-10-21
 */
@Getter
@AllArgsConstructor
public enum AlarmOrderStatusEnum {
    /**
     * 处理中
     */
    PROCESSING,
    /**
     * 已处理
     */
    PROCESSED,
    
    ;
    
    public Integer getCode() {
        return ordinal();
    }
}
