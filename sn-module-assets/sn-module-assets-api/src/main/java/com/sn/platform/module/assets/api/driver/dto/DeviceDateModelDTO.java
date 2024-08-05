package com.sn.platform.module.assets.api.driver.dto;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DeviceDateModelDTO extends DeviceRespDTO {
    @Schema(name = "设备code")
    private String deviceCode;

    @Schema(name = "设备属性")
    private String attr;

    @Schema(name = "属性值")
    private String value;
}
