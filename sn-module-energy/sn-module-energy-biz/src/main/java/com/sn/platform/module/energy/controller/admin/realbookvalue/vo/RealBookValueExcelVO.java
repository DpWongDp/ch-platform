package com.sn.platform.module.energy.controller.admin.realbookvalue.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 实际产值 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class RealBookValueExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("实际产值(万元,两位小数)")
    private BigDecimal bookValue;

    @ExcelProperty("统计日期")
    private LocalDateTime statisticDate;

    @ExcelProperty("备注(200字)")
    private String remark;

    @ExcelProperty("区域ID")
    private Long locationId;

    @ExcelProperty("区域名称")
    private String locationName;

}
