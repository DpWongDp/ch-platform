package com.sn.platform.module.rules.dal.dataobject.rule;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 规则设置 DO
 *
 * @author 超级管理员
 */
@TableName("rules_rule")
@KeySequence("rules_rule_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleDO extends BaseDO {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 规则名称
     */
    private String name;
    /**
     * 规则编号
     */
    private String code;
    /**
     * 告警规则ID
     */
    private String alarmTypeId;
    /**
     * 告警规则名称
     */
    private String alarmTypeName;
    /**
     * 规则类型(property/event/service)
     */
    private String type;
    /**
     * 告警等级(notify/normal/severity/urgency)
     */
    private String level;
    /**
     * 规则描述
     */
    private String description;
    /**
     * 设备ID
     */
    private Long deviceId;
    /**
     * 设备编号
     */
    private String deviceCode;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 产品id
     */
    private String productId;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 物模型表达式(lt,le,eq,gt,ge,btw,nbtw)
     */
    private String modelExpress;
    /**
     * 物模型编码
     */
    private String modelCode;
    /**
     * 物模型名称
     */
    private String modelName;
    /**
     * 物模型类型(number,bool)
     */
    private String modelType;
    /**
     * 物模型数值(如果btw/nbtw, 数值使用,隔开)
     */
    private String modelValue;
    /**
     * 物模型单位
     */
    private String modelUnit;
    /**
     * 执行器ID
     */
    private Long executorId;
    /**
     * 执行器名称
     */
    private String executorName;
    /**
     * 执行器组件
     */
    private String executorCmp;
    /**
     * 执行器类型(device/event)
     */
    private String executorType;
    /**
     * 是否启用
     */
    private Integer enabled;
    
}
