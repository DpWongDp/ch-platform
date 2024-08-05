package com.sn.platform.module.rules.controller.admin.ruleexecute.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 规则配置执行记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RuleExecuteBaseVO {

    @Schema(description = "规则配置ID(rules_rule_config.id)", example = "28697")
    private String configId;

    @Schema(description = "规则配置名称(rules_rule_config.name)", example = "王五")
    private String configName;

    @Schema(description = "工艺参数(rules_rule_config.project_technology)")
    private String projectTechnology;

    @Schema(description = "计划编号(rules_rule_config.plan_detail_name)")
    private String planDetailCode;

    @Schema(description = "规则参数ID(rules_rule.id)", example = "18419")
    private String ruleId;

    @Schema(description = "规则参数名称(rules_rule.name)", example = "李四")
    private String ruleName;
    
    @Schema(description = "设备code")
    private String deviceCode;
    
    @Schema(description = "物模型code")
    private String modelCode;
    
    @Schema(description = "设备名称", example = "李四")
    private String deviceName;
    
    @Schema(description = "物模型名称", example = "芋艿")
    private String modelName;
    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
