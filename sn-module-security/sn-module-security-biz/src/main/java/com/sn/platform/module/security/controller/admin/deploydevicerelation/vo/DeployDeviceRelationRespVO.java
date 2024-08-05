package com.sn.platform.module.security.controller.admin.deploydevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 人员与人脸组关系 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeployDeviceRelationRespVO extends DeployDeviceRelationBaseVO {

    @Schema(description = "人脸组布控ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30047")
    private String deployId;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String deviceCode;

    @Schema(description = "第三方标识符", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cameraIndexCodes;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
