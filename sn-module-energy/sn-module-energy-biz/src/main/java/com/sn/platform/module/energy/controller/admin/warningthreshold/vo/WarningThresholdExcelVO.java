package com.sn.platform.module.energy.controller.admin.warningthreshold.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 预警阈值 Excel VO
 *
 * @author 广西文船
 */
@Data
public class WarningThresholdExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("预警配置id")
    private Long warningConfigId;

    @ExcelProperty("阈值key")
    private String thresholdKey;

    @ExcelProperty("阈值key对应的值")
    private BigDecimal thresholdValue;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
