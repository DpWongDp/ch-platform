package com.sn.platform.module.system.enums.tenant;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 租户类型枚举类
 * @date 2024/10/8
 */
public enum TenantTypeEnum {

    GROUP("集团",0),

    COMPANY("运营公司",2),

    PARK("园区",3)
    ;


    private String name;

    private Integer value;

    TenantTypeEnum(String name, Integer value){
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }
}
