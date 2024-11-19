package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-清洁能源-充电桩")
public class ChargingPileTrendRespVO {
    @Schema(description = "时间点")
    private String time;
    
    @Schema(description = "充电量(kWh)")
    private BigDecimal chargingPower;
}