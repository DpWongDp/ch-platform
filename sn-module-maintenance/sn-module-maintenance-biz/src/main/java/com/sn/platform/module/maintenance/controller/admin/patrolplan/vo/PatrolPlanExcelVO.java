package com.sn.platform.module.maintenance.controller.admin.patrolplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 巡检计划 Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolPlanExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("巡检计划名称")
    private String patrolName;

    @ExcelProperty("Cron表达式")
    private String cronString;

    @ExcelProperty("提前提醒时间")
    private Integer remindTime;

    @ExcelProperty("有效期开始时间")
    private Date periodStartTime;

    @ExcelProperty("有限期结束时间")
    private Date periodEndTime;

    @ExcelProperty("巡检开始时间")
    private Date startTime;

    @ExcelProperty("巡检结束时间")
    private Date endTime;

    @ExcelProperty("检查周期(maintenance_cycle_type)")
    private String maintenanceCycle;

    @ExcelProperty("工单有效时长")
    private Integer periodOrderTime;

    @ExcelProperty("计划是否启动")
    private Integer status;

    @ExcelProperty("工单执行人")
    private Long patrolUserId;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("工单执行人名字")
    private String patrolUserName;
    @Schema(description = "xxl_job对应的任务id", example = "25661")
    private Integer xxlJobId;
    @ExcelProperty("工单是否自动派单状态(0为不自动派单,1为自动派单)")
    private Integer dispatchStatus;
}
