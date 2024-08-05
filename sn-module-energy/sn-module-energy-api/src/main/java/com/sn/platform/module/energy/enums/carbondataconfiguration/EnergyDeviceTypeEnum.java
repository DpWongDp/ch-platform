package com.sn.platform.module.energy.enums.carbondataconfiguration;

/**
 * @author LLD
 * @date 2024/5/22
 */
public enum EnergyDeviceTypeEnum {

    ELECTRICITY(1, "电表"),
    WATER(2, "水表"),
    GAS(3, "气表")
    ;

    private Integer value;

    private String label;

    EnergyDeviceTypeEnum(Integer value, String label) {
        this.value = value;
        this.label = label;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
