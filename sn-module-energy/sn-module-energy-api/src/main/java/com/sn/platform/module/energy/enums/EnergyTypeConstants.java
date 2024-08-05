package com.sn.platform.module.energy.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * @author ZHH
 * @description 1.电，2.水，3.气
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyTypeConstants {

    ELECT(1, "电", "单位产品用电量" , "单位用电量", "用电量", "ARCH_ELECTRICITY"),
    WATER(2, "水", "单位产品用水量", "单位用水量", "用水量", "ARCH_WATER"),
    GAS(3, "气", "单位产品用气量", "单位用气量", "用气量", "ARCH_GAS");

    private Integer key;

    private String value;

    private String title;

    private String titleTemp;

    private String titleTemp1;

    private String typeCode;


    EnergyTypeConstants(Integer key, String value, String title, String titleTemp, String titleTemp1 ,String typeCode) {
        this.key = key;
        this.value = value;
        this.title = title;
        this.titleTemp = titleTemp;
        this.titleTemp1 = titleTemp1;
        this.typeCode = typeCode;
    }

    public static EnergyTypeConstants of(String typeCode) {
        for (EnergyTypeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getTypeCode(), typeCode)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static EnergyTypeConstants ofKey(Integer key) {
        for (EnergyTypeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getKey(), key)) {
                return typeEnum;
            }
        }
        return null;
    }
}
