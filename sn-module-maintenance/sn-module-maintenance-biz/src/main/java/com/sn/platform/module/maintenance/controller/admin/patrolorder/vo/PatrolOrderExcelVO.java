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

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("计划id")
    private Long planId;

    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty("名称")
    private String name;
    @ExcelProperty("bpm编号")
    private String instanceId;
    @ExcelProperty("巡检完整开始时间")
    private LocalDateTime completeStartTime;

    @ExcelProperty("巡检完整结束时间")
    private LocalDateTime completeEndTime;

    @ExcelProperty("检查周期 参见系统参数")
    private String maintenanceCycle;

    @ExcelProperty("当前处理人id")
    private Long userId;

    @ExcelProperty("状态 系统参数maintenanceOrderStatus")
    private Integer status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
