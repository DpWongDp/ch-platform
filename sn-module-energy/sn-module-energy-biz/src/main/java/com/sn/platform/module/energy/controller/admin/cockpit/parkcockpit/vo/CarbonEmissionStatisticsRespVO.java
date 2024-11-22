package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-能效驾驶舱-碳排统计返回值对象")
public class CarbonEmissionStatisticsRespVO {

    @Schema(description = "总碳排放量(tCO2e)")
    private BigDecimal carbonEmission;

    @Schema(description = "用电量(kWh)")
    private BigDecimal electricityUsage;

    @Schema(description = "用水量(m³)")
    private BigDecimal waterUsage;

    @Schema(description = "人均碳排放(tCO2e/人)")
    private BigDecimal perCapitaCarbonEmission;

    @Schema(description = "人均用电量(kWh/人)")
    private BigDecimal perCapitaElectricityUsage;

    @Schema(description = "人均用水量(m³/人)")
    private BigDecimal perCapitaWaterUsage;

    @Schema(description = "单位面积碳排放(tCO2e/m²)")
    private BigDecimal unitAreaCarbonEmission;

    @Schema(description = "单位面积用电量(kWh/m²)")
    private BigDecimal unitAreaElectricityUsage;

    @Schema(description = "单位面积用水量(m³/m²)")
    private BigDecimal unitAreaWaterUsage;
}