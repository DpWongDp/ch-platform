package com.sn.platform.module.assets.enums.product;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 是否自增列
 */
@Getter
@AllArgsConstructor
public enum ItsOwnEnum {

    /**
     * 是
     */
    YES("1"),
    /**
     * 否
     */
    NO("0");

    private final String itsOwn;

}
