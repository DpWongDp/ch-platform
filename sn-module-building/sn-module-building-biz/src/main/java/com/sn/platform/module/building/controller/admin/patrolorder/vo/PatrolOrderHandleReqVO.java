package com.sn.platform.module.building.controller.admin.patrolorder.vo;

import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Resource;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产巡更工单新增/修改 Request VO")
@Data
public class PatrolOrderHandleReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27188")
    private Long id;
    @Schema(description = "任务开始时间")
    private LocalDateTime completeStartTime;

    @Schema(description = "任务结束时间")
    private LocalDateTime completeEndTime;

    @Schema(description = "bpm编号")
    private String instanceId;
    @Schema(description = "bpm任务编号")
    private String procTaskId;
    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27188")
    private Long patrolOrderDeviceId;
    @Schema(description = "巡更报告")
    private String reportInfo;
    @Resource(description = "处理的设备列表")
    private List<PatrolOrderDeviceDO> list;
}