package com.sn.platform.module.maintenance.controller.admin.templateplan.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 保养计划 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TemplatePlanBaseVO {

    @Schema(description = "保养计划名称", example = "赵六")
    private String maintenanceName;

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

    @Schema(description = "保养开始时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "保养结束时间")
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

    @Schema(description = "工单执行人", example = "18632")
    private Long planUserId;

    @Schema(description = "备注")
    private String remarks;
    @Schema(description = "工单执行人姓名", example = "芋艿")
    private String planUserName;
    @Schema(description = "xxl_job对应的任务id", example = "23743")
    private Integer xxlJobId;
    @Schema(description = "工单是否自动派单状态", example = "1")
    private Integer dispatchStatus;
}
