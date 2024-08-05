package com.sn.platform.module.energy.controller.admin.standard.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 基准值配置 Excel VO
 *
 * @author 广西文船
 */
@Data
public class StandardExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("基准名称")
    private String standardName;

    @ExcelProperty("基准值")
    private Double standardValue;

    @ExcelProperty("基准单位")
    private String unit;

    @ExcelProperty("启用状态")
    private int status;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
