package com.sn.platform.module.rule.controller.admin.ruleinfo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>告警规则报表VO</h1>
 * @author laona
 * @since 2024-11-04
 */
@Data
@Schema(description = "管理后台 - 告警规则报表VO")
public class RuleReportVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -5018813022656120680L;
    
    @Schema(description = "总数")
    private BigDecimal total;
    
    @Schema(description = "启用")
    private BigDecimal enabled;
    
    
    @Schema(description = "禁用")
    private BigDecimal disabled;
    
    
    public static RuleReportVO ofWithDefaultValue() {
        RuleReportVO result = new RuleReportVO();
        result.setTotal(BigDecimal.ZERO);
        result.setEnabled(BigDecimal.ZERO);
        result.setDisabled(BigDecimal.ZERO);
        return result;
    }
}
