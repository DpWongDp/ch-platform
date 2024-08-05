package com.sn.platform.module.energy.controller.admin.subitemlevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 分项层级配置 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class SubitemLevelExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("分项名称")
    private String name;

    @ExcelProperty("分项编号")
    private String code;

    @ExcelProperty("父级ID")
    private Long parentId;

    @ExcelProperty("父级名称")
    private String parentName;

    @ExcelProperty("父级编号")
    private String parentCode;

    @ExcelProperty("描述(200字)")
    private String remarks;

}
