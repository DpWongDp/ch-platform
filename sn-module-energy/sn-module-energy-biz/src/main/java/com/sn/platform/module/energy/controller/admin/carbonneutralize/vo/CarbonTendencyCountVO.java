package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 碳交易趋势 VO
 * @author LLD
 * @date 2024/5/21
 */
@Data
public class CarbonTendencyCountVO {

    @Schema(description = "本年购入碳总量")
    private BigDecimal buyCarbon;

    @Schema(description = "本年购入碳总量价格")
    private BigDecimal buyCarbonPrice;

    @Schema(description = "本年售出碳总量")
    private BigDecimal sellCarbon;

    @Schema(description = "本年售出碳总量价格")
    private BigDecimal sellCarbonPrice;

    @Schema(description = "按月时间维度")
    private List<String> monthTime;

    @Schema(description = "交易量对应值")
    private List<BigDecimal> quantityValues;

    @Schema(description = "交易额对应值")
    private List<BigDecimal> priceValues;
}
