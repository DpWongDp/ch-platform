package com.sn.platform.module.rules.controller.admin.devicerulebind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 设备规则绑定关系 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class DeviceRuleBindExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("设备规则ID")
    private Long deviceRuleId;

    @ExcelProperty("设备规则名称")
    private String deviceRuleName;

    @ExcelProperty("规则ID")
    private Long ruleId;

    @ExcelProperty("规则名称")
    private String ruleName;

}
