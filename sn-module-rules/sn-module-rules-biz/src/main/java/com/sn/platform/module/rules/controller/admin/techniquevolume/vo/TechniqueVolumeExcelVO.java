package com.sn.platform.module.rules.controller.admin.techniquevolume.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 生产工艺物量 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class TechniqueVolumeExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("计划编号")
    private String planDetailCode;

    @ExcelProperty("计划名称")
    private String planDetailName;

    @ExcelProperty("物量名称")
    private String volume;

    @ExcelProperty("物量单位")
    private String volumeUnit;

    @ExcelProperty("物量类型")
    private String volumeType;

    @ExcelProperty("完成量/反馈量")
    private String feedbackVolumeTypeValue;

    @ExcelProperty("剩余量")
    private String leftVolumeTypeValue;

    @ExcelProperty("计划量")
    private String planVolumeTypeValue;

}
