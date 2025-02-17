package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 用电统计VO
 * @author LLD
 * @date 2024/12/27
 */
@Data
public class ElectricityStatisticsDTO {

    @Schema(description = "本日用电/水量")
    private BigDecimal dayTotal;

    @Schema(description = "本周用电/水量")
    private BigDecimal weekTotal;

    @Schema(description = "本月用电/水量")
    private BigDecimal monthTotal;

    @Schema(description = "上月用电/水量")
    private BigDecimal lastMonthTotal;

    @Schema(description = "用电/水量月同比")
    private BigDecimal monthYoy;

    @Schema(description = "本年用电/水量")
    private BigDecimal yearTotal;

}
