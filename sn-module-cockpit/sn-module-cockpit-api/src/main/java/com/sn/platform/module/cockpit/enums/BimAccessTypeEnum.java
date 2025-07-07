package com.sn.platform.module.cockpit.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: bim端通行类型枚举类
 * @date 2025/1/8
 */
@Getter
@AllArgsConstructor
public enum BimAccessTypeEnum {

    ENTER("1","进"),

    EXIT("0","出")
    ;

    private final String code;

    private final String name;
}
