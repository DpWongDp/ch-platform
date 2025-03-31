package com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 管理后台 - 设备与摄像头绑定新增/修改 Request VO
 */
@Schema(description = "管理后台 - 设备与摄像头绑定新增/修改 Request VO")
@Data
public class SecurityDeviceVideoRelationReqVO {

    @Schema(description = "主键ID", example = "15024")
    private String id;

    @Schema(description = "摄像头第三方标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "2108")
    @NotBlank(message = "摄像头第三方标识不能为空")
    private String cameraId;

    @Schema(description = "设备第三方标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "abc123")
    @NotBlank(message = "设备第三方标识不能为空")
    private String thirdId;
}

