package com.sn.platform.module.risk.controller.admin.bind.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 风险-项目检查表&检查项目关系 Excel VO
 *
 * @author 广西文船
 */
@Data
public class FormProjectBindExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查表ID")
    private Long infoId;

    @ExcelProperty("检查项目ID(_risk_check_project.id)")
    private Long itemId;

}
