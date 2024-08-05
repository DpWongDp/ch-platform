package com.sn.platform.module.risk.dal.dataobject.assesstaskrisk;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 风险评估任务-风险清单 DO
 *
 * @author 广西文船
 */
@TableName("risk_assess_task_risk")
@KeySequence("risk_assess_task_risk_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessTaskRiskDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 风险评估任务id
     */
    private Long assessTaskId;
    /**
     * 风险清单id
     */
    private Long riskId;
    /**
     * 风险清单版本
     */
    private Integer riskVersion;
    /**
     * 风险清单类型，1风险范围 2风险对象 3风险清单
     */
    private Integer riskType;
    /**
     * 发派人id
     */
    private Long dispatcherId;
    /**
     * 发派人名称
     */
    private String dispatcherName;
    /**
     * 流程id
     */
    private String instanceId;
    /**
     * 流程状态
     */
    private Integer state;
    /**
     * 描述(200个字)
     */
    private String description;
    /**
     * 是否修改，0 未修改 1 已修改
     */
    private Integer updated;
    /**
     * 是否为基础数据，0 否 1 是
     */
    private Integer basics;
    /**
     * 排序字段
     */
    private Integer indexSort;
}
