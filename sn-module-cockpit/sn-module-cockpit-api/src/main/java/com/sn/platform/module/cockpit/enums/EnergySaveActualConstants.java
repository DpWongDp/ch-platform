package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

import java.util.Objects;

/**
 *  分类枚举 电表统计 光伏板、充电桩（产品code）
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum EnergySaveActualConstants {

    PLAN("计划量", "kW.h", "ZNWS", "计划量"),

    ACTUAL("计划量","kW.h", "PHOTOVOLTAIC_PANELS_METER", "实际量"),

  ;

    private String name;

    private String unit;

    private String type;

    private String title;


    EnergySaveActualConstants(String name, String unit, String type , String title) {
        this.name = name;
        this.unit = unit;
        this.type = type;
        this.title = title;
    }

    public static EnergySaveActualConstants of(String type) {
        for (EnergySaveActualConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getType().toString(), type)) {
                return typeEnum;
            }
        }
        return null;
    }
}
