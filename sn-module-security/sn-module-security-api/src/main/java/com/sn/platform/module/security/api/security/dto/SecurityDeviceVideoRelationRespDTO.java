package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SecurityDeviceVideoRelationRespDTO {
    @Schema(description = "设备编号", example = "2108")
    private String deviceCode;

    @Schema(description = "摄像头第三方标识", example = "abc123")
    private String cameraId;
}
