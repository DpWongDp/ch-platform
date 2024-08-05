package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 水、电、各类气 统计枚举（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergyOverviewWeatherConstants {

    TEMPERATURE("1", "℃", "PHOTOVOLTAIC_PANELS_METER", "温度"),

    HUMIDITY("2","%", "PHOTOVOLTAIC_PANELS_METER", "湿度"),

    SOLAR_RADIATION("3","W/㎡", "PHOTOVOLTAIC_PANELS_METER", "太阳辐射"),

    SUNLIGHT_DURATION("4","h", "PHOTOVOLTAIC_PANELS_METER", "日照时长");

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergyOverviewWeatherConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergyOverviewWeatherConstants of(String type) {
        for (EnergyOverviewWeatherConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static EnergyOverviewWeatherConstants ofName(String name) {
        for (EnergyOverviewWeatherConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getName().toString(), name)) {
                return typeEnum;
            }
        }
        return null;
    }
}
