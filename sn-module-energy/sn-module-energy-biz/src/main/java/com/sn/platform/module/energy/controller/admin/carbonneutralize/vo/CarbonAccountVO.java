package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 碳账户
 * @author LLD
 * @date 2024/5/21
 */
@Data
public class CarbonAccountVO {

    @Schema(description = "碳配额", example = "0.00")
    private BigDecimal carbonBalance;

    @Schema(description = "碳排放", example = "0.00")
    private BigDecimal carbonLetOut;

    @Schema(description = "盈缺", example = "0.00")
    private BigDecimal profit;

    @Schema(description = "盈缺预估值", example = "0.00")
    private BigDecimal profitValue;

    @Schema(description = "碳交易", example = "0.00")
    private BigDecimal carbonTrading;

    @Schema(description = "CCER", example = "0.00")
    private BigDecimal carbonCcer;
}
