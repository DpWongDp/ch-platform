package com.sn.platform.module.risk.dal.dataobject.inspectplan;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

/**
 * 安全检查计划 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_plan")
@KeySequence("risk_inspect_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectPlanDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查计划名称
     */
    private String name;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 检查类型ID(risk_check_type.id)
     */
    private Long checkTypeId;
    /**
     * 检查类型名称(risk_check_type.name)
     */
    private String checkTypeName;
    /**
     * 发起人ID
     */
    private Long initiatorId;
    /**
     * 发起人姓名
     */
    private String initiatorName;
    /**
     * 发起人部门ID
     */
    private Long initiatorDeptId;
    /**
     * 发起人部门名称
     */
    private String initiatorDeptName;
    /**
     * 组长ID
     */
    private Long leaderId;
    /**
     * 组长姓名
     */
    private String leaderName;
    /**
     * 检察人员ID
     */
    private String inspectorId;
    /**
     * 检察人员姓名
     */
    private String inspectorName;
    /**
     * 循环周期(1按周循环,2按月循环,3立即执行)
     */
    private Integer periodType;
    /**
     * 循环日期
     */
    private Integer periodDate;
    /**
     * corn表达式
     */
    private String corn;
    /**
     * 检查频率
     */
    private String inspectRate;
    /**
     * 被检部门ID
     */
    private Long inspectDeptId;
    /**
     * 被检部门名称
     */
    private String inspectDeptName;
    /**
     * 集合地点
     */
    private String assemblingPlace;
    /**
     * 计划状态
     */
    private Byte enabled;
    /**
     * 描述(200字)
     */
    private String description;

}
