package com.sn.platform.module.energy.enums.standard;

import java.util.Objects;

/**
 * 基准值配置表常量枚举
 */
public enum StandardConstants {


    AREA("面积", 5),
    PERSON_COUNT("人数", 4),
    WEATHER("气表", 3),
    WATER("水表", 2),
    ELECTRIC("电表", 1);

    private final String name;
    private final Integer key;

    StandardConstants(String name, Integer key) {
        this.name = name;
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public Integer getKey() {
        return key;
    }

    public static StandardConstants of(String name) {
        for (StandardConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getName(), name)) {
                return typeEnum;
            }
        }
        return null;
    }

    public static StandardConstants ofKey(Integer value) {
        for (StandardConstants typeEnum : values()) {
            if (Objects.equals(typeEnum.getKey(), value)) {
                return typeEnum;
            }
        }
        return null;
    }
}
