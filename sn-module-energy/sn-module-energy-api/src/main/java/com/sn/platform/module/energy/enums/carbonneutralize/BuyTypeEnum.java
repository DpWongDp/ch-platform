package com.sn.platform.module.energy.enums.carbonneutralize;

/**
 * @author LLD
 * @date 2024/5/21
 */
public enum BuyTypeEnum {

    BUY("1","购入"),
    SELL("2", "出售")
    ;

    private String value;

    private String label;

    BuyTypeEnum(String value, String label) {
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
