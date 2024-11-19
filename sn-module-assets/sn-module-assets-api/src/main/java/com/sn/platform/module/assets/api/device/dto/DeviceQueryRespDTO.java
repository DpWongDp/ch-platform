package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;

@Data
public class DeviceQueryRespDTO {

    private Long id;
    private String deviceName;
    private String deviceCode;
    private String state;
    private String thirdId;
    private String productCodes;
    private String productId;

    public static DeviceQueryRespDTO of() {
        return new DeviceQueryRespDTO();
    }
}
