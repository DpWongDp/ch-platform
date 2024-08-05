package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author ZHH
 * @description 设备详情展示类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceProjectDetailDeviceRespDTO {
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备名称
     */
    private String correlationDeviceName;
    /**
     * 设备编码
     */
    private String deviceCode;
//    /**
//     * 设备属性
//     */
//    private List<DeviceAttributeListRespDTO> attributeList;
}
