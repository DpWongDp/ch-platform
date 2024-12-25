package com.sn.platform.module.building.controller.admin.patrolplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - 资产计划设备新增/修改 Request VO")
@Data
public class PatrolPlanDeviceSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8567")
    private Long id;

    @Schema(description = "计划编号", example = "12564")
    private Long planId;

    @Schema(description = "巡更资产id", requiredMode = Schema.RequiredMode.REQUIRED, example = "29890")
    @NotEmpty(message = "巡更资产id不能为空")
    private String propertyId;

    @Schema(description = "备注")
    private String remarks;

}