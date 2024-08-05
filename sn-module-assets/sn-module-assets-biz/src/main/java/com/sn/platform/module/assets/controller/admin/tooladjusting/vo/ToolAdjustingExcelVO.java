package com.sn.platform.module.assets.controller.admin.tooladjusting.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 计量工具校准 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ToolAdjustingExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("计量工具id")
    private Long meteringToolId;

    @ExcelProperty("工单编号")
    private String workCode;

    @ExcelProperty("证书编号")
    private String certificateCode;

    @ExcelProperty("有效日期")
    private LocalDateTime vaildTime;

    @ExcelProperty("校准时间")
    private LocalDateTime adjustingTime;

    @ExcelProperty("接收时间")
    private LocalDateTime receiptTime;

    @ExcelProperty("签发时间")
    private LocalDateTime signTime;

    @ExcelProperty("签发人id")
    private Long signerId;

    @ExcelProperty("签发人名称")
    private String signerName;

    @ExcelProperty("校验人id")
    private Long verifierId;

    @ExcelProperty("校验人名称")
    private String verifierName;

    @ExcelProperty("校准人id")
    private Long authorizerId;

    @ExcelProperty("校准人名称")
    private String authorizerName;

    @ExcelProperty("校验报告附件url")
    private String reportUrl;

    @ExcelProperty("处理状态，0 待处理 1 处理中 2 已处理")
    private Integer state;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
