package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 碳排量  碳减排（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByCarbonConstants {

    CARBON_EMISSIONS("年碳排量t", "t", "ELECTRIC_VEHICLES,ELECTRIC_SCOOTER", "碳排量"),

    CARBON_RE_EMISSIONS("减排量t","t", "PHOTOVOLTAIC_PANELS_METER", "减排量"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByCarbonConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByCarbonConstants of(String type) {
        for (EnergyOverviewByCarbonConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
