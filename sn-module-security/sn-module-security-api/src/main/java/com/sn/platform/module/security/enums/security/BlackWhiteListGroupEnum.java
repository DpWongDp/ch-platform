package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>黑白名单-分组枚举类</h1>
 * @author laona
 * @since 2024/3/15
 */
@Getter
@AllArgsConstructor
public enum BlackWhiteListGroupEnum {
    /**
     * 黑名单
     */
    blackList("黑名单组"),
    /**
     * 白名单
     */
    whiteList("白名单组");
    
    final String desc;
    
    public String getId() {
        return name();
    }
    
    /**
     * 是否包含其中
     */
    public static Boolean contains(String name) {
        for (BlackWhiteListGroupEnum groupEnum : values()) {
            if (groupEnum.getId().equals(name)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
