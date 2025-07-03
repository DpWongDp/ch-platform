package com.sn.platform.module.security.enums.personnelaccess;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录-通行类型枚举类
 * @date 2024/11/8
 */
@Getter
@AllArgsConstructor
public enum PersonnelAccessTypeEnum {

    /**
     * 人员通行记录-通行类型枚举类
     */
    EXIT(0, "出"),

    ENTER(1, "进"),

    OTHER_TYPE(3, "进/出");

    private final Integer code;

    private final String name;

}
