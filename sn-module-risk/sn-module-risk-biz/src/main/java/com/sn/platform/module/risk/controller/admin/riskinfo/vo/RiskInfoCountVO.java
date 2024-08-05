package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 风险统计VO
 * @author LLD
 * @date 2023/12/19
 */
@Schema(description = "管理后台 - 风险统计VO")
@Data
public class RiskInfoCountVO {

    @Schema(description = "风险范围总数")
    private Long riskRangeTotal;

    @Schema(description = "风险对象总数")
    private Long riskObjectTotal;

    @Schema(description = "可接受风险总数")
    private Long riskAcceptTotal;

    @Schema(description = "不可接受风险总数")
    private Long riskRejectTotal;

    @Schema(description = "可接受风险百分比")
    private BigDecimal acceptPercent;
}
