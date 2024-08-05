package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 安全风险管理-风险清单 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RiskInfoExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("类型, 1 风险范围 2 风险对象 3 风险清单")
    private Integer type;

    @ExcelProperty("风险范围id")
    private Long rangeId;

    @ExcelProperty("风险范围版本")
    private Integer rangeVersion;

    @ExcelProperty("风险范围名称")
    private String rangeName;

    @ExcelProperty("风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)")
    private Integer rangeType;

    @ExcelProperty("风险对象id")
    private Long objectId;

    @ExcelProperty("风险对象版本")
    private Integer objectVersion;

    @ExcelProperty("风险对象名称")
    private String objectName;

    @ExcelProperty("安全风险因素")
    private String factorType;

    @ExcelProperty("事故导致危害")
    private String detailHarm;

    @ExcelProperty("事故导致原因")
    private String detailCause;

    @ExcelProperty("依据文件条款")
    private String detailClause;

    @ExcelProperty("相关图片")
    private String fileUrl;

    @ExcelProperty("风险等级，1 一级 2 二级 3 三级 4 四级 5 五级")
    private Integer riskLevel;

    @ExcelProperty("可能性(L)分值")
    private BigDecimal detailMay;

    @ExcelProperty("人员暴露时间(E)分值")
    private BigDecimal detailExpose;

    @ExcelProperty("事故可能损失后果(C)分值")
    private BigDecimal detailLoss;

    @ExcelProperty("风险系数D=L*E*C(人身伤害事故)")
    private BigDecimal detailFactor;

    @ExcelProperty("是否不可承受风险，0 否 1是")
    private Integer noRisk;

    @ExcelProperty("管控措施")
    private String detailMeasure;

    @ExcelProperty("部门ID ")
    private String deptId;

    @ExcelProperty("部门名称")
    private String deptName;

    @ExcelProperty("部门负责人ID")
    private Long deptMasterId;

    @ExcelProperty("部门负责人名称")
    private String deptMasterName;

    @ExcelProperty("描述(200字)")
    private String describe;

    @ExcelProperty("排序字段")
    private Integer indexSort;

    @ExcelProperty("版本号")
    private Integer version;

}
