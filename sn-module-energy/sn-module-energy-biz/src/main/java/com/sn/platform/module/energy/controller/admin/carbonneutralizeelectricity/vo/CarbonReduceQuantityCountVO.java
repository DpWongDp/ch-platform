package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 统计-碳减排量
 * @author LLD
 * @date 2024/5/22
 */
@Data
public class CarbonReduceQuantityCountVO {

    @Schema(description = "累计碳减排")
    private BigDecimal reduceTotal;

    @Schema(description = "累计绿电减排")
    private BigDecimal greenElectricity;

    @Schema(description = "累计充电减排")
    private BigDecimal charging;
}
