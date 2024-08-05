package com.sn.platform.module.maintenance.controller.admin.patrolorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 巡检工单记录管理分页 Request VO")
@Data
@ToString(callSuper = true)
public class PatrolMaintenanceReqVO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32512")
    @NotNull(message = "主键不能为空")
    private Long id;
    @Schema(description = "bpm任务编号", example = "16995")
    private String procTaskId;
    @Schema(description = "原因", example = "16995")
    private String reason;
}
