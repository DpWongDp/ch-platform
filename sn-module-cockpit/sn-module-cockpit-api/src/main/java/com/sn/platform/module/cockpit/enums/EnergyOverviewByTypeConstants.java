package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 水、电、各类气 统计枚举（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByTypeConstants {

    WATER_SUMMARY_PRODUCT_CODES("1", "kW.h", "ZNWS", "用水量"),

    ELECT_SUMMARY_PRODUCT_CODES("2","万吨", "ZNDB,ELECTRIC_VEHICLES,ELECTRIC_SCOOTER,PHOTOVOLTAIC_PANELS_METER", "用电量"),

    CARBON_GAS_METER("3","m³", "CARBON_GAS_METER", "二氧化碳用量"),

    NATURAL_GAS_METER("4","m³", "NATURAL_GAS_METER", "天然气用量"),

    OXYGEN_GAS_METER("5","m³", "OXYGEN_GAS_METER", "氧气用量"),

    COMPRESSED_GAS_METER("6","m³", "COMPRESSED_GAS_METER", "压缩空气用量");

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByTypeConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByTypeConstants of(String type) {
        for (EnergyOverviewByTypeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static EnergyOverviewByTypeConstants ofName(String name) {
        for (EnergyOverviewByTypeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getName().toString(), name)) {
                return typeEnum;
            }
        }
        return null;
    }
}
