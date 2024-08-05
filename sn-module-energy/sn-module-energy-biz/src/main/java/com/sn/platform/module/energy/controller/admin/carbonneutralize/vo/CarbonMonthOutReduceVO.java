package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 碳月排放、减少 VO
 * @author LLD
 * @date 2024/5/22
 */
@Data
public class CarbonMonthOutReduceVO {

    @Schema(description = "本月碳排放量")
    private BigDecimal carbonLetOut;

    @Schema(description = "本月碳排放环比")
    private BigDecimal carbonLetOutQoq;

    @Schema(description = "本月碳排放同比")
    private BigDecimal carbonLetOutYoy;

    @Schema(description = "本月碳排放环比值")
    private BigDecimal carbonLetOutMonthQoq;

    @Schema(description = "本月碳排放同比值")
    private BigDecimal carbonLetOutYearYoy;

    @Schema(description = "本月碳减排量")
    private BigDecimal carbonReduce;

    @Schema(description = "本月碳减排量环比值")
    private BigDecimal carbonReduceMonthQoq;

    @Schema(description = "本月碳减排量同比值")
    private BigDecimal carbonReduceYearYoy;

    @Schema(description = "本月碳减排量环比")
    private BigDecimal carbonReduceQoq;

    @Schema(description = "本月碳减排量同比")
    private BigDecimal carbonReduceYoy;

    @Schema(description = "本月碳减排折标煤")
    private BigDecimal carbonReduceCoal;

    @Schema(description = "本月碳减排折标煤月环比值")
    private BigDecimal carbonReduceCoalMonthQoq;

    @Schema(description = "本月碳减排折标煤年同比值")
    private BigDecimal carbonReduceCoalYearYoy;

    @Schema(description = "本月碳减排折标煤环比")
    private BigDecimal carbonReduceCoalQoq;

    @Schema(description = "本月碳减排折标煤同比")
    private BigDecimal carbonReduceCoalYoy;

    @Schema(description = "本月碳减排等效植树")
    private BigDecimal carbonReduceTree;

    @Schema(description = "本月碳减排等效植树月环比值")
    private BigDecimal carbonReduceTreeMonthQoq;

    @Schema(description = "本月碳减排等效植树年同比值")
    private BigDecimal carbonReduceTreeYearYoy;

    @Schema(description = "本月碳减排等效植树环比")
    private BigDecimal carbonReduceTreeQoq;

    @Schema(description = "本月碳减排等效植树同比")
    private BigDecimal carbonReduceTreeYoy;
}
