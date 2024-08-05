package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 碳管理统计 VO
 * @author LLD
 * @date 2024/5/21
 */
@Data
public class CarbonManageCountVO {

    @Schema(description = "碳配额")
    private BigDecimal carbonQuota;

    @Schema(description = "碳配额估值")
    private BigDecimal carbonQuotaPrice;

    @Schema(description = "CCER")
    private BigDecimal ccerQuota;

    @Schema(description = "CCER估值")
    private BigDecimal ccerQuotaPrice;

    @Schema(description = "碳交易")
    private BigDecimal carbonTrading;

    @Schema(description = "碳交易估值")
    private BigDecimal carbonTradingPrice;

}
