package com.sn.platform.module.linkage.dal.dataobject.rules;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Date;

/**
 * 规则 DO
 *
 * @author ZHH
 */
@TableName("el_rules")
@KeySequence("el_rules_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LinkageRulesDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 场景管理执行动作Id外键
     */
    private String sceneActionIds;
    /**
     * 定时器管理Cron表达式
     */
    private String cronTrigger;
    /**
     * 备注
     */
    private String remark;
    /**
     * 规则有效时间
     */
    private Date ruleEffectiveTime;
    /**
     * 规则失效时间
     */
    private Date ruleExpiresTime;
    /**
     * 规则名称
     */
    private String ruleName;
    /**
     * 规则状态(0:禁用;1:启用)
     */
    private int ruleStatus;
    /**
     * 规则类型(0:设备控制;1:场景联动;2:混合场景)
     */
    private int ruleType;
    /**
     * 触发器适配类型(0:任意一个符合即触发, 1:全部符合即触发, 2:全部不符合即触发)
     */
    private int triggerMatch;

    /**
     * 分类编号
     */
    private String categoryCode;

}