package com.sn.platform.module.building.controller.admin.checkplan.vo;

import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 盘点计划新增/修改 Request VO")
@Data
public class CheckPlanSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12113")
    private Long id;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "计划名称不能为空")
    private String planName;

    @Schema(description = "cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "cron表达式不能为空")
    private String cronString;

    @Schema(description = "有效开始时间")
    private LocalDateTime periodStartTime;

    @Schema(description = "有效结束时间")
    private LocalDateTime periodEndTime;

    @Schema(description = "检查周期(property_cycle_type)")
    private Long patrolCycle;

    @Schema(description = "有限时长")
    private Integer periodOrderTime;

    @Schema(description = "生成时长")
    private Integer produceOrderTime;
    @Schema(description = "有效开始时间(字符串)")
    private String periodStringStartTime;

    @Schema(description = "有效结束时间(字符串)")
    private String periodStringEndTime;
    @Schema(description = "状态", example = "2")
    private Long status;

    @Schema(description = "是否自动派单(0:未选执行人。1:已选执行人)", example = "1")
    private Long patrolStatus;

    @Schema(description = "执行人", example = "14469")
    private Long planUserId;

    @Schema(description = "周期值")
    private Integer cycleValue;

    @Schema(description = "备注")
    private String remarks;
    @Schema(description = "备注")
    private List<CheckPlanDeviceDO> propertyDOList;
}