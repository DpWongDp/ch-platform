package com.sn.platform.module.rules.dal.dataobject.configrulebind;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 规则配置和规则参数关系 DO
 *
 * @author 超级管理员
 */
@TableName("rules_config_rule_bind")
@KeySequence("rules_config_rule_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfigRuleBindDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警规则配置 ID
     */
    private String configId;
    /**
     * 告警规则配置名称
     */
    private String configName;
    /**
     * 规则参数 ID
     */
    private String ruleId;
    /**
     * 规则参数名称
     */
    private String ruleName;

}
