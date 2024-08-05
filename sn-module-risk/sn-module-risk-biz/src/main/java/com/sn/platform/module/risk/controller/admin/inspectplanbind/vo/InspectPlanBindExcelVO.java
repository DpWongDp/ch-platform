package com.sn.platform.module.risk.controller.admin.inspectplanbind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 安全检查计划&检查项目关系 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectPlanBindExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查计划ID(risk_inspect_plan.id)")
    private Long planId;

    @ExcelProperty("检查计划名称")
    private String planName;

    @ExcelProperty("检查项目ID(risk_check_project.id)")
    private Long projectId;

    @ExcelProperty("检查项目名称")
    private String projectName;
    
    // @ExcelProperty("隐患级别(0一般隐患 1严重隐患)")
    // private Integer vulnerabilityLevel;

    @ExcelProperty("隐患类型ID")
    private Long vulnerabilityTypeId;

    @ExcelProperty("隐患类型名称")
    private String vulnerabilityTypeName;

    // @ExcelProperty("达到标准(200字)")
    // private String standard;
    //
    // @ExcelProperty("检查依据(200字)")
    // private String inspectBasis;
    //
    // @ExcelProperty("检查结果(1合格, 0不合格)")
    // private Integer inspectResult;
    //
    // @ExcelProperty("隐患问题描述(200字)")
    // private String description;
    //
    // @ExcelProperty("整改前照片(url)")
    // private String beforeReform;

}
