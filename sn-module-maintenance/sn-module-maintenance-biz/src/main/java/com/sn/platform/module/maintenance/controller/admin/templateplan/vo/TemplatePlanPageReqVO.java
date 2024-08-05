package com.sn.platform.module.maintenance.controller.admin.templateplan.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanPageReqVO extends PageParam {

    @Schema(description = "保养计划名称", example = "赵六")
    private String maintenanceName;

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

    @Schema(description = "保养开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] startTime;

    @Schema(description = "保养结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] endTime;

    @Schema(description = "检查周期(maintenance_cycle_type)")
    private String maintenanceCycle;

    @Schema(description = "工单有效时长")
    private Integer periodOrderTime;

    @Schema(description = "计划是否启动", example = "2")
    private Integer status;

    @Schema(description = "工单执行人", example = "18632")
    private Long planUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "工单执行人姓名", example = "芋艿")
    private String planUserName;
    @Schema(description = "xxl_job对应的任务id", example = "23743")
    private Integer xxlJobId;
    @Schema(description = "工单是否自动派单状态", example = "1")
    private Integer dispatchStatus;
}
