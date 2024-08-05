package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author laona
 * @since 2023/12/26
 */
@Schema(description = "风险辨识评估-本年度辨识范围及对象 Resp VO")
@Data
public class RiskInfoCountRespVO implements Serializable {

    @Schema(description = "风险范围总数")
    private BigDecimal riskRangeTotal;

    @Schema(description = "风险对象总数")
    private BigDecimal riskObjectTotal;

    @Schema(description = "可接受风险总数")
    private BigDecimal riskAcceptTotal;

    @Schema(description = "不可接受风险总数")
    private BigDecimal riskRejectTotal;

    @Schema(description = "可接受风险百分比")
    private BigDecimal acceptPercent;

    @Schema(description = "不可接受风险百分比")
    private BigDecimal rejectPercent;
    /**
     * 总数
     */
    @Schema(description = "总数")
    private BigDecimal total;
    /**
     * 年同比
     */
    @Schema(description = "年同比")
    private BigDecimal yearYOY;
}
