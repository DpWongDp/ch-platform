package com.sn.platform.module.security.enums.personnelaccess;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/11/8
 */
@Getter
@AllArgsConstructor
public enum PersonnelAccessProductTypeEnum {

    /**
     * 人员通行记录产品类型
     */
    PARK(0,"进出园产品"),

    DOOR(1,"普通门禁产品");

    private final Integer code;

    private final String name;

}
