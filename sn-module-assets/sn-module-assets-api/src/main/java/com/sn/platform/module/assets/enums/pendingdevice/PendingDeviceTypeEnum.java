package com.sn.platform.module.assets.enums.pendingdevice;

/**
 * 待定设备类型枚举类
 * @author LLD
 * @date 2024/3/19
 */
public enum PendingDeviceTypeEnum {
    /**
     * 1 60t半龙门桥式起重机 2 100t双梁桥式起重机 3 350t双梁桥式起重机
     * 4 数控切割机 5 三辊卷板机 6 焊接设备 7 滚轮架 8 打砂设备 9 喷涂设备
     */
    TYPE1(1, "60t半龙门桥式起重机"),
    TYPE2(2, "100t双梁桥式起重机"),
    TYPE3(3, "350t双梁桥式起重机"),
    TYPE4(4, "数控切割机"),
    TYPE5(5, "三辊卷板机"),
    TYPE6(6, "焊接设备"),
    TYPE7(7, "滚轮架"),
    TYPE8(8, "打砂设备"),
    TYPE9(9, "喷涂设备"),
    ;


    PendingDeviceTypeEnum(Integer value, String name) {
        this.value = value;
        this.name = name;
    }

    /**
     * 类型值
     */
    private Integer value;
    /**
     * 类型描述
     */
    private String name;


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
