package com.sn.platform.module.risk.controller.admin.form.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 风险-检查 Excel VO
 *
 * @author 广西文船
 */
@Data
public class FormInfoExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("编号")
    private String code;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("类型(1作业/岗位隐患排查, 2设备隐患排查)")
    private Integer type;

    @ExcelProperty("适用设备类型")
    private String deviceType;

    @ExcelProperty("状态(1启用, 0禁用)")
    private Integer enabled;

    @ExcelProperty("描述(200字)")
    private String description;

}
