package com.sn.platform.module.energy.controller.admin.divisionconfig.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 产值录入管理 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class DivisionConfigExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("产值")
    private Double divisionValue;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("统计时间")
    private LocalDateTime statisticsTime;
    @ExcelProperty("转换时间(yyyy-MM)")
    private String convertTime;
    @ExcelProperty("区域id")
    private Long spaceId;

    @ExcelProperty("启用状态(0禁用，1启动)")
    private Integer status;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
