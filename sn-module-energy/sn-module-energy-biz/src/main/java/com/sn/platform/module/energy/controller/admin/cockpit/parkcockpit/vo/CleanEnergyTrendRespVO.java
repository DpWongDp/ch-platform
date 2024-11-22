
package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-清洁能源-光伏")
public class CleanEnergyTrendRespVO {
    @Schema(description = "时间点")
    private String time;
    
    @Schema(description = "售电量(kWh)")
    private BigDecimal gridSales;
    
    @Schema(description = "自用量(kWh)")
    private BigDecimal selfUse;
    
    @Schema(description = "发电量(kWh)")
    private BigDecimal generation;
}