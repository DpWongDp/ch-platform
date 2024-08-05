package com.sn.platform.module.risk.controller.admin.inspectplanbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全检查计划&检查项目关系更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanBindUpdateReqVO extends InspectPlanBindBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3576")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
