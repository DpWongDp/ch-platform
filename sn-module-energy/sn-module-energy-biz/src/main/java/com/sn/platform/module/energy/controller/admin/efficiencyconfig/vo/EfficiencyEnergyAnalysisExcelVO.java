package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 -  万元产值能效导出 Response VO")
@Data
@ToString(callSuper = true)
public class EfficiencyEnergyAnalysisExcelVO {

    @Schema(description = "统计时间")
    @ExcelProperty("统计时间")
    private String convertTime;
    @Schema(description = "计划产值（万元）")
    @ExcelProperty("计划产值（万元）")
    private BigDecimal planValue;
    @Schema(description = "实际产值（万元）")
    @ExcelProperty("实际产值（万元）")
    private BigDecimal actualValue;
    @Schema(description = "统计能源类型对象(energy_type)", example = "1")
    @ExcelProperty("能源类型")
    private String typeName;
    @Schema(description = "计划折标能耗")
    @ExcelProperty("计划折标能耗")
    private BigDecimal planTotal;
    @Schema(description = "实际折标能耗")
    @ExcelProperty("实际折标能耗")
    private BigDecimal actualPlanTotal;
    @Schema(description = "计划折标单耗")
    @ExcelProperty("计划折标单耗")
    private BigDecimal planUnitValue;
    @Schema(description = "实际折标单耗")
    @ExcelProperty("实际折标单耗")
    private BigDecimal actualplanUnitValue;
    @Schema(description = "实际折标单耗环比上月")
    @ExcelProperty("实际折标单耗环比上月(%)")
    private BigDecimal actualChainValue;
    @Schema(description = "实际折标单耗同比去年")
    @ExcelProperty("实际折标单耗同比去年(%)")
    private BigDecimal actualComparedValue;






}
