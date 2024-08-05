package com.sn.platform.module.rules.controller.admin.ruleexecute.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 规则配置执行记录 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class RuleExecuteExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("规则配置ID(rules_rule_config.id)")
    private String configId;

    @ExcelProperty("规则配置名称(rules_rule_config.name)")
    private String configName;

    @ExcelProperty("工艺参数(rules_rule_config.project_technology)")
    private String projectTechnology;

    @ExcelProperty("计划编号(rules_rule_config.plan_detail_name)")
    private String planDetailCode;

    @ExcelProperty("规则参数ID(rules_rule.id)")
    private String ruleId;

    @ExcelProperty("规则参数名称(rules_rule.name)")
    private String ruleName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ExcelProperty("设备code")
    private String deviceCode;
    
    @ExcelProperty("物模型code")
    private String modelCode;
    
    @ExcelProperty("设备名称")
    private String deviceName;
    
    @ExcelProperty("物模型名称")
    private String modelName;
}
