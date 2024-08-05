package com.sn.platform.module.security.controller.admin.alarmrules.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 告警规则 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class AlarmRulesDOExcelVO {

    @ExcelProperty("事件编码id")
    private String id;

    @ExcelProperty("规则编码")
    private String ruleCode;

    @ExcelProperty("规则名称")
    private String ruleName;

    @ExcelProperty("产品id")
    private Long productId;

    @ExcelProperty("产品名称")
    private String productName;

    @ExcelProperty("细化告警类别")
    private Integer alarmType;

    @ExcelProperty("宏观告警类型")
    private Integer orderType;

    @ExcelProperty("处理状态 0停用 1启用")
    private Integer status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("告警参数id")
    private Long paramId;

}
