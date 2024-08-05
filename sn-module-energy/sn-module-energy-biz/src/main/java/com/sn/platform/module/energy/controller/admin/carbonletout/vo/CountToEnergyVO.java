package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 报表 - 按能源类型统计碳排放数据
 * @author LLD
 * @date 2024/5/20
 */
@Data
public class CountToEnergyVO {

    @Schema(description = "总碳排量", example = "0.00")
    private BigDecimal carbonTotal;

    @Schema(description = "月/年环比总量", example = "0.00")
    private BigDecimal qoqTotal;

    @Schema(description = "年同比总量", example = "0.00")
    private BigDecimal yearYoyTotal;

    @Schema(description = "电力碳排量", example = "0.00")
    private BigDecimal electricityCarbon;

//    @Schema(description = "水力碳排量", example = "0.00")
//    private BigDecimal waterCarbon;

    @Schema(description = "月/年环比", example = "0.00")
    private BigDecimal qoq;

    @Schema(description = "年同比", example = "0.00")
    private BigDecimal yearYoy;
}
