package com.sn.platform.module.building.controller.admin.patrolorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产巡更工单新增/修改 Request VO")
@Data
public class PatrolOrderSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27188")
    private Long id;

    @Schema(description = "巡检编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String orderNumber;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    private String planName;
    @Schema(description = "计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    private Long planId;
    @Schema(description = "任务开始时间")
    private LocalDateTime completeStartTime;

    @Schema(description = "任务结束时间")
    private LocalDateTime completeEndTime;

    @Schema(description = "以前的处理人", example = "28575")
    private Long userNewId;
    @Schema(description = "处理人名字", example = "芋艿")
    private String userNewName;
    @Schema(description = "处理人", example = "28575")
    private Long userId;
    @Schema(description = "是否自动派单(0:未选执行人。1:已选执行人)", example = "28575")
    private Long patrolStatus;
    /**
     * 执行人
     */
    @Schema(description = "执行人", example = "28575")
    private Long planUserId;
    @Schema(description = "处理人名字", example = "芋艿")
    private String userName;

    @Schema(description = "状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;
    @Schema(description = "bpm编号")
    private String instanceId;
    @Schema(description = "bpm任务编号")
    private String procTaskId;

}