package com.sn.platform.module.assets.controller.admin.device.excel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/5/26
 */
@Data
public class TemplateParamImportVo {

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

    @ExcelProperty(value = "排序", index = 5)
    private String sort;

    @ExcelProperty(value = "备注", index = 6)
    private String remark;

    @ExcelProperty(value = "数据模型参数值", index = 7)
    private String moduleValue;

    @ExcelProperty(value = "数据模型参数描述", index = 8)
    private String moduleRemark;
}
