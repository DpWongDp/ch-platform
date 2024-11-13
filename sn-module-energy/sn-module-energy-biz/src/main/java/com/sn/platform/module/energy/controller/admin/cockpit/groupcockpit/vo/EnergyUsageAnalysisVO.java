package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;


@Data
@Accessors(chain = true)
@Schema(description = "能耗分析-用能分析返回值对象")
public class EnergyUsageAnalysisVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -1365096881437744947L;

    @Schema(description = "园区名称")
    private String parkName;

    @Schema(description = "上年同期用量")
    private BigDecimal previousUsage;

    @Schema(description = "本期用量")
    private BigDecimal currentUsage;
}



