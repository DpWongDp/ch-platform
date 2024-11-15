package com.sn.platform.module.energy.enums.metering;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 用水用电趋势 判断统计用量还是统计用能成本
 */
@Getter
@AllArgsConstructor
public enum EnergyMetricTypeEnum {

    ELECTRICITY_USAGE(1, "电量"),
    ELECTRICITY_COST(2, "电费"),
    WATER_USAGE(3, "水量"),
    WATER_COST(4, "水费");

    private final Integer code;
    private final String desc;

    public static String getDesc(Integer code) {
        return Arrays.stream(values())
                .filter(type -> type.getCode().equals(code))
                .findFirst()
                .map(EnergyMetricTypeEnum::getDesc)
                .orElse("");
    }
}
