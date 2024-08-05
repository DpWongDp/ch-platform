package com.sn.platform.module.rules.controller.admin.scriptnodetable.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 规则引擎脚本节点 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class ScriptNodeTableExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("应用名称")
    private String applicationName;

    @ExcelProperty("脚本节点ID")
    private String scriptNodeId;

    @ExcelProperty("脚本节点名称")
    private String scriptNodeName;

    @ExcelProperty("脚本节点类型")
    private String scriptNodeType;

    @ExcelProperty("脚本节点数据")
    private String scriptNodeData;

    @ExcelProperty("脚本语言")
    private String scriptLanguage;

}
