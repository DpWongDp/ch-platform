package com.sn.platform.module.energy.enums.carbonneutralize;

/**
 * 碳中和类型
 * @author LLD
 * @date 2024/5/21
 */
public enum CarbonNeutralizeTypeEnum {

    CARBON_1("1", "碳交易"),
    CARBON_2("2", "绿电交易"),
    CARBON_3("3", "绿证交易"),
    CARBON_4("4", "CCER"),
    CARBON_5("5", "光伏减排"),
    CARBON_6("6", "充电减排"),
    ;

    private String value;

    private String label;

    CarbonNeutralizeTypeEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
