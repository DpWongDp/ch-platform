package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-逆变器状态VO
 */
@Data
public class MeteringInverterStatusVO {

    @Schema(description = "在线")
    private BigDecimal online;

    @Schema(description = "离线")
    private BigDecimal offline;

    @Schema(description = "故障")
    private BigDecimal fault;


}
