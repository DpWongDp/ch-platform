package com.sn.platform.module.assets.enums.product;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 启用枚举
 */
@Getter
@AllArgsConstructor
public enum ProductStatusEnum {

    /**
     * 启用
     */
    ON(1),
    /**
     * 禁用
     */
    OFF(0);

    private final Integer status;

}
