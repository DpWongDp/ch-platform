package com.sn.platform.module.risk.controller.admin.report.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险评估报告 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ReportExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("评估报告名称")
    private String name;

    @ExcelProperty("应用年度")
    private LocalDateTime year;

    @ExcelProperty("发布状态，0 未发布 1 已发布")
    private Integer pushState;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("流程id")
    private String instanceId;

    @ExcelProperty("流程状态")
    private Integer state;
}
