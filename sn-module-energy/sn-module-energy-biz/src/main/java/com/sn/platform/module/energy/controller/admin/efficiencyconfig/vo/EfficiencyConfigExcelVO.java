package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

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
public class EfficiencyConfigExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("统计时间")
    private LocalDateTime statisticsTime;

    @ExcelProperty("计划产值")
    private Double planValue;

    @ExcelProperty("计划名称")
    private String planName;

    @ExcelProperty("统计能源类型对象(energy_type)")
    private Integer type;

    @ExcelProperty("计划总能耗")
    private Double planTotal;

    @ExcelProperty("配置选项id(如区域id,设备id)")
    private String configId;

    @ExcelProperty("配置选项(energy_config_type)")
    private Integer configTypeId;

    @ExcelProperty("计划单位能耗")
    private Double planUnitValue;

    @ExcelProperty("碳排因子")
    private BigDecimal carbonDioxide;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
