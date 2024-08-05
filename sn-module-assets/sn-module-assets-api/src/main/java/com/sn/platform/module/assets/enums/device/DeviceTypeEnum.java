package com.sn.platform.module.assets.enums.device;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  device:直连设备,gateway:网关设备,childrenDevice:网关子设备
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DeviceTypeEnum {

    /**
     * device:直连设备,gateway:网关设备,childrenDevice:网关子设备
     */
    DEVICE("device"),
    GATEWAY("gateway"),
    CHILDREN_DEVICE("childrenDevice");

    private final String value;

}
