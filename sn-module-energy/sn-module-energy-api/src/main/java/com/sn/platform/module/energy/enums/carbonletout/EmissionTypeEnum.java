package com.sn.platform.module.energy.enums.carbonletout;

/**
 * 排放类型
 * @author LLD
 * @date 2024/5/24
 */
public enum EmissionTypeEnum {

    EMISSION_TYPE_1(1, "输电过程"),
    EMISSION_TYPE_2(2, "固定燃烧"),
    EMISSION_TYPE_3(3, "移动燃烧"),
    EMISSION_TYPE_4(4, "工业生产过程"),
    EMISSION_TYPE_5(5, "农业活动"),
    EMISSION_TYPE_6(6, "土地利用变化"),
    EMISSION_TYPE_7(7, "固体废物处理"),
    EMISSION_TYPE_8(8, "供热过程"),
    ;


    private Integer value;

    private String name;

    EmissionTypeEnum(Integer value, String name) {
        this.value = value;
        this.name = name;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
