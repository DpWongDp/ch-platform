package com.sn.platform.module.rules.controller.admin.configrulebind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 规则配置和规则参数关系 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class ConfigRuleBindExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("告警规则配置 ID")
    private String configId;

    @ExcelProperty("告警规则配置名称")
    private String configName;

    @ExcelProperty("规则参数 ID")
    private String ruleId;

    @ExcelProperty("规则参数名称")
    private String ruleName;

}
