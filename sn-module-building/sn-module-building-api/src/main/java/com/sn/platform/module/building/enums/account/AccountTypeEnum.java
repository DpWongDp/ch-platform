package com.sn.platform.module.building.enums.account;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author laona
 * @since 2025/1/9
 */
@Getter
@AllArgsConstructor
public enum AccountTypeEnum {

    ROOT(0L)
    ;
    private final Long code;

    public Long getId() {
        return getCode();
    }
}
