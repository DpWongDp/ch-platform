package com.sn.platform.module.building.enums.account;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author LLD
 * @date 2025/1/14
 */
@Getter
@AllArgsConstructor
public enum AccountStatusEnum {

    /**
     * 资产状态枚举类
     */
    REGISTERED(0, "已登记"),
    UNUSED(1, "闲置中"),
    USED(2, "在用中"),
    REPAIR(3, "维修中"),
    SCRAP(4, "已报废"),
    DROP(5, "已报丢"),
    ;

    private Integer value;

    private String name;
}
