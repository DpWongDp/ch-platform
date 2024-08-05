package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewTypeConstants {

    ELECT("年用电量kW.h", "kW.h", 1, "用电量"),
    WATER("年用水量万吨","万吨", 2, "用水量"),
    GAS("年用气量m³","m³", 3, "用气量"),
    CARBON("年排放量kgce","kgce", 4, "排放量");

    private String name;

    private String unit;

    private Integer type;

    private String title;


    EnergyOverviewTypeConstants(String name, String unit, Integer type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewTypeConstants of(String type) {
        for (EnergyOverviewTypeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
