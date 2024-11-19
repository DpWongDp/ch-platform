package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-碳排分析-光伏")
public class PhotovoltaicStatsRespVO {
    @Schema(description = "光伏站点数(个)")
    private Integer siteCount;
    
    @Schema(description = "光伏面板数(个)")
    private Integer panelCount;
    
    @Schema(description = "装机容量(MW)")
    private BigDecimal installedCapacity;
    
    @Schema(description = "累计发电量(kWh)")
    private BigDecimal totalGeneration;
    
    @Schema(description = "累计收益(元)")
    private BigDecimal totalIncome;
}