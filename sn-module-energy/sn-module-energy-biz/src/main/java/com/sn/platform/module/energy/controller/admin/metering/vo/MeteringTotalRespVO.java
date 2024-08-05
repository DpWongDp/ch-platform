package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author gxwc
 */
@Data
@Schema(description = "能耗总量统计Response VO")
public class MeteringTotalRespVO {

    @Schema(description = "设备类型(1.电,2水,3气)")
    private Integer type;

    @Schema(description = "能耗总量")
    private BigDecimal value;
}
