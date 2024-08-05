package com.sn.platform.module.risk.controller.admin.inspectplanjob.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 检查计划定时任务 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectPlanJobExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("计划ID")
    private Long planId;

    @ExcelProperty("计划对象(json)")
    private String conf;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("是否已经生成计划")
    private Integer state;

}
