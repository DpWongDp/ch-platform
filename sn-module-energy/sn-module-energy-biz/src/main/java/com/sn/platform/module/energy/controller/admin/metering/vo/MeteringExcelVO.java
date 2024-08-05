package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电表,水表,气表用能 Excel VO
 *
 * @author tester11
 */
@Data
public class MeteringExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("采集电表(水表,气表)读数")
    private BigDecimal total;

    @ExcelProperty("上一次采集读数")
    private BigDecimal lastTotal;

    @ExcelProperty("能源类型(1.电，2.水，3.气)")
    private Integer type;

    @ExcelProperty("采集时间")
    private LocalDateTime collectionTime;

    @ExcelProperty("上一次采集时间")
    private LocalDateTime lastCollectionTime;

    @ExcelProperty("单价")
    private BigDecimal unitPrice;

    @ExcelProperty("用量")
    private BigDecimal value;

    @ExcelProperty("年")
    private Integer year;

    @ExcelProperty("月")
    private Integer month;

    @ExcelProperty("日")
    private Integer day;

    @ExcelProperty("小时")
    private Integer hour;

    @ExcelProperty("分")
    private Integer minute;

    @ExcelProperty("设备编码")
    private String deviceCode;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
