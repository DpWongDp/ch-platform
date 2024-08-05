package com.sn.platform.module.rules.dal.dataobject.ruleexecute;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 规则配置执行记录 DO
 *
 * @author 超级管理员
 */
@TableName("rules_rule_execute")
@KeySequence("rules_rule_execute_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleExecuteDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 规则配置ID(rules_rule_config.id)
     */
    private String configId;
    /**
     * 规则配置名称(rules_rule_config.name)
     */
    private String configName;
    /**
     * 工艺参数(rules_rule_config.project_technology)
     */
    private String projectTechnology;
    /**
     * 计划编号(rules_rule_config.plan_detail_name)
     */
    private String planDetailCode;
    /**
     * 规则参数ID(rules_rule.id)
     */
    private String ruleId;
    /**
     * 规则参数名称(rules_rule.name)
     */
    private String ruleName;
    /**
     * 设备code
     */
    private String deviceCode;
    /**
     * 物模型code
     */
    private String modelCode;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 物模型名称
     */
    private String modelName;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
}
