package com.sn.platform.module.risk.enums.reform;

import lombok.Getter;

/**
 * <h1>整改期限枚举类</h1>
 * 1天/3天/7天/10天
 * @author laona
 * @since 2023/10/23
 */
@Getter
public enum ReformTimeLimitEnum {
    /**
     * 1 天
     */
    ONE("1天"),
    /**
     * 3 天
     */
    THREE("3天"),
    /**
     * 7 天
     */
    SEVEN("7天"),
    /**
     * 10 天
     */
    TEN("10天")
    ;

    ReformTimeLimitEnum(String day) {
        this.day = day;
    }

    private final String day;
}
