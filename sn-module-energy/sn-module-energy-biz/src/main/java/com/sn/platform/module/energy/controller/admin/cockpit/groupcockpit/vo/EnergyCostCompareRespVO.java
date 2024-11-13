package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "能耗分析-用能成本对比返回值对象")
public class EnergyCostCompareRespVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6043489741797499353L;

    @Schema(description = "时间名称")
    private String time;

    @Schema(description = "上年同期期成本")
    private BigDecimal previousCost;

    @Schema(description = "本期成本")
    private BigDecimal currentCost;

    @Schema(description = "单位")
    private String unit;
}