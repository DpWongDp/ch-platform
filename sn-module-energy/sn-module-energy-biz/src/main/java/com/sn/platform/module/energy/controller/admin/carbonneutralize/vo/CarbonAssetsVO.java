package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 碳资产 VO
 * @author LLD
 * @date 2024/5/21
 */
@Data
public class CarbonAssetsVO {

    @Schema(description = "碳资产总数", example = "0.00")
    private BigDecimal carbonTotal;

    @Schema(description = "碳配额", example = "0.00")
    private BigDecimal carbonBalance;

    @Schema(description = "CCER", example = "0.00")
    private BigDecimal carbonCcer;

    @Schema(description = "碳配额比例", example = "0.00")
    private BigDecimal carbonBalanceScale;

    @Schema(description = "CCER比例", example = "0.00")
    private BigDecimal carbonCcerScale;

}
