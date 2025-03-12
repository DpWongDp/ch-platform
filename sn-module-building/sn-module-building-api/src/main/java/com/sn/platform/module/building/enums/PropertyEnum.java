package com.sn.platform.module.building.enums;

import lombok.Getter;

@Getter
public enum PropertyEnum {

    /**
     * 资产新增功能
     */
    XZ(0, "新增", "XZ"),

    /**
     * 入库功能
     */
    RK(1, "入库", "RK"),

    /**
     * 出库功能
     */
    CK(2, "出库", "CK"),

    /**
     * 安装功能
     */
    AZ(3, "安装", "AZ"),

    /**
     * 拆卸功能
     */
    CX(4, "拆卸", "CX"),

    /**
     * 领用功能
     */
    LY(5, "领用", "LY"),

    /**
     * 退库功能
     */
    TK(6, "退库", "TK"),

    /**
     * 报废功能
     */
    BF(7, "报废", "BF"),

    /**
     * 报丢功能
     */
    BD(8, "报丢", "BD"),

    /**
     * 转移功能
     */
    ZY(9, "转移", "ZY"),

    /**
     * 采购功能
     */
    CG(10,"采购","CG"),

    /**
     * 资产折旧-处置功能
     */
    CZ(11,"处置","CZ"),

    /**
     * 借调功能
     */
    JD(12,"借调","JD"),

    /**
     * 归还功能
     */
    GH(13,"归还","GH"),

    /**
     * 盘点功能
     */
    PD(14,"盘点","PD"),

    /**
     * 盘点告警功能
     */
    GJ(15,"盘点告警","GJ");


    private final Integer value;

    private final String describe;

    private final String attr;

    PropertyEnum(Integer value, String describe, String attr) {
        this.value = value;
        this.describe = describe;
        this.attr = attr;
    }

    /**
     * 根据Key得到枚举的Value
     * 普通for循环遍历，比较判断
     */
    public static PropertyEnum getEnumType(Integer value) {
        PropertyEnum[] alarmGrades = PropertyEnum.values();
        for (PropertyEnum alarmGrade : alarmGrades) {
            if (alarmGrade.getValue().equals(value)) {
                return alarmGrade;
            }
        }
        return null;
    }
}
