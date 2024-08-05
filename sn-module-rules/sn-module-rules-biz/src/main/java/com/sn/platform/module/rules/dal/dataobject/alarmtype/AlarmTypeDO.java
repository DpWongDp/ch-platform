package com.sn.platform.module.rules.dal.dataobject.alarmtype;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 规则告警类型 DO
 *
 * @author 超级管理员
 */
@TableName("rules_alarm_type")
@KeySequence("rules_alarm_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmTypeDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 规则告警类型
     */
    private String ruleAlarmType;
    /**
     * 规则告警父级类型
     * 详细参考字典：rules_rule_parent_type
     */
    private Integer parentType;
    /**
     * 备注描述
     */
    private String remarks;

}
