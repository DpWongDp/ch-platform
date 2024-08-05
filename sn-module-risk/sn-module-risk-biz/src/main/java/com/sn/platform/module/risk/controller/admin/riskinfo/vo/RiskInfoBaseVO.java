package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;

/**
 * 安全风险管理-风险清单 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RiskInfoBaseVO {

    @Schema(description = "主键id", example = "2")
    private Long id;

    @Schema(description = "类型, 1 风险范围 2 风险对象 3 风险清单", example = "2")
    private Integer type;

    @Schema(description = "风险范围id", example = "24608")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "风险范围名称", example = "芋艿")
    @Length(max = 25, message = "风险范围名称最大长度为 25 位")
    private String rangeName;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)", example = "2")
    private Integer rangeType;

    @Schema(description = "风险对象id", example = "21524")
    private Long objectId;

    @Schema(description = "风险对象版本")
    private Integer objectVersion;

    @Schema(description = "风险对象名称", example = "芋艿")
    @Length(max = 25, message = "风险对象名称最大长度为 25 位")
    private String objectName;

    @Schema(description = "安全风险因素", example = "2")
    private String factorType;

    @Schema(description = "事故导致危害")
    private String detailHarm;

    @Schema(description = "事故导致原因")
    private String detailCause;

    @Schema(description = "依据文件条款")
    private String detailClause;

    @Schema(description = "相关图片", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "风险等级，1 一级 2 二级 3 三级 4 四级 5 五级")
    private Integer riskLevel;

    @Schema(description = "可能性(L)分值")
    private BigDecimal detailMay;

    @Schema(description = "可能性(L)描述")
    private String detailMayRemark;

    @Schema(description = "人员暴露时间(E)分值")
    private BigDecimal detailExpose;

    @Schema(description = "人员暴露时间(E)描述")
    private String detailExposeRemark;

    @Schema(description = "事故可能损失后果(C)分值")
    private BigDecimal detailLoss;

    @Schema(description = "事故可能损失后果(C)描述")
    private String detailLossRemark;

    @Schema(description = "风险系数D=L*E*C(人身伤害事故)")
    private BigDecimal detailFactor;

    @Schema(description = "风险系数D描述")
    private String detailFactorRemark;

    @Schema(description = "是否不可承受风险，0 否 1是")
    private Integer noRisk;

    @Schema(description = "管控措施")
    private String detailMeasure;

    @Schema(description = "部门ID ", example = "6970")
    private String deptId;

    @Schema(description = "部门名称", example = "王五")
    private String deptName;

    @Schema(description = "部门负责人ID", example = "5044")
    private Long deptMasterId;

    @Schema(description = "部门负责人名称", example = "王五")
    private String deptMasterName;

    @Schema(description = "描述(200字)")
    private String description;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "版本号")
    private Integer version;
}
