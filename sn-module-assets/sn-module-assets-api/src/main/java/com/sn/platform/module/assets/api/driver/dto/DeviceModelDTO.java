package com.sn.platform.module.assets.api.driver.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description ="获取区域设备dto")
@Data
public class DeviceModelDTO {
    @Schema(name ="设备code")
    private String deviceCode;

    @Schema(name ="设备属性")
    private String attr;
}
