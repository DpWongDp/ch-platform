package com.sn.platform.module.maintenance.controller.admin.patrolorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 巡检工单记录管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolOrderExcelVO {


    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("开始执行时间")
    private LocalDateTime completeStartTime;

    @ExcelProperty("执行结束时间")
    private LocalDateTime completeEndTime;

    @ExcelProperty("工单执行人")
    private String userName;

    @ExcelProperty("状态")
    private String statusName;

}
