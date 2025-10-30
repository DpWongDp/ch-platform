package com.sn.platform.module.cockpit.enums;

import lombok.Getter;

/**
 * 枚举类表示不同类型的警报。
 * 每个警报类型对应一个特定的值，用于表示该警报的类型。
 */
@Getter
public enum AlarmTypeEnum {

    /**
     * 用能警报，对应的值是"2"。
     */
    YNAlarm("用能警报", "2", "", ""),

    /**
     * 消防警报，对应的值是"4"。
     */
    XFAlarm("消防警报", "4", "消防系统", "fireAlarmSystem"),

    /**
     * 安防警报，对应的值是"1"。
     */
    AFAlarm("安防警报", "1", "", ""),

    /**
     * 设备报警，对应的值是"3"。
     */
    DEVAlarm("设备报警", "3", "", "");

    /**
     * 枚举类型对应的名称，使用String类型。
     */
    private final String alarmName;

    /**
     * 枚举类型对应的值，使用String类型。
     */
    private final String value;

    /**
     * 系统名称
     */
    private final String classifiedName;

    /**
     * 产品编码
     */
    private final String categoryCode;

    /**
     * 构造方法，初始化警报类型对应的值。
     *
     * @param alarmName 警报类型对应的名称
     * @param value 警报类型对应的值
     */
    AlarmTypeEnum(String alarmName, String value, String classifiedName, String categoryCode) {
        this.alarmName = alarmName;
        this.value = value;
        this.classifiedName = classifiedName;
        this.categoryCode = categoryCode;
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
        return code;
    }

    /**
     * 根据给定的值（value）获取对应的警报名称（alarmName）。
     * 如果没有找到对应的名称，则返回value本身。
     *
     * @param value 警报类型的值（如"2"）
     * @return 对应警报类型的名称（如用能警报），如果没有找到则返回value本身
     */
    public static String getAlarmNameByValue(String value) {
        for (AlarmTypeEnum type : AlarmTypeEnum.values()) {
            if (type.getValue().equals(value)) {
                return type.getAlarmName();
            }
        }
        return value;
    }

    public static String getAlarmCodeByCode(String code) {
        for (AlarmTypeEnum type : AlarmTypeEnum.values()) {
            if (type.name().equals(code)) {
                return type.getCategoryCode();
            }
        }
        return code;
    }
}
