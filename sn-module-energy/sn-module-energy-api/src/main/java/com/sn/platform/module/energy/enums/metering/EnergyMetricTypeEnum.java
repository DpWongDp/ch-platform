package com.sn.platform.module.energy.enums.metering;

import java.util.Objects;

/**
 * 用水用电趋势 判断统计用量还是统计用能成本
 */

public enum EnergyMetricTypeEnum {

    USAGE("使用量", 1),
    COST("使用费用", 2);

    private final String name;
    private final Integer key;

    EnergyMetricTypeEnum(String name, Integer key) {
        this.name = name;
        this.key = key;
    }

    public static EnergyMetricTypeEnum of(String name) {
        for (EnergyMetricTypeEnum typeEnum : values()) {
            if (Objects.equals(typeEnum.getName(), name)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static EnergyMetricTypeEnum ofKey(Integer value) {
        for (EnergyMetricTypeEnum typeEnum : values()) {
            if (Objects.equals(typeEnum.getKey(), value)) {
                return typeEnum;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public Integer getKey() {
        return key;
    }
}
