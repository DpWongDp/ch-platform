package com.sn.platform.module.assets.enums.device;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * @author ZHH
 * @description  设备状态(notActive:禁用,online:在线,offline:离线,fault:故障)
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DeviceStatusEnum {

    NOT_ACTIVE("notActive", 0, "禁用"),
    ONLINE("online", 1, "在线"),
    OFFLINE("offline", 2, "离线"),
    FAULT("fault", 3, "故障");

    private final String value;
    private final Integer key;
    private final String remark;

    public static DeviceStatusEnum valueOfValue(String value) {
        return firstMatch(status -> status.getValue().equals(value), values());
    }

}
