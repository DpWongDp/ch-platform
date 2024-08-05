package com.sn.platform.module.maintenance.controller.admin.template.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 保养标准配置 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplateExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("标准名称")
    private String templateName;

    @ExcelProperty("备注")
    private String remark;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("标准编号")
    private String templateCode;

    @ExcelProperty("适用设备类型")
    private Long deviceTypeId;

}
