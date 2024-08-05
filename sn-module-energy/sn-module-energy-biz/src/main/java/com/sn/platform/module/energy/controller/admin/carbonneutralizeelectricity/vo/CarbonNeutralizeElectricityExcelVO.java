package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和-充电/光伏 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class CarbonNeutralizeElectricityExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("中和交易类型")
    private Integer neutralizeTradingType;

    @ExcelProperty("统计时间")
    private LocalDateTime countTime;

    @ExcelProperty("发/充电量")
    private BigDecimal electricityNum;

    @ExcelProperty("等效发电时长")
    private BigDecimal electricityTime;

    @ExcelProperty("碳减排量")
    private BigDecimal carbonNum;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
