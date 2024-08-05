package com.sn.platform.module.rules.dal.dataobject.ruleconfig;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 告警规则配置 DO
 *
 * @author 超级管理员
 */
@TableName("rules_rule_config")
@KeySequence("rules_rule_config_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleConfigDO {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警规则编号
     */
    private String configCode;
    /**
     * 工程编号
     */
    private String code;
    /**
     * 工程名称
     */
    private String name;
    /**
     * 工程种类
     */
    private String projectCategoryCode;
    /**
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 计划名称
     */
    private String planDetailName;
    /**
     * 关联工序
     */
    private String projectTechnology;
    /**
     * 关联设备id（单个）
     */
    private String correlationDeviceId;
    /**
     * 关联设备名称
     */
    private String correlationDeviceName;
    /**
     * 计划开始日期
     */
    private LocalDateTime startTime;
    /**
     * 计划完成日期
     */
    private LocalDateTime endTime;
    /**
     * 实际开始日期
     */
    private LocalDateTime respStartTime;
    /**
     * 实际完成日期
     */
    private LocalDateTime respEndTime;
    /**
     * 启用状态(0禁用,1启用,默认0)
     */
    private Integer enabled;
    
}
