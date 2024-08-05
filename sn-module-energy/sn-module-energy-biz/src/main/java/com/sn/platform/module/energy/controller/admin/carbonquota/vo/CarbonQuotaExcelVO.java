package com.sn.platform.module.energy.controller.admin.carbonquota.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳配额 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonQuotaExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("统计年份")
    private LocalDateTime countTime;

    @ExcelProperty("碳配额")
    private BigDecimal carbon;

    @ExcelProperty("分配单位名称")
    private String unitName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
