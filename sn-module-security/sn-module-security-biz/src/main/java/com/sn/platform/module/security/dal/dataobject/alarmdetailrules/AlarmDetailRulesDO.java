package com.sn.platform.module.security.dal.dataobject.alarmdetailrules;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * 告警类型接收规则 DO
 *
 * @author ZhangHH
 */
@TableName("security_alarm_detail_rules")
@KeySequence("security_alarm_detail_rules_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmDetailRulesDO extends BaseDO {

    /**
     * 规则id
     */
    @TableId
    private Long id;
    /**
     * 规则编码
     */
    private String ruleCode;
    /**
     * 告警类型
     */
    private Integer alarmType;
    /**
     * 处理状态 0停用 1启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 阈值（各种告警类型产生阈值）上限
     */
    private BigDecimal thresholdUp;
    /**
     * 阈值（各种告警类型产生阈值）下限
     */
    private BigDecimal thresholdDown;
    /**
     * 是否接收（0否 1是）
     */
    private Integer isReceive;
    /**
     * 接收频率
     */
    private Integer frequency;

}
