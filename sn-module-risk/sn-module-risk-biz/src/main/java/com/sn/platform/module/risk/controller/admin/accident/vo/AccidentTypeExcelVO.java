package com.sn.platform.module.risk.controller.admin.accident.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 安全风险管理-事故类型 Excel VO
 *
 * @author 广西文船
 */
@Data
public class AccidentTypeExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("事故类型编号")
    private String code;

    @ExcelProperty("事故类型名称")
    private String name;

    @ExcelProperty("事故发生应急处理措施(200字)")
    private String measure;

}
