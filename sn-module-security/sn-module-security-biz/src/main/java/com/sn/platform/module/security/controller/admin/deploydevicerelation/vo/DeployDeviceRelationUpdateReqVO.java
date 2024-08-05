package com.sn.platform.module.security.controller.admin.deploydevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 人员与人脸组关系更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeployDeviceRelationUpdateReqVO extends DeployDeviceRelationBaseVO {

    @Schema(description = "人脸组布控ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30047")
    @NotNull(message = "人脸组布控ID不能为空")
    private String deployId;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "设备编码不能为空")
    private String deviceCode;

    @Schema(description = "第三方标识符", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "第三方标识符不能为空")
    private String cameraIndexCodes;

}
