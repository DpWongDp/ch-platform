package com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和CCER明细 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonCcerDetailExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("项目ID")
    private Long projectId;

    @ExcelProperty("项目名称")
    private String projectName;

    @ExcelProperty("签发时间")
    private LocalDateTime signTime;

    @ExcelProperty("核验单位名称")
    private String verifiUnit;

    @ExcelProperty("报告文件")
    private String reportFile;

    @ExcelProperty("签发碳减排量")
    private BigDecimal carbon;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
