package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * 园区侧 集团侧 能碳统计 碳排分析 VO
 */
@Schema(description = "园区侧 集团侧 能碳统计 碳排分析VO")
@Data
@Accessors(chain = true)
public class CarbonEmissionVO {

    @Schema(description = "园区名称")
    private String name;

    @Schema(description = "碳排放量(tCO2e)")
    private BigDecimal emission;
    
    @Schema(description = "碳减排量(tCO2e)")
    private BigDecimal reduction;
}