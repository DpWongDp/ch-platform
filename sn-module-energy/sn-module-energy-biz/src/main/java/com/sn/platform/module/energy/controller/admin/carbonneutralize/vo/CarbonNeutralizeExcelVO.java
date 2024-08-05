package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonNeutralizeExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("中和交易类型")
    private Integer neutralizeTradingType;

    @ExcelProperty("交易时间")
    private LocalDateTime tradingTime;

    @ExcelProperty("生效时间")
    private LocalDateTime effectiveTime;

    @ExcelProperty("交易平台Id")
    private Long tradingPlatformId;

    @ExcelProperty("交易平台名称")
    private String tradingPlatformName;

    @ExcelProperty("交易编号")
    private String tradingCode;

    @ExcelProperty("交易类型")
    private Integer tradingType;

    @ExcelProperty("交易方式,关联交易类型")
    private Integer tradingWay;

    @ExcelProperty("交易凭证")
    private String tradingProof;

    @ExcelProperty("证书编号")
    private String certificateCode;

    @ExcelProperty("买家类型")
    private Integer buyerType;

    @ExcelProperty("交易碳量")
    private BigDecimal carbon;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
