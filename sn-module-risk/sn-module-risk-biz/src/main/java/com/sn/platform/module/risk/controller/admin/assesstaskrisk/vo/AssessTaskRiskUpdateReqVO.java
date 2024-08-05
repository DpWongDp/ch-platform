package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 风险评估任务-风险清单更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskRiskUpdateReqVO extends AssessTaskRiskBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18436")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
