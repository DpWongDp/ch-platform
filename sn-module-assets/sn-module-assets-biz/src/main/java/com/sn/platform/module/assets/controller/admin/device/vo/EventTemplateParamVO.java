package com.sn.platform.module.assets.controller.admin.device.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author ZHH
 * @description 事件
 * @date 2023/11/21 20:47
 */
@Data
public class EventTemplateParamVO {

    @ExcelProperty(value = "事件标识", index = 0)
    private String eventIdentify;

    @ExcelProperty(value = "事件名称", index = 1)
    private String eventName;

    @ExcelProperty(value = "事件级别", index = 2)
    private String eventLevel;

    @ExcelProperty(value = "输出参数", index = 3)
    private String outputParam;

    @ExcelProperty(value = "配置参数", index = 4)
    private String configParam;

    @ExcelProperty(value = "备注", index = 6)
    private String remark;

    @ExcelProperty(value = "是否自有属性(默认0,1是自有可修改删除)", index = 7)
    private String itsOwn;

    @ExcelProperty(value = "输入参数", index = 8)
    private String inputParam;
    
}
