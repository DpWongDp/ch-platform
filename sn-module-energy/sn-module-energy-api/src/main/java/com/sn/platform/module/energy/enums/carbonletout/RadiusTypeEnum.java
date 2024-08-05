package com.sn.platform.module.energy.enums.carbonletout;

/**
 * 碳排放 - 能源类型枚举
 * @author LLD
 * @date 2024/5/20
 */
public enum RadiusTypeEnum {

    DIRECT(1, "直接排放"),
    INDIRECT(2, "间接排放");


    private Integer value;

    private String name;

    RadiusTypeEnum(Integer value, String name) {
        this.value = value;
        this.name = name;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
