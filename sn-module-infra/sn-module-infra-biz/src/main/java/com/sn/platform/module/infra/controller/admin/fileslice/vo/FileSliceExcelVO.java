package com.sn.platform.module.infra.controller.admin.fileslice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 分片文件 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class FileSliceExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("配置编号")
    private Long configId;

    @ExcelProperty("父文件key")
    private String parentKey;

    @ExcelProperty("文件路径")
    private String path;

    @ExcelProperty("文件 URL")
    private String url;

    @ExcelProperty("文件类型")
    private String type;

    @ExcelProperty("文件大小")
    private Integer size;

    @ExcelProperty("分片文件页数")
    private Integer pageNum;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
