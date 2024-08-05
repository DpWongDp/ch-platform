package com.sn.platform.module.maintenance.enums;

public enum MaintenanceEnums {
    MAINTENANCE_TYPE_MAINTAIN("0", "保养标准", "maintenance_type"),
    MAINTENANCE_TYPE_PATROL_INSPECTION("1", "巡检标准", "maintenance_type"),
    MAINTENANCE_ORDER_TYPE_1("0", "待派单", "maintenance_order_type"),
    MAINTENANCE_ORDER_TYPE_2("1", "处理中", "maintenance_order_type"),
    MAINTENANCE_ORDER_TYPE_3("2", "审核中", "maintenance_order_type"),
    MAINTENANCE_ORDER_TYPE_4("3", "已完成", "maintenance_order_type"),

    REPAIR_ORDER_TYPE_1("0", "待派单", "repair_order_type"),
    REPAIR_ORDER_TYPE_2("1", "处理中", "repair_order_type"),
    REPAIR_ORDER_TYPE_3("2", "已完成", "repair_order_type"),
    /**
     * 按年统计
     */
    YEAR("1", "year", "date"),
    /**
     * 按月统计
     */
    MONTH("2", "month", "date"),
    /**
     * 按天统计
     */
    DAY("3", "day", "date"),
    /**
     * 按小时统计
     */
    HOUR("4", "hour", "date"),
    /**
     * 按分钟统计
     */
    MINUTE("5", "minute", "date"),

    WEEK("6", "week", "date");
    private String describe;
    private String value;
    private String attr;

    public String getDescribe() {
        return describe;
    }

    public String getValue() {
        return value;
    }

    public String getAttr() {
        return attr;
    }

    MaintenanceEnums(String value, String describe, String attr) {
        this.value = value;
        this.describe = describe;
        this.attr = attr;
    }

    /**
     * 根据Key得到枚举的Value
     * 普通for循环遍历，比较判断
     *
     * @param key
     * @return
     */
    public static String getEnumType(String key, String value) {
        MaintenanceEnums[] alarmGrades = MaintenanceEnums.values();
        for (int i = 0; i < alarmGrades.length; i++) {
            if (alarmGrades[i].getAttr().equals(key) && alarmGrades[i].getValue().equals(value)) {
                return alarmGrades[i].getDescribe();
            }
        }
        return null;
    }

    /**
     * <h2>通过 code 唯一编码转换成 {@link MaintenanceEnums} 分析统计类型枚举类 </h2>
     *
     * @param value 唯一编码
     * @return {@link MaintenanceEnums} 分析统计类型枚举类
     */
    public static MaintenanceEnums of(String key, String value) {
        MaintenanceEnums[] alarmGrades = MaintenanceEnums.values();
        for (MaintenanceEnums ast : MaintenanceEnums.values()) {
            for (int i = 0; i < alarmGrades.length; i++) {
                if (alarmGrades[i].getAttr().equals(key) && alarmGrades[i].getDescribe().equals(value)) {
                    return alarmGrades[i];
                }
            }
        }
        return null;
    }
}
