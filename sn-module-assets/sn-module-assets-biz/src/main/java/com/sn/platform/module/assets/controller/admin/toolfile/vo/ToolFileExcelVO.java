package com.sn.platform.module.assets.controller.admin.toolfile.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 计量工具设备资料 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ToolFileExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("计量工具id")
    private Long meteringToolId;

    @ExcelProperty("文件名称")
    private String fileName;

    @ExcelProperty("文件id")
    private Long fileId;

}
