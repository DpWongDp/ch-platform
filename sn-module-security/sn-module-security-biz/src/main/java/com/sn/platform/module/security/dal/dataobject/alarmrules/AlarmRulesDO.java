package com.sn.platform.module.security.dal.dataobject.alarmrules;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 告警规则 DO
 *
 * @author ZhangHH
 */
@TableName("security_alarm_rules")
@KeySequence("security_alarm_rules_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmRulesDO extends BaseDO {

    /**
     * 事件编码id
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 规则编码
     */
    private String ruleCode;
    /**
     * 规则名称
     */
    private String ruleName;
    /**
     * 宏观告警类型
     */
    private Integer orderType;
    /**
     * 处理状态 0停用 1启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 告警级别
     */
    private Integer alarmLevel;
    /**
     * 处理方式（0人工处理 1仅做记录）
     */
    private Integer dealType;
    /**
     * 是否推送app（0否 1是）
     */
    private Integer isPush;

}
