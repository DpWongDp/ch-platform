package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author gxwc
 */

@Schema(description = "管理后台 - 统计本年各能源的统计 Response VO")
@Data
@ToString(callSuper = true)
public class MeteringOverviewYearRespVO {

    @Schema(description = "类型")
    private String name;

    @Schema(description = "类型枚举(1:电,2:水,3:气,4:年费,5:碳排放量,6:碳减排放量)")
    private Integer type;

    @Schema(description = "统计本年度的值")
    private BigDecimal value;

    @Schema(description = "环比")
    private BigDecimal chain;

    @Schema(description = "总数")
    private BigDecimal total;
}
