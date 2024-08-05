package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳排放管理 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonLetOutExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("统计时间")
    private LocalDateTime countTime;

    @ExcelProperty("设备类型")
    private Integer deviceType;

    @ExcelProperty("能源类型")
    private Integer energyType;

    @ExcelProperty("范围类型")
    private Integer radiusType;

    @ExcelProperty("排放类型")
    private Integer letOutType;

    @ExcelProperty("本年消耗量")
    private BigDecimal thisEnergyExpend;

    @ExcelProperty("碳排因子")
    private BigDecimal carbonDivisor;

    @ExcelProperty("上年碳排量")
    private BigDecimal lastCarbon;

    @ExcelProperty("本年碳排量")
    private BigDecimal thisCarbon;

    @ExcelProperty("人均碳排放")
    private BigDecimal capitaCarbon;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
