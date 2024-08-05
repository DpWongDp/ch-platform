package com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - MES生产工艺更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ManufacturingTechniqueUpdateReqVO extends ManufacturingTechniqueBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30586")
    @NotNull(message = "主键ID不能为空")
    private String id;

}
