package com.sn.platform.module.rules.controller.admin.techniquevolume.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 生产工艺物量更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TechniqueVolumeUpdateReqVO extends TechniqueVolumeBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24852")
    @NotNull(message = "主键ID不能为空")
    private String id;

}
