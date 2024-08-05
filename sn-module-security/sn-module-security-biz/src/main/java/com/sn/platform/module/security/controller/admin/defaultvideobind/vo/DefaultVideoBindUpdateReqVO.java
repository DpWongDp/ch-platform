package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 安全管理默认摄像选择更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DefaultVideoBindUpdateReqVO extends DefaultVideoBindBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9888")
    @NotNull(message = "主键不能为空")
    private String id;

}
