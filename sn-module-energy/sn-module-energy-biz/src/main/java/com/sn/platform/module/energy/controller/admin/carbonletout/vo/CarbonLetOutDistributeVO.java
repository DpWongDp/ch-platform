package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 碳减排分布统计 VO
 * @author LLD
 * @date 2024/5/23
 */
@Data
public class CarbonLetOutDistributeVO {

    @Schema(description = "绿电减排")
    private BigDecimal greenElectricity;

    @Schema(description = "充电减排")
    private BigDecimal charging;
}
