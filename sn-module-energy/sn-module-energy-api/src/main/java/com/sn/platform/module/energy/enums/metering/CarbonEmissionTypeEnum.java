package com.sn.platform.module.energy.enums.metering;

import java.util.Objects;

/**
 * 碳排放类型枚举
 */
public enum CarbonEmissionTypeEnum {

    CARBON_EMISSION("碳排量",1),
    CARBON_REDUCTION("碳减排",2 );

    private final String name;
    private final Integer key;

    CarbonEmissionTypeEnum(String name, Integer key) {
        this.name = name;
        this.key = key;
    }

    public static CarbonEmissionTypeEnum of(String name) {
        for (CarbonEmissionTypeEnum typeEnum : values()) {
            if (Objects.equals(typeEnum.getName(), name)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static CarbonEmissionTypeEnum ofKey(Integer value) {
        for (CarbonEmissionTypeEnum typeEnum : values()) {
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