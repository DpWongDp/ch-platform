package com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 风险评估方法 Excel VO
 *
 * @author 广西文船
 */
@Data
public class AssessmentMethodLevelExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("风险值(D=L*E*C)")
    private String value;

    @ExcelProperty("危险程度")
    private String degree;

    @ExcelProperty("风险程度")
    private String level;

    @ExcelProperty("风险对应颜色")
    private String color;

}
