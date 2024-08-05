package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmCountRespVO {

    @Schema(description = "总数")
    private Long total;
    @Schema(description = "已筛选总数")
    private Long filteredTotal;
    @Schema(description = "已处理总数")
    private Long handledTotal;
    @Schema(description = "已经派单总数")
    private Long billTotal;
    @Schema(description = "待处理总数")
    private Long toHandledTotal;
}
