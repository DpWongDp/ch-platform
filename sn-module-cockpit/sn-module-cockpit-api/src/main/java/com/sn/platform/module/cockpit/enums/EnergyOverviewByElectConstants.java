package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 电表统计 光伏板、充电桩（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByElectConstants {

    CHARGING_STATION_METER("充电桩充电量", "kW.h", "ELECTRIC_VEHICLES,ELECTRIC_SCOOTER", "充电桩充电量"),

    PHOTOVOLTAIC_PANELS_METER("光伏板发电量","万吨", "INVERTER", "光伏板发电量"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByElectConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByElectConstants of(String type) {
        for (EnergyOverviewByElectConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
