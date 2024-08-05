package com.sn.platform.module.rules.controller.admin.techniquedevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 生产工艺设备 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class TechniqueDeviceExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("计划编号")
    private String planDetailCode;

    @ExcelProperty("计划名称")
    private String planDetailName;

    @ExcelProperty("设备id")
    private String deviceId;

    @ExcelProperty("设备编码")
    private String deviceCode;
    
    @ExcelProperty("关联设备名称")
    private String correlationDeviceName;

    @ExcelProperty("设备属性ID")
    private String attributeId;

    @ExcelProperty("属性标识符")
    private String attributeCode;

    @ExcelProperty("属性名称")
    private String attributeName;

    @ExcelProperty("数据类型")
    private String deviceDataType;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("属性值")
    private String attribute;

}
