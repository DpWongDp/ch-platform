package com.sn.platform.module.building.controller.admin.checkorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产盘点工单新增/修改 Request VO")
@Data
public class CheckOrderSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20138")
    private Long id;

    @Schema(description = "巡更编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "巡更编号不能为空")
    private String orderNumber;

    @Schema(description = "计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20138")
    private Long planId;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "计划名称不能为空")
    private String planName;

    @Schema(description = "任务开始时间")
    private LocalDateTime completeStartTime;

    @Schema(description = "任务结束时间")
    private LocalDateTime completeEndTime;

    @Schema(description = "处理人", example = "32175")
    private Long userId;

    @Schema(description = "处理人名字", example = "张三")
    private String userName;

    @Schema(description = "状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "bpm编号", example = "27002")
    private String instanceId;

}