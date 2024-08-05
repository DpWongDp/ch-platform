package com.sn.platform.module.energy.controller.admin.carbonpricedata.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳定价数据 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonPriceDataExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("交易平台Id")
    private Long tradingPlatformId;

    @ExcelProperty("交易平台名称")
    private String tradingPlatformName;

    @ExcelProperty("碳定价")
    private BigDecimal price;

    @ExcelProperty("定价时间")
    private LocalDateTime fixPriceTime;

    @ExcelProperty("启用状态,0禁用 1 启用")
    private Byte useState;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
