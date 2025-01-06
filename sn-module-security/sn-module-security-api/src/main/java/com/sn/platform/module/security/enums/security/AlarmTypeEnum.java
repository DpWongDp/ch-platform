package com.sn.platform.module.security.enums.security;

/**
 * 枚举类表示不同类型的警报。
 * 每个警报类型对应一个特定的值，用于表示该警报的类型。
 */
public enum AlarmTypeEnum {

    /**
     * 用能警报，对应的值是"2"。
     */
    YNAlarm("2"),

    /**
     * 消防警报，对应的值是"4"。
     */
    XFAlarm("4"),

    /**
     * 安防警报，对应的值是"1"。
     */
    AFAlarm("1"),

    /**
     * 设备报警，对应的值是"3"。
     */
    DEVAlarm("3");

    /**
     * 枚举类型对应的值，使用String类型。
     */
    private final String value;

    /**
     * 构造方法，初始化警报类型对应的值。
     *
     * @param value 警报类型对应的值
     */
    AlarmTypeEnum(String value) {
        this.value = value;
    }

    /**
     * 获取枚举类型对应的值。
     *
     * @return 警报类型对应的值
     */
    public String getValue() {
        return value;
    }

    /**
     * 根据给定的警报类型代码（如YNAlarm）获取对应的值。
     *
     * @param code 警报类型的代码（如YNAlarm）
     * @return 对应警报类型的值，如果没有找到对应的类型，则返回null
     */
    public static String getValueByCode(String code) {
        for (AlarmTypeEnum type : AlarmTypeEnum.values()) {
            if (type.name().equals(code)) {
                return type.getValue();
            }
        }
        return null;
    }
}
