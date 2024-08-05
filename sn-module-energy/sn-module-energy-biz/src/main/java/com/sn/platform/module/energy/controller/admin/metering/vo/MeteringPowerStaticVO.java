package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-发电量统计VO
 */
@Data
public class MeteringPowerStaticVO {


    @ExcelProperty(value =  "逆变器名称", index = 0)
    @Schema(description = "逆变器名称")
    private String deviceName;

    @ExcelProperty(value =  "统计时间", index = 1)
    @Schema(description = "统计时间")
    private String time;

    @ExcelProperty(value =  "发电量（kWh）", index = 2)
    @Schema(description = "发电量（kWh）")
    private BigDecimal powerGeneration;

    @ExcelProperty(value =  "等效发电时长（h）", index = 3)
    @Schema(description = "等效发电时长（h）")
    private BigDecimal duration;

    @ExcelProperty(value =  "平均功率（kW）", index = 4)
    @Schema(description = "平均功率（kW）")
    private BigDecimal averagePower;

}
