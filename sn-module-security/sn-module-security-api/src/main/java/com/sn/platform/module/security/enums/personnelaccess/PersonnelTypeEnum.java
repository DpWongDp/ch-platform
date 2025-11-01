package com.sn.platform.module.security.enums.personnelaccess;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行记录-人员类型枚举类
 * @date 2024/12/30
 */
@Getter
@AllArgsConstructor
public enum PersonnelTypeEnum {

    PARK_PERSONNEL(0,"园区普通人员","personnel"),

    VISITOR(1,"外部访客","visitor")
    ;

    private final Integer code;

    private final String name;

    private final String value;
}
