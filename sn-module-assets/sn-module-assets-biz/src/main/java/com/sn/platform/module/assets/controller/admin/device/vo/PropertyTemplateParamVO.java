package com.sn.platform.module.assets.controller.admin.device.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author ZHH
 * @description 属性
 * @date 2023/11/21 20:47
 */
@Data
public class PropertyTemplateParamVO {

    @ExcelProperty(value = "属性名称", index = 0)
    private String propertyName;

    @ExcelProperty(value = "属性标识符", index = 1)
    private String propertyCode;

    @ExcelProperty(value = "数据类型", index = 2)
    private String dataType;

    @ExcelProperty(value = "单位", index = 3)
    private String unit;

    @ExcelProperty(value = "默认值", index = 4)
    private String defaultValue;

    @ExcelProperty(value = "备注", index = 6)
    private String remark;

    @ExcelProperty(value = "数据模型参数描述", index = 7)
    private String moduleRemark;

    @ExcelProperty(value = "是否自有属性(默认0,1是自有可修改删除)", index = 8)
    private String itsOwn;

    @ExcelProperty(value = "枚举类参数", index = 9)
    private String specs;

    @ExcelProperty(value = "数据模型参数值", index = 10)
    private String moduleValue;
}
