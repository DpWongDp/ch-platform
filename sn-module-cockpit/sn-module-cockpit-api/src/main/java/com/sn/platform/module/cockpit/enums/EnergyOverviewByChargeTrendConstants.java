package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 充电趋势（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByChargeTrendConstants {

    TOTAL(" 总量", "kW.h", "ELECTRIC_SCOOTER,ELECTRIC_VEHICLES", "总量"),

    VEHICLES("电动车","kW.h", "ELECTRIC_VEHICLES", "电动车"),

    SCOOTER("发电量","kW.h", "ELECTRIC_SCOOTER", "电瓶车"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByChargeTrendConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByChargeTrendConstants of(String type) {
        for (EnergyOverviewByChargeTrendConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
