package com.sn.platform.module.risk.controller.admin.inspectplantask.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 检查计划任务 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectPlanTaskExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("计划编号")
    private Long planId;

    @ExcelProperty("年")
    private Integer yearNum;

    @ExcelProperty("月")
    private Integer monthNum;

    @ExcelProperty("日")
    private Integer dayNum;

    @ExcelProperty("时")
    private Integer hourNum;

    @ExcelProperty("分")
    private Integer minuteNum;

    @ExcelProperty("秒")
    private Integer secondNum;

    @ExcelProperty("时间格式化(yyyyMMddHHmmss)")
    private Long timeNum;

    @ExcelProperty("定时任务ID")
    private Long jobId;

    @ExcelProperty("生成记录ID列表")
    private String recordId;

    @ExcelProperty("状态(0未操作，1已经生成记录)")
    private Integer state;

}
