package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-发电收益VO
 */
@Data
public class MeteringPowerBenefitStaticVO {

    @ExcelProperty(value =  "统计时间", index = 0)
    @Schema(description = "统计时间")
    private String time;

    @ExcelProperty(value =  "发电量（kW.h）", index = 1)
    @Schema(description = "发电量（kW.h）")
    private BigDecimal total;

    @ExcelProperty(value =  "总收益(元)", index = 2)
    @Schema(description = "总收益(元)")
    private BigDecimal totalIncome;

    @ExcelProperty(value =  "自用量(kwh)", index = 3)
    @Schema(description = "自用量(kwh)")
    private BigDecimal self;

    @ExcelProperty(value =  "自用电费单价(元)", index = 4)
    @Schema(description = "自用电费单价(元)")
    private BigDecimal selfPrice;

    @ExcelProperty(value =  "自用收益(元)", index = 5)
    @Schema(description = "自用收益(元)")
    private BigDecimal selfIncome;

    @ExcelProperty(value =  "售电量(kwh)", index = 6)
    @Schema(description = "售电量(kwh)")
    private BigDecimal sale;

    @ExcelProperty(value =  "售电电费单价(元)", index = 7)
    @Schema(description = "售电电费单价(元)")
    private BigDecimal salePrice;

    @ExcelProperty(value =  "售电收益(元)", index = 8)
    @Schema(description = "售电收益(元)")
    private BigDecimal saleIncome;
}
