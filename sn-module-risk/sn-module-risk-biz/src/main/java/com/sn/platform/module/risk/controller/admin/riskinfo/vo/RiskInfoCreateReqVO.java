package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全风险管理-风险清单创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RiskInfoCreateReqVO extends RiskInfoBaseVO {

    @Schema(description = "风险评估id", example = "2")
    private Long assessTaskId;

    @Schema(description = "风险报告id", example = "2")
    private Long repostTaskId;
}
