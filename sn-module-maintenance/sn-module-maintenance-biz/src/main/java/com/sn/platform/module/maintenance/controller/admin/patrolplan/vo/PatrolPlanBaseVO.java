package com.sn.platform.module.maintenance.controller.admin.patrolplan.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 巡检计划 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PatrolPlanBaseVO {

    @Schema(description = "巡检计划名称", example = "赵六")
    private String patrolName;

    @Schema(description = "Cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Cron表达式不能为空")
    private String cronString;

    @Schema(description = "提前提醒时间")
    private Integer remindTime;

    @Schema(description = "有效期开始时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date periodStartTime;

    @Schema(description = "有限期结束时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date periodEndTime;

    @Schema(description = "巡检开始时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "巡检结束时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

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

    @Schema(description = "工单执行人名字", example = "赵六")
    private String patrolUserName;
    @Schema(description = "xxl_job对应的任务id", example = "25661")
    private Integer xxlJobId;
    @Schema(description = "工单是否自动派单状态(0为不自动派单,1为自动派单)", example = "2")
    private Integer dispatchStatus;
}
