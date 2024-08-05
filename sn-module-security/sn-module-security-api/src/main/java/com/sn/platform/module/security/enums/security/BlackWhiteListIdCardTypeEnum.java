package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>黑白名单-证件类型枚举类</h1>
 * @author laona
 * @since 2024/3/15
 */
@Getter
@AllArgsConstructor
public enum BlackWhiteListIdCardTypeEnum {
    
    /**
     * 身份证
     */
    idCard,
    /**
     * 其他
     */
    other;
    
    public String getId() {
        return name();
    }
}
