package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-能效驾驶舱-用水用电趋势返回值对象")
public class EnergyTrendAnalysisRespVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -898734320869203699L;

    @Schema(description = "时间")
    private String time;

    @Schema(description = "本期用量")
    private BigDecimal currentUsage;

    @Schema(description = "上年同期用量")
    private BigDecimal previousUsage;

    @Schema(description = "本期成本")
    private BigDecimal currentCost;

    @Schema(description = "上年同期成本")
    private BigDecimal previousCost;
}