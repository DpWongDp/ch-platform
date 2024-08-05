package com.sn.platform.module.risk.dal.dataobject.riskinfo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * 安全风险管理-风险清单 DO
 *
 * @author 广西文船
 */
@TableName("risk_risk_info")
@KeySequence("risk_risk_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiskInfoDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 版本号
     */
    private Integer version;
    /**
     * 类型, 1 风险范围 2 风险对象 3 风险清单
     */
    private Integer type;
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
     * 风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)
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
     * 安全风险因素
     */
    private String factorType;
    /**
     * 事故导致危害
     */
    private String detailHarm;
    /**
     * 事故导致原因
     */
    private String detailCause;
    /**
     * 依据文件条款
     */
    private String detailClause;
    /**
     * 相关图片
     */
    private String fileUrl;
    /**
     * 风险等级，1 一级 2 二级 3 三级 4 四级 5 五级
     */
    private Integer riskLevel;
    /**
     * 可能性(L)分值
     */
    private BigDecimal detailMay;
    /**
     * 可能性(L)描述
     */
    private String detailMayRemark;
    /**
     * 人员暴露时间(E)分值
     */
    private BigDecimal detailExpose;
    /**
     * 人员暴露时间(E)描述
     */
    private String detailExposeRemark;
    /**
     * 事故可能损失后果(C)分值
     */
    private BigDecimal detailLoss;
    /**
     * 事故可能损失后果(C)描述
     */
    private String detailLossRemark;
    /**
     * 风险系数D=L*E*C(人身伤害事故)
     */
    private BigDecimal detailFactor;
    /**
     * 风险系数D描述
     */
    private String detailFactorRemark;
    /**
     * 是否不可承受风险，0 否 1是
     */
    private Integer noRisk;
    /**
     * 管控措施
     */
    private String detailMeasure;
    /**
     * 部门ID 
     */
    private String deptId;
    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 部门负责人ID
     */
    private Long deptMasterId;
    /**
     * 部门负责人名称
     */
    private String deptMasterName;
    /**
     * 描述(200字)
     */
    private String description;
    /**
     * 排序字段
     */
    private Integer indexSort;

}
