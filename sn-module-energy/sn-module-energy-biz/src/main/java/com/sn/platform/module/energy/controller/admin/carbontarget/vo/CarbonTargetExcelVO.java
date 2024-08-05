package com.sn.platform.module.energy.controller.admin.carbontarget.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳目标管理 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonTargetExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("目标年份")
    private LocalDateTime targetYears;

    @ExcelProperty("上年碳目标")
    private BigDecimal lastTargetCarbon;

    @ExcelProperty("本年碳目标")
    private BigDecimal thisTargetCarbon;

    @ExcelProperty("本年实际碳排量")
    private BigDecimal thisActualCarbon;

    @ExcelProperty("单位面积碳排放")
    private BigDecimal areaCarbon;

    @ExcelProperty("人均碳排放")
    private BigDecimal capitaCarbon;

    @ExcelProperty("本年减排量")
    private BigDecimal thisReduceCarbon;

    @ExcelProperty("本年碳交易")
    private BigDecimal thisTradingCarbon;

    @ExcelProperty("本年盈缺")
    private BigDecimal thisProfitCarbon;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
