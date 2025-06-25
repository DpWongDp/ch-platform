package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "设备离线情况列表类")
public class DeviceOfflineStatusDTO {

    /**
     * 设备编码。
     */
    private String deviceCode;

    /**
     * 设备名称。
     */
    private String deviceName;

    /**
     * 子系统名称。
     */
    private String categoryName;

    /**
     * 设备区域。
     */
    private String deviceLocation;

    /**
     * 设备状态。
     */
    private String state;
}
