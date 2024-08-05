package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 工单关联设备填写管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplateOrderDeitemsExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工单设备列表id")
    private String deviceInfId;

    @ExcelProperty("标准项id")
    private String itemId;

    @ExcelProperty("标准项类型")
    private Integer itemsType;

    @ExcelProperty("题目")
    private String itemsName;

    @ExcelProperty("答案1")
    private String column1;

    @ExcelProperty("答案2")
    private String column2;

    @ExcelProperty("答案3")
    private String column3;

    @ExcelProperty("答案4")
    private String column4;

    @ExcelProperty("答案5")
    private String column5;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
