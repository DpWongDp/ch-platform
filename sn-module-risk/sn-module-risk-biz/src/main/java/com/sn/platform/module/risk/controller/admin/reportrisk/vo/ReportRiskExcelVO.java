package com.sn.platform.module.risk.controller.admin.reportrisk.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.risk.enums.DictTypeConstants;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 评估报告与清单绑定 Excel VO
 *
 * @author 生产安全
 */
@Data
public class ReportRiskExcelVO {

    @ExcelProperty(value = "风险范围类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.RISK_RANGE_TYPE)
    private String rangeType;

    @ExcelProperty("风险范围")
    private String rangeName;

    @ExcelProperty("风险对象")
    private String objectName;

    @ExcelProperty("安全风险因素")
    private String factorType;

    @ExcelProperty("事故导致危害")
    private String detailHarm;

    @ExcelProperty("事故导致原因")
    private String detailCause;

    @ExcelProperty("可能性(L)")
    private BigDecimal detailMay;

    @ExcelProperty("人员暴露时间(E)")
    private BigDecimal detailExpose;

    @ExcelProperty("损失后果(C)")
    private BigDecimal detailLoss;

    @ExcelProperty("风险值(D)")
    private BigDecimal detailFactor;

    @ExcelProperty(value = "风险等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.RISK_LEVEL)
    private Integer riskLevel;

    @ExcelProperty("是否不可承受风险，0否 1是")
    private Integer noRisk;

    @ExcelProperty("管控措施")
    private String detailMeasure;

    @ExcelProperty("依据文件条款")
    private String detailClause;

    @ExcelProperty("部门名称")
    private String deptName;
}
