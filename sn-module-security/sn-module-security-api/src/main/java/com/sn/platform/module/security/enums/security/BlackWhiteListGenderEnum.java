package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>黑白名单-性别枚举类</h1>
 * @author laona
 * @since 2024/3/15
 */
@Getter
@AllArgsConstructor
public enum BlackWhiteListGenderEnum {
    
    /**
     * 男
     */
    male,
    /**
     * 女
     */
    female,
    /**
     * 未知
     */
    unknown;
    
    public String getId() {
        return name();
    }
    
    
    @Override
    public String toString() {
        return getId();
    }
}
