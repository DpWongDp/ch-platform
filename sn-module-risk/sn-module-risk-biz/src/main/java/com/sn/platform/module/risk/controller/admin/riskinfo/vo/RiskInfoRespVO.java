package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全风险管理-风险清单 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RiskInfoRespVO extends RiskInfoBaseVO {

    @Schema(description = "报告清单关联Id")
    private Long reportRiskId;

    @Schema(description = "报告描述信息")
    private String taskRiskDescription;

    @Schema(description = "报告是否修改")
    private Integer reportUpdated;
}
