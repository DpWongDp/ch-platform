package com.sn.platform.module.bpm.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 工单派单方式枚举
 * 用于描述工单是否设置为自动派单
 * 1 - 自动派单
 * 0 - 手动派单
 */
@Getter
@AllArgsConstructor
public enum DispatchTypeEnum {
    /**
     * 自动派单
     */
    AUTO(1, "自动派单"),

    /**
     * 手动派单
     */
    MANUAL(0, "手动派单");

    private final int value;
    private final String description;

    /**
     * 根据 value 获取对应的枚举
     *
     * @param value 派单方式的值
     * @return DispatchTypeEnum 对应的枚举值
     * @throws IllegalArgumentException 如果找不到对应的枚举
     */
    public static DispatchTypeEnum fromValue(int value) {
        for (DispatchTypeEnum type : DispatchTypeEnum.values()) {
            if (type.getValue() == value) {
                return type;
            }
        }
        throw new IllegalArgumentException("未找到对应的派单方式: " + value);
    }

    /**
     * 判断是否为自动派单
     *
     * @param value 派单方式的值
     * @return true 如果是自动派单；否则 false
     */
    public static boolean isAuto(int value) {
        return AUTO.getValue() == value;
    }

    /**
     * 判断是否为手动派单
     *
     * @param value 派单方式的值
     * @return true 如果是手动派单； 否则 false
     */
    public static boolean isManual(int value) {
        return MANUAL.getValue() == value;
    }
}

