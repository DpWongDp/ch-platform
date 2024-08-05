package com.sn.platform.module.risk.controller.admin.project.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 风险-检查项目 Excel VO
 *
 * @author 广西文船
 */
@Data
public class CheckProjectExcelVO {
    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查项目名称")
    private String name;

    @ExcelProperty("隐患类型ID")
    private Long vulnerabilityTypeId;

    @ExcelProperty("隐患类型名称")
    private String vulnerabilityTypeName;

    @ExcelProperty("达到标准(200字)")
    private String standard;

    @ExcelProperty("检查依据(200字)")
    private String inspectBasis;

    @ExcelProperty("隐患级别(0一般隐患 1严重隐患)")
    private Integer vulnerabilityLevel;

    @ExcelProperty("重大隐患判断依据(200字)")
    private String judgingReference;

    @ExcelProperty("检查结果选项1")
    private String checkbox1;

    @ExcelProperty("检查结果选项2")
    private String checkbox2;

    @ExcelProperty("检查结果选项3")
    private String checkbox3;

}
