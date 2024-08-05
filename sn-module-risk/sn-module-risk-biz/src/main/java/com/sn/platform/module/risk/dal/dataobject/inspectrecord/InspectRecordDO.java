package com.sn.platform.module.risk.dal.dataobject.inspectrecord;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseWithoutLogicDelDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 安全检查记录 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_record")
@KeySequence("risk_inspect_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectRecordDO extends BaseWithoutLogicDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查计划ID(risk_inspect_plan.id)
     */
    private Long planId;
    /**
     * 检查计划名称
     */
    private String inspectName;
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
     * 检查人员ID
     */
    private String inspectorId;
    /**
     * 检查人员姓名
     */
    private String inspectorName;
    /**
     * 集合地点
     */
    private String assemblingPlace;
    /**
     * 检查状态(0未检查,1已检查)
     */
    private Byte inspectState;
    /**
     * 检查结果
     */
    private String result;
    /**
     * 责任整改期限
     */
    private Date reformDate;
    /**
     * 验收负责人ID
     */
    private Long acceptorId;
    /**
     * 验收负责人姓名
     */
    private String acceptorName;
    /**
     * 签发负责人ID
     */
    private Long assessmentId;
    /**
     * 签发负责人姓名
     */
    private String assessmentName;
    /**
     * 签发人签名图片
     */
    private String assessmentPic;
    /**
     * 签发时间
     */
    private LocalDateTime assessmentTime;
    /**
     * 整改结果
     */
    private String reformResult;
    /**
     * 验收结果
     */
    private String acceptorResult;
    /**
     * 复查整改结果
     */
    private String reviewReformResult;
    /**
     * 复查验收负责人ID
     */
    private Long reviewAcceptorId;
    /**
     * 复查验收负责人姓名
     */
    private String reviewAcceptorName;
    /**
     * 复查验收结果
     */
    private String reviewAcceptorResult;
    /**
     * 检查日期
     */
    private Date inspectDate;
    /**
     * 工作流程状态
     * 0:审核中;1:无隐患;2:待整改;3:待验收;4:已整改;5:再次待整改;6:复查后待验收;
     */
    private Integer state;
    /**
     * 备注描述
     */
    private String description;
    /**
     * 被检部门ID
     */
    private Long inspectDeptId;
    /**
     * 被检部门名称
     */
    private String inspectDeptName;
}
