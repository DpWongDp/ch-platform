package com.sn.platform.framework.common.enums;

import java.util.HashMap;
import java.util.Map;

public enum ChannelEnum {
    A_IN("A入", "1001856$1$0$0"),
    A_OUT("A出", "1001410$1S0$0"),
    C_IN("C入", "1001415$1$0$0"),
    C_OUT("C出", "1001423$1$0$0");

    private final String name;
    private final String value;

    // 名称到枚举的映射
    private static final Map<String, ChannelEnum> NAME_TO_EVENT = new HashMap<>();

    static {
        for (ChannelEnum event : values()) {
            NAME_TO_EVENT.put(event.getName(), event);
        }
    }

    ChannelEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    /**
     * 解析通道值的前缀数字
     * @return 前缀的数值
     */
    public long parsePrefixNumber() {
        int dollarIndex = value.indexOf('$');
        if (dollarIndex != -1) {
            return Long.parseLong(value.substring(0, dollarIndex));
        }
        throw new IllegalStateException("Value has wrong format: " + value);
    }

    /**
     * 获取通道值的后缀部分
     * @return $符号后的所有内容
     */
    public String getSuffix() {
        int dollarIndex = value.indexOf('$');
        if (dollarIndex != -1) {
            return value.substring(dollarIndex);
        }
        return value;
    }

    /**
     * 检查值中是否包含特殊格式（如S字符）
     * @return 是否包含特殊格式
     */
    public boolean hasSpecialFormat() {
        return value.contains("S");
    }

    /**
     * 通过名称获取枚举实例
     * @param name 通道名称（如"A入"）
     * @return 对应的枚举实例
     */
    public static ChannelEnum fromName(String name) {
        ChannelEnum event = NAME_TO_EVENT.get(name);
        if (event == null) {
            throw new IllegalArgumentException("未知的通道名称: " + name);
        }
        return event;
    }

    @Override
    public String toString() {
        return name + ": " + value;
    }
}
