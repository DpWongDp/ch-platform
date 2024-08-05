package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 设备能效导出 Response VO")
@Data
@ToString(callSuper = true)
public class EfficiencyDeviceAnalysisExcelVO {

    @Schema(description = "统计时间")
    @ExcelProperty("统计时间")
    private String convertTime;
    /**
     * 计划名称
     */
    @Schema(description = "计划名称")
    @ExcelProperty("计划名称")
    private String planName;
    @Schema(description = "统计能源类型对象(energy_type)", example = "1")
    @ExcelProperty("能源类型")
    private String typeName;
    @Schema(description = "计划能耗")
    @ExcelProperty("计划能耗")
    private BigDecimal planTotal;
    @Schema(description = "实际能耗")
    @ExcelProperty("实际能耗")
    private BigDecimal actualPlanTotal;
    @Schema(description = "能耗盈亏")
    @ExcelProperty("能耗盈亏")
    private BigDecimal actualplanUnitValue;
    @Schema(description = "实际能耗环比上月")
    @ExcelProperty("实际能耗环比上月(%)")
    private BigDecimal actualChainValue;
    @Schema(description = "实际能耗同比去年")
    @ExcelProperty("实际能耗同比去年(%)")
    private BigDecimal actualComparedValue;
}
