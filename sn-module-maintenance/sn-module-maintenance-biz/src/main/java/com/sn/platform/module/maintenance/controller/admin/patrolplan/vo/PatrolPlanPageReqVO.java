package com.sn.platform.module.maintenance.controller.admin.patrolplan.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 巡检计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolPlanPageReqVO extends PageParam {

    @Schema(description = "巡检计划名称", example = "赵六")
    private String patrolName;

    @Schema(description = "Cron表达式")
    private String cronString;

    @Schema(description = "提前提醒时间")
    private Integer remindTime;

    @Schema(description = "有效期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] periodStartTime;

    @Schema(description = "有限期结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] periodEndTime;

    @Schema(description = "巡检开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] startTime;

    @Schema(description = "巡检结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] endTime;

    @Schema(description = "检查周期(maintenance_cycle_type)")
    private String maintenanceCycle;

    @Schema(description = "工单有效时长")
    private Integer periodOrderTime;

    @Schema(description = "计划是否启动", example = "2")
    private Integer status;

    @Schema(description = "工单执行人", example = "21746")
    private Long patrolUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "工单执行人名字", example = "赵六")
    private String patrolUserName;
    @Schema(description = "xxl_job对应的任务id", example = "25661")
    private Integer xxlJobId;
    @Schema(description = "工单是否自动派单状态(0为不自动派单,1为自动派单)", example = "2")
    private Integer dispatchStatus;
}
