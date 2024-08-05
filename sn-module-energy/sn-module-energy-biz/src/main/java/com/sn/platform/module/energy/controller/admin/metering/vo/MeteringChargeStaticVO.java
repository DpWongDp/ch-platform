package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-充电量统计VO
 */
@Data
public class MeteringChargeStaticVO {

    @ExcelProperty(value =  "充电桩名称", index = 0)
    @Schema(description = "充电桩名称")
    private String deviceName;

    @ExcelProperty(value =  "充电桩类型", index = 1)
    @Schema(description = "充电桩类型")
    private String chargeType;

    @ExcelProperty(value =  "统计时间", index = 2)
    @Schema(description = "统计时间")
    private String time;

    @ExcelProperty(value =  "充电量（kW.h）", index = 3)
    @Schema(description = "充电量（kW.h）")
    private BigDecimal chargeCapacity;

    @ExcelProperty(value =  "充电收益（元）", index = 4)
    @Schema(description = "充电收益（元）")
    private BigDecimal chargeIncome;

    @ExcelProperty(value =  "充电时长（h）", index = 5)
    @Schema(description = "充电时长（h）")
    private BigDecimal chargeHour;

    @ExcelProperty(value =  "空闲时长（h）", index = 6)
    @Schema(description = "空闲时长（h）")
    private BigDecimal idleTime;

}
