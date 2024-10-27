package com.sn.platform.module.system.enums.tenant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 租户类型枚举类
 * @date 2024/10/8
 */
@Getter
@AllArgsConstructor
public enum TenantTypeEnum {

    /**
     * 集团类型
     */
    GROUP("集团",0),

    /**
     * 运营公司类型
     */
    COMPANY("运营公司",2),

    /**
     * 园区类型
     */
    PARK("园区",3)
    ;

    private String name;

    private Integer value;

}
