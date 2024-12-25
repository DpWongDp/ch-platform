package com.sn.platform.module.building.enums;

import lombok.Getter;

@Getter
public enum PropertyEnum {


    /**
     * 按年统计
     */
    XZ("0", "新增", "XZ"),
    /**
     * 按月统计
     */
    RK("1", "入库", "RK"),

    CK("2", "出库", "CK"),
    /**
     * 按天统计
     */
    AZ("3", "安装", "AZ"),
    /**
     * 按小时统计
     */
    CX("4", "拆卸", "CX"),
    /**
     * 按分钟统计
     */
    LY("5", "领用", "LY"),

    TK("6", "退库", "TK"),
    /**
     * 按分钟统计
     */
    BF("7", "报废", "BF"),

    BD("8", "报丢", "BD"),
    ZY("9", "转移", "ZY");
    private final String describe;
    private final String value;
    private final String attr;

    public String getDescribe() {
        return describe;
    }

    public String getValue() {
        return value;
    }

    public String getAttr() {
        return attr;
    }

    PropertyEnum(String value, String describe, String attr) {
        this.value = value;
        this.describe = describe;
        this.attr = attr;
    }

    /**
     * 根据Key得到枚举的Value
     * 普通for循环遍历，比较判断
     */
    public static PropertyEnum getEnumType(String value) {
        PropertyEnum[] alarmGrades = PropertyEnum.values();
        for (PropertyEnum alarmGrade : alarmGrades) {
            if (alarmGrade.getValue().equals(value)) {
                return alarmGrade;
            }
        }
        return null;
    }
}
