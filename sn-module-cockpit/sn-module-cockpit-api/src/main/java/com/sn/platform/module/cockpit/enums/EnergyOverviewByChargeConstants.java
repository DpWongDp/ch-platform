package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举充电桩电动车、电瓶车（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByChargeConstants {

    ELECTRIC_VEHICLES("电动车充电量", "kW.h", "ELECTRIC_VEHICLES", "电动车"),

    ELECTRIC_SCOOTER("电瓶车发电量","kw.h", "ELECTRIC_SCOOTER", "电瓶车"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByChargeConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByChargeConstants of(String type) {
        for (EnergyOverviewByChargeConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
