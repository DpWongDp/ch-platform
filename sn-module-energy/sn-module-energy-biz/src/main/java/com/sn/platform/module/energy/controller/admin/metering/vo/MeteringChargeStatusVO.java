package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 充电桩系统-充电桩状态VO
 */
@Data
public class MeteringChargeStatusVO {

    @Schema(description = "充电")
    private BigDecimal onCharge;

    @Schema(description = "离线")
    private BigDecimal offline;

    @Schema(description = "故障")
    private BigDecimal fault;

    @Schema(description = "空闲")
    private BigDecimal free;


}
