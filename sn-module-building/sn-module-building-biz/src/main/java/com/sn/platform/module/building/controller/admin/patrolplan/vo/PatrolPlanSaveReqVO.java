package com.sn.platform.module.building.controller.admin.patrolplan.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产巡更计划新增/修改 Request VO")
@Data
public class PatrolPlanSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2379")
    private Long id;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "计划名称不能为空")
    private String planName;

    @Schema(description = "cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "cron表达式不能为空")
    private String cronString;

    @Schema(description = "有效开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime periodStartTime;

    @Schema(description = "有效结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime periodEndTime;
    @Schema(description = "有效开始时间(字符串)")
    private String periodStringStartTime;

    @Schema(description = "有效结束时间(字符串)")
    private String periodStringEndTime;
    @Schema(description = "检查周期(property_patrol_cycle_type)")
    private Long patrolCycle;

    @Schema(description = "有限时长")
    private Integer periodOrderTime;
    @Schema(description = "生成时长")
    private Integer produceOrderTime;
    @Schema(description = "状态", example = "1")
    private Long status;
    /**
     * 是否自动派单(0:未选执行人。1:已选执行人)
     */
    private Long patrolStatus;
    /**
     * 执行人
     */
    private Long planUserId;
    @Schema(description = "周期值")
    private Integer cycleValue;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "备注")
    private List<PatrolPlanDeviceDO> propertyDOList;
}