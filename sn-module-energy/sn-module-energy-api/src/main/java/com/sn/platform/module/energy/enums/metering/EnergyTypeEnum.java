package com.sn.platform.module.energy.enums.metering;


/**
 * 能源气类型枚举
 * @author LLD
 * @date 2024/5/27
 */
public enum EnergyTypeEnum {


    ELECTRICITY(1, "电", ""),
    WATER(2, "水", ""),
    GAS_TYPE_1(3, "二氧化碳", "CARBON_GAS_METER"),
    GAS_TYPE_2(4, "压缩空气", "COMPRESSED_GAS_METER"),
    GAS_TYPE_3(5, "氧气", "OXYGEN_GAS_METER"),
    GAS_TYPE_4(6, "天然气", "NATURAL_GAS_METER"),
    ;


    private Integer value;

    private String name;

    private String productCode;

    EnergyTypeEnum(Integer value, String name, String productCode) {
        this.value = value;
        this.name = name;
        this.productCode = productCode;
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

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
}
