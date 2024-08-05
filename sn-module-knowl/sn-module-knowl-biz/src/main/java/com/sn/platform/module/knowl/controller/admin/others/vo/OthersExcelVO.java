package com.sn.platform.module.knowl.controller.admin.others.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全知识其他库 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class OthersExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("附件编号")
    private String attachCode;

    @ExcelProperty("附件名称")
    private String attachName;

    @ExcelProperty(value = "状态,0 失效 1生效")
    private Integer state;

    @ExcelProperty("附件Url")
    private String fileUrl;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
