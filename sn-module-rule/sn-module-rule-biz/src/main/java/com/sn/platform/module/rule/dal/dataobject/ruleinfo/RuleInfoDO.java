package com.sn.platform.module.rule.dal.dataobject.ruleinfo;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 规则 DO
 *
 * @author laona
 */
@TableName("rule_rule_info")
@KeySequence("rule_rule_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleInfoDO extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId
    private String id;
    /**
     * 规则名称
     */
    private String name;
    /**
     * 规则类型(所有设备product,节选设备device)
     */
    private String type;
    /**
     * 告警类型(1超规范报警、2故障报警)
     */
    private Integer alarmType;
    /**
     * 规则处理频率(只处理n秒内的第一次)
     */
    private Long frequency;
    /**
     * 产品ID
     */
    private String productId;
    /**
     * 设备信息(取决于rule_type)
     */
    private String devices;
    /**
     * 触发条件(同时满足matchAll, 任意任一matchAny)
     */
    private String triggerType;
    /**
     * 触发属性(json数组)
     */
    private String triggers;
    /**
     * 告警级别ID
     */
    private String levelId;
    /**
     * 是否自动消警(1是,0否)
     */
    private Boolean autoCancel;
    /**
     * 规则描述(200字内)
     */
    private String remarks;
    /**
     * 是否启用(1启动,0停用;默认0)
     */
    private Boolean enabled;

}