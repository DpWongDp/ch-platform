package com.sn.platform.module.security.controller.admin.facegroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "安全管理 - 人脸组管理更新 Request VO")
@Data
@ToString(callSuper = true)
public class FaceGroupDeleteReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3693")
    @NotNull(message = "主键id不能为空")
    private String id;

    @Schema(description = "对侧返回的人脸唯一标识")
    @NotNull(message = "对侧返回的人脸唯一标识")
    private String indexCode;
}
