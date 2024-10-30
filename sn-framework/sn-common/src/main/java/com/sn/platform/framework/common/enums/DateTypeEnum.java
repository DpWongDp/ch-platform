package com.sn.platform.framework.common.enums;

/**
 * 禁止使用
 */
@Deprecated
public enum DateTypeEnum {
    YEAR("year","年","DATE"),
    MONTH("month","月","DATE"),
    WEEK("week","周","DATE"),

    DAY("day","天","DATE"),
    HOUR("hour","时","DATE");
    private final String describe;
    private final String value;
    private final String attr;

    public String getDescribe() {
        return describe;
    }

    public String getValue() {
        return value;
    }

    public String getAttr(){
        return attr;
    }
    DateTypeEnum(String value, String describe, String attr){
        this.value=value;
        this.describe=describe;
        this.attr=attr;
    }
    /**
     * 根据Key得到枚举的Value
     * 普通for循环遍历，比较判断
     *
     * @param key
     * @return
     */
    public static String getEnumType(String key,String value) {
        DateTypeEnum[] alarmGrades = DateTypeEnum.values();
        for (int i = 0; i < alarmGrades.length; i++) {
            if (alarmGrades[i].getAttr().equals(key)&&alarmGrades[i].getValue().equals(value)) {
                return alarmGrades[i].getDescribe();
            }
        }
        return null;
    }
    /**
     * <h2>通过 code 唯一编码转换成 {@link DateTypeEnum} 分析统计类型枚举类 </h2>
     *
     * @param value 唯一编码
     * @return {@link DateTypeEnum} 分析统计类型枚举类
     */
    public static DateTypeEnum of(String key, String value) {
        DateTypeEnum[] alarmGrades = DateTypeEnum.values();
        for (int i = 0; i < alarmGrades.length; i++) {
            if (alarmGrades[i].getAttr().equals(key) && alarmGrades[i].getValue().equals(value)) {
                return alarmGrades[i];
            }
        }
        return null;
    }
}
