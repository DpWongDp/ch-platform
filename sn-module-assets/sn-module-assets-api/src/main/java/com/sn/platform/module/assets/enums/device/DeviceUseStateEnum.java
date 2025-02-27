package com.sn.platform.module.assets.enums.device;

/**
 * 设备使用状态枚举类
 * @author LLD
 * @date 2024/4/1
 */
public enum DeviceUseStateEnum {

    /**
     * 使用中
     */
    use,
    /**
     * 报废
     */
    scrap,
    ;

    public String getId() {
        return name();
    }
}
