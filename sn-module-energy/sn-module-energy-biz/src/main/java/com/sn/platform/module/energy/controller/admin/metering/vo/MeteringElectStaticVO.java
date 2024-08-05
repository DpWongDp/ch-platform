package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-发电量统计VO
 */
@Data
public class MeteringElectStaticVO {

    @Schema(description = "今日发电量")
    private BigDecimal today;

    @Schema(description = "今日收益")
    private BigDecimal todayIncome;

    @Schema(description = "本月发电量")
    private BigDecimal thisMonth;

    @Schema(description = "本月收益")
    private BigDecimal thisMonthIncome;

    @Schema(description = "本年发电量")
    private BigDecimal thisYear;

    @Schema(description = "本年收益")
    private BigDecimal thisYearIncome;

    @Schema(description = "累计发电量")
    private BigDecimal total;

    @Schema(description = "累计收益")
    private BigDecimal totalIncome;

}
