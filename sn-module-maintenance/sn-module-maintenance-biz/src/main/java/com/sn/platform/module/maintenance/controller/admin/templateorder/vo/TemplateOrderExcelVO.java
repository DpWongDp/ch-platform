package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 工单记录管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplateOrderExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("计划id")
    private Long planId;

    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("保养开始时间")
    private Date completeStartTime;

    @ExcelProperty("有限时间期限")
    private Date periodEndTime;

    @ExcelProperty("巡检完整结束时间")
    private Date completeEndTime;

    @ExcelProperty("当前处理人id")
    private Long userId;

    @ExcelProperty("状态 系统参数maintenanceOrderStatus")
    private Integer status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
