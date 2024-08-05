package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-top5充电收益排行信息VO
 */
@Data
public class MeteringChargeFeeTopVO {

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "收益")
    private BigDecimal value;

}
