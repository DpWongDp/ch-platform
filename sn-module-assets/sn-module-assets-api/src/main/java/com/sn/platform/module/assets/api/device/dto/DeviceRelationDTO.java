package com.sn.platform.module.assets.api.device.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceRelationDTO {
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 空间位置
     */
    private String spaceName;
    /**
     * 绑定的摄像头编码
     */
    private String cameraId;
    /**
     * 绑定状态（0：未绑定，1：已绑定）
     */
    private Integer bindStatus;

}