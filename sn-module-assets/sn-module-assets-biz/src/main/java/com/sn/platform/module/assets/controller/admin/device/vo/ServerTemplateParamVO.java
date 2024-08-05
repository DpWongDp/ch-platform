package com.sn.platform.module.assets.controller.admin.device.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author ZHH
 * @description 服务
 * @date 2023/11/21 20:47
 */
@Data
public class ServerTemplateParamVO {

    @ExcelProperty(value = "服务名称", index = 0)
    private String serviceName;

    @ExcelProperty(value = "服务编码", index = 1)
    private String serviceCode;

    @ExcelProperty(value = "是否异步", index = 2)
    private String isAsync;

    @ExcelProperty(value = "输入参数", index = 3)
    private String inputParam;

    @ExcelProperty(value = "输出参数", index = 4)
    private String outputParam;

    @ExcelProperty(value = "备注", index = 6)
    private String remark;

    @ExcelProperty(value = "数据描述", index = 7)
    private String dataDescribe;

    @ExcelProperty(value = "是否自有属性(默认0,1是自有可修改删除)", index = 9)
    private String itsOwn;
}
