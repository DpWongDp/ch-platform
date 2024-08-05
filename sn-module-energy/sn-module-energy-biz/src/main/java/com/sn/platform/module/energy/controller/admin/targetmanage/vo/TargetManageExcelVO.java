package com.sn.platform.module.energy.controller.admin.targetmanage.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 能效目标管理 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class TargetManageExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("统计日期")
    private LocalDateTime statisticDate;

    @ExcelProperty("统计类型")
    private String statisticType;

    @ExcelProperty("能源类型")
    private String energyType;

    @ExcelProperty("所属区域ID")
    private Long locationId;

    @ExcelProperty("所属区域名称")
    private String locationName;

    @ExcelProperty("设备ID列表")
    private String deviceIds;

    @ExcelProperty("设备名称列表")
    private String deviceName;

    @ExcelProperty("计划能耗")
    private BigDecimal planConsume;

    @ExcelProperty("计划产值(万元)")
    private BigDecimal planValue;

    @ExcelProperty("计划单位能耗")
    private BigDecimal planUnitConsume;

}
