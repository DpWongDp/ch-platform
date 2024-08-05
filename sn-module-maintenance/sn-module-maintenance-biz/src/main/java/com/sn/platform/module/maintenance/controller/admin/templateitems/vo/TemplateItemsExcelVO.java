package com.sn.platform.module.maintenance.controller.admin.templateitems.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 保养标准关联工具 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplateItemsExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("标准id")
    private Long templateId;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("工具数量")
    private Integer toolNum;

    @ExcelProperty("资料图纸编号")
    private Long drawId;

    @ExcelProperty("(tool_type)0,资料图纸,1,工具,2,耗材,3,项目")
    private String toolType;

    @ExcelProperty("答案A")
    private String column1;

    @ExcelProperty("答案C")
    private String column2;

    @ExcelProperty("答案B")
    private String column3;

    @ExcelProperty("答案D")
    private String column4;

    @ExcelProperty("答案E")
    private String column5;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
