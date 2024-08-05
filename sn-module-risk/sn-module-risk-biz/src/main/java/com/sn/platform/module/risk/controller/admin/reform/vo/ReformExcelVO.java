package com.sn.platform.module.risk.controller.admin.reform.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.risk.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险-隐患整改 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ReformExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("部门id")
    private Long deptId;

    @ExcelProperty("部门名称")
    private String deptName;

    @ExcelProperty("整改负责人ID")
    private Long reformId;

    @ExcelProperty("整改负责人姓名")
    private String reformName;

    @ExcelProperty("验收负责人ID")
    private Long acceptanceId;

    @ExcelProperty("验收负责人姓名")
    private String acceptanceName;

    @ExcelProperty("复查负责人ID")
    private Long reviewId;

    @ExcelProperty("复查负责人姓名")
    private String reviewName;

    @ExcelProperty(value = "参数类型(单位/天)", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TIME_LIMIT_TYPE)
    private Integer timeLimit;

    @ExcelProperty("描述(200字)")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
