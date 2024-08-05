package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 水、电、各类气 统计枚举（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewPhotovoltaicsConstants {

    PHOTOVOLTAIC_PANELS("1", "个", "INVERTER", "光伏板"),

    INCOME("2","元", "INVERTER", "收益"),

    POWER_GENERATION("3","kw.h", "INVERTER", "发电量"),

    POWER_GENERATION_HOUR("4","h", "INVERTER", "发电时长");

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewPhotovoltaicsConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewPhotovoltaicsConstants of(String type) {
        for (EnergyOverviewPhotovoltaicsConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static EnergyOverviewPhotovoltaicsConstants ofName(String name) {
        for (EnergyOverviewPhotovoltaicsConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getName().toString(), name)) {
                return typeEnum;
            }
        }
        return null;
    }
}
