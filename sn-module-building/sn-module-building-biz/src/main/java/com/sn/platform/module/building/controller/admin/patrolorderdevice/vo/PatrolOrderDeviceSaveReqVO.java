package com.sn.platform.module.building.controller.admin.patrolorderdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产计划设备新增/修改 Request VO")
@Data
public class PatrolOrderDeviceSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20994")
    private Long id;

    @Schema(description = "计划编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4100")
    @NotNull(message = "计划编号不能为空")
    private Long orderId;

    @Schema(description = "巡更资产id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9034")
    @NotEmpty(message = "巡更资产id不能为空")
    private String propertyId;

    @Schema(description = "开始执行时间")
    private LocalDateTime startTime;

    @Schema(description = "结束执行时间")
    private LocalDateTime endTime;

    @Schema(description = "状态(0:未巡更,1:正常,2:异常)", example = "2")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

}