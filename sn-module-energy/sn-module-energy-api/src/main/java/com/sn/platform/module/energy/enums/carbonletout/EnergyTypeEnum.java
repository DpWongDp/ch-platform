package com.sn.platform.module.energy.enums.carbonletout;

/**
 * 碳排放 - 能源类型枚举
 * @author LLD
 * @date 2024/5/20
 */
public enum EnergyTypeEnum {

    ELECTRICITY(1, "电力");


    private Integer value;

    private String name;

    EnergyTypeEnum(Integer value, String name) {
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
