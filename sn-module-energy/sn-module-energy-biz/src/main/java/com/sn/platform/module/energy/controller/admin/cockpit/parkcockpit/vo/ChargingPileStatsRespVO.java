package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-碳排分析-充电桩")
public class ChargingPileStatsRespVO {
    @Schema(description = "充电桩数量(个)")
    private Integer pileCount;
    
    @Schema(description = "充电量(kWh)")
    private BigDecimal chargingPower;
    
    @Schema(description = "收益(元)")
    private BigDecimal income;
    
    @Schema(description = "充电时长(h)")
    private BigDecimal chargingDuration;
}