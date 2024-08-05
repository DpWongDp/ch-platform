package com.sn.platform.module.knowl.controller.admin.risk.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全知识行业风险库 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RiskExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("风险编号")
    private String riskCode;

    @ExcelProperty("风险名称")
    private String riskName;

    @ExcelProperty("风险类型")
    private String riskType;

    @ExcelProperty("附件Url")
    private String fileUrl;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;



}
