package com.sn.platform.module.energy.enums;

import lombok.Getter;

/**
 * @author ZHH
 * @date 2023/12/20 15:09
 */
@Getter
public enum QuantityTypeConstants {

    PAINTING(0, "涂装", "单位产品用电量" , "单位用电量", "用电量", "㎡"),
    WELD_SEAM(1, "焊缝", "单位产品用水量", "单位用水量", "用水量", "m"),
    STRUCTURE(2, "结构", "单位产品用气量", "单位用气量", "用气量", "kg");

    private Integer key;
    private String value;

    private String title;

    private String titleTemp;

    private String titleTemp1;

    private String unit;

    QuantityTypeConstants(Integer key, String value, String title, String titleTemp, String titleTemp1, String unit) {
        this.key = key;
        this.value = value;
        this.title = title;
        this.titleTemp = titleTemp;
        this.titleTemp1 = titleTemp1;
        this.unit = unit;
    }

    public static QuantityTypeConstants of(Integer key) {
        QuantityTypeConstants[] alarmGrades = QuantityTypeConstants.values();
        for (int i = 0; i < alarmGrades.length; i++) {
            if (alarmGrades[i].getKey().equals(key)) {
                return alarmGrades[i];
            }
        }
        return null;
    }
}
