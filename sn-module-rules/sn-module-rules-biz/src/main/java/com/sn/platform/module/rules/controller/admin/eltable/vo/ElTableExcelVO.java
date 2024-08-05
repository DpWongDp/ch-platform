package com.sn.platform.module.rules.controller.admin.eltable.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 规格引擎EL表达式 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class ElTableExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("应用名称")
    private String applicationName;

    @ExcelProperty("链路名称")
    private String chainName;

    @ExcelProperty("EL表达式")
    private String elData;

}
