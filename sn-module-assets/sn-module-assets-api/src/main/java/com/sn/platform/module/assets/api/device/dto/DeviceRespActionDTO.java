package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;

/**
 * 设备联动专用设备实体
 */
@Data
public class DeviceRespActionDTO extends DeviceRespDTO{
    /**
     * 0关 1开
     */
    private int choice;
}
