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

    ROOT(0)
    ;
    private final Integer code;

    public Integer getId() {
        return getCode();
    }
}
