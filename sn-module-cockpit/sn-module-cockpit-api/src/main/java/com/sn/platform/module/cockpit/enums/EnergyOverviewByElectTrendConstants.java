package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 发电趋势（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewByElectTrendConstants {

    USE(" 自用量", "kW.h", "PHOTOVOLTAIC_PANELS_METER", "自用量"),

    SALE("售电量","kW.h", "PHOTOVOLTAIC_PANELS_METER", "售电量"),

    TOTAL("发电量","kW.h", "PHOTOVOLTAIC_PANELS_METER", "发电量"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewByElectTrendConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewByElectTrendConstants of(String type) {
        for (EnergyOverviewByElectTrendConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
