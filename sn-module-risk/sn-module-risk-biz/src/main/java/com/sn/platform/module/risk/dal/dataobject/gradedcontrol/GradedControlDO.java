package com.sn.platform.module.risk.dal.dataobject.gradedcontrol;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.util.Map;

/**
 * 风险分级管控 DO
 *
 * @author 广西文船
 */
@TableName(value = "risk_graded_control", autoResultMap = true)
@KeySequence("risk_graded_control_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradedControlDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 风险级别,1重大风险 2较大风险 3一般风险 4低风险
     */
    private Integer riskLevel;
    /**
     * 风险范围id
     */
    private Long rangeId;
    /**
     * 风险范围版本
     */
    private Integer rangeVersion;
    /**
     * 风险范围名称
     */
    private String rangeName;
    /**
     * 风险范围类型,1工艺、作业/岗位 2设备设施 3作业活动
     */
    private Integer rangeType;
    /**
     * 风险对象id
     */
    private Long objectId;
    /**
     * 风险对象版本
     */
    private Integer objectVersion;
    /**
     * 风险对象名称
     */
    private String objectName;
    /**
     * 管控层级和管控措施,以json字符串存储
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> rawData;

}
