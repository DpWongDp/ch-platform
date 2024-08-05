package com.sn.platform.module.assets.enums.device;

/**
 * 数据类型枚举类
 * @author LLD
 * @date 2024/7/16
 */
public enum DeviceDataTypeEnum {

    INT("整数型", 0),
    LONG("长整形", 1),
    FLOAT("单精度浮点型", 2),
    DOUBLE("双精度浮点型", 3),
    BOOLEAN("布尔型", 4),
    TEXT("字符串", 5),
    DATE("时间型", 6),
    ENUM("枚举", 7),
    ARRAY("数组", 8),
    OBJECT("结构体", 9),
    FILE("文件", 10),
    GEO_POINT("地理位置", 11),
    PASSWORD("密码", 12),
    ;

    private String name;
    private Integer value;

    DeviceDataTypeEnum(String name, Integer value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }
}
