package com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和CCER Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonNeutralizeCcerExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("证书编号")
    private String certificateCode;

    @ExcelProperty("项目名称")
    private String projectName;

    @ExcelProperty("项目年限")
    private Integer projectYears;

    @ExcelProperty("开始时间")
    private LocalDateTime startTime;

    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @ExcelProperty("证书图片")
    private String certificateImg;

    @ExcelProperty("累计碳量总数")
    private BigDecimal carbonTotal;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
