package com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 安全检查记录关系 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class InspectRecordProjectBindExcelVO {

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

    @ExcelProperty("安全检查记录ID(risk_inspect_record.id)")
    private Long inspectRecordId;

    @ExcelProperty("安全检查记录名称")
    private String inspectRecordName;

    @ExcelProperty("隐患级别(0一般隐患 1严重隐患)")
    private Integer vulnerabilityLevel;

    @ExcelProperty("隐患类型ID")
    private Long vulnerabilityTypeId;

    @ExcelProperty("隐患类型名称")
    private String vulnerabilityTypeName;

    @ExcelProperty("达到标准(200字)")
    private String standard;

    @ExcelProperty("检查依据(200字)")
    private String inspectBasis;

    @ExcelProperty("检查结果(1合格, 0不合格)")
    private Integer inspectResult;

    @ExcelProperty("隐患问题描述(200字)")
    private String description;

    @ExcelProperty("整改前照片(url,json数组: ['url1', 'url2'], 空为:null or [])")
    private String beforeReform;
    /**
     * 整改人ID
     */
    @ExcelProperty("整改人ID")
    private Long reformId;
    /**
     * 整改人姓名
     */
    @ExcelProperty("整改人姓名")
    private String reformName;
}
