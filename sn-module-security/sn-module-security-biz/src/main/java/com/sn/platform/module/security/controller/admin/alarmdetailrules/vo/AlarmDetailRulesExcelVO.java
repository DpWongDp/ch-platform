package com.sn.platform.module.security.controller.admin.alarmdetailrules.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 告警类型接收规则 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class AlarmDetailRulesExcelVO {

    @ExcelProperty("规则id")
    private Long id;

    @ExcelProperty("规则编码")
    private String ruleCode;

    @ExcelProperty("告警类型")
    private Integer alarmType;

    @ExcelProperty("处理状态 0停用 1启用")
    private Integer status;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("阈值（各种告警类型产生阈值）上限")
    private BigDecimal thresholdUp;

    @ExcelProperty("阈值（各种告警类型产生阈值）下限")
    private BigDecimal thresholdDown;

    @ExcelProperty("是否接收（0否 1是）")
    private Integer isReceive;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
