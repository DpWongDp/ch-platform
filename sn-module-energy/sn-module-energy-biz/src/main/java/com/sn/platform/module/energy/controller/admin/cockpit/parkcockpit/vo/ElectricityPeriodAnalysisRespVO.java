package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-能耗峰平谷分析返回值对象")
public class ElectricityPeriodAnalysisRespVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6829308191440693707L;

    @Schema(description = "尖峰用电量")
    private BigDecimal peakUsage;

    @Schema(description = "峰时用电量")
    private BigDecimal highUsage;

    @Schema(description = "平时用电量")
    private BigDecimal normalUsage;

    @Schema(description = "谷时用电量")
    private BigDecimal valleyUsage;
}