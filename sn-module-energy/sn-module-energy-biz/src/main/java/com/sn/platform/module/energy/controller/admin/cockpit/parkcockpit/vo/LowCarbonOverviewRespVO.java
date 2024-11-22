package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-低碳节能-总览")
public class LowCarbonOverviewRespVO {
    @Schema(description = "碳减排量(tCO2e)")
    private BigDecimal carbonReduction;
    
    @Schema(description = "等效植树(棵)")
    private BigDecimal equivalentTrees;
    
    @Schema(description = "等效标煤(tce)")
    private BigDecimal equivalentCoal;
    
    @Schema(description = "节约能耗(kWh)")
    private BigDecimal energySaving;
    
    @Schema(description = "节约费用(元)")
    private BigDecimal costSaving;
}