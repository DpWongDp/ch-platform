package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 充电桩系统-充电收益VO
 */
@Data
public class MeteringChargeBenefitStaticVO {

    @ExcelProperty(value =  "统计时间", index = 0)
    @Schema(description = "统计时间")
    private String time;

    @ExcelProperty(value =  "充电量（kW.h）", index = 1)
    @Schema(description = "充电量（kW.h）")
    private BigDecimal total;

    @ExcelProperty(value =  " 充电时长（h）", index = 2)
    @Schema(description = " 充电时长（h）")
    private BigDecimal totalHour;

    @ExcelProperty(value =  "充电收益（元）", index = 3)
    @Schema(description = "充电收益（元）")
    private BigDecimal totalIncome;

    @ExcelProperty(value =  "电动车充电量（kW.h）", index = 4)
    @Schema(description = "电动车充电量（kW.h）")
    private BigDecimal vehicles;

    @ExcelProperty(value =  "电动车充电时长（h）", index = 5)
    @Schema(description = "电动车充电时长（h）")
    private BigDecimal vehiclesHour;

    @ExcelProperty(value =  "电动车充电收益（元）", index = 6)
    @Schema(description = "电动车充电收益（元）")
    private BigDecimal vehiclesIncome;

    @ExcelProperty(value =  "电动车收益占比（%）", index = 7)
    @Schema(description = "电动车收益占比（%）")
    private BigDecimal vehiclesRate;


    @ExcelProperty(value =  "电瓶车充电量（kW.h）", index = 8)
    @Schema(description = "电瓶车充电量（kW.h）")
    private BigDecimal scooter;

    @ExcelProperty(value =  "电瓶车充电时长（h）", index = 9)
    @Schema(description = "电瓶车充电时长（h）")
    private BigDecimal scooterHour;

    @ExcelProperty(value =  "电瓶车充电收益（元）", index = 10)
    @Schema(description = "电瓶车充电收益（元）")
    private BigDecimal scooterInCome;

    @ExcelProperty(value =  "电瓶车收益占比（%）", index = 11)
    @Schema(description = "电瓶车收益占比（%）")
    private BigDecimal scooterRate;


}
