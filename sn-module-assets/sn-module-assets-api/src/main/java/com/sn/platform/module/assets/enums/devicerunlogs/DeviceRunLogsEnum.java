package com.sn.platform.module.assets.enums.devicerunlogs;

import lombok.Getter;

/**
 * 启停日志枚举类
 * @author Lg
 * @date 2024/5/23
 */
@Getter
public enum DeviceRunLogsEnum {
    /**
     * online 状态
     * offline 状态
     */
    ONLINE("ONLINE",  "1", "在线状态"),
    OFFLINE("OFFLINE",  "0", "离线状态"),
    ;


    DeviceRunLogsEnum(String modelKey, String value, String remark) {
        this.modelKey = modelKey;
        this.value = value;
        this.remark = remark;
    }

    /**
     * 物模型Key
     */
    private String modelKey;
    /**
     * 数值
     */
    private String value;
    /**
     * 备注
     */
    private String remark;

}
