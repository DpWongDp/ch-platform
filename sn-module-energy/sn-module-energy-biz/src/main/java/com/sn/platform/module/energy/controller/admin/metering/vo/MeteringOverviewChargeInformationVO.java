package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 驾驶舱充电桩系统-基础信息VO
 */
@Data
public class MeteringOverviewChargeInformationVO {

    @Schema(description = "收益")
    private BigDecimal income;

    @Schema(description = "充电时长")
    private BigDecimal chargeTime;

    @Schema(description = "充电量")
    private BigDecimal chargeCapacity;

    @Schema(description = "充电桩个数")
    private Integer total;

}
