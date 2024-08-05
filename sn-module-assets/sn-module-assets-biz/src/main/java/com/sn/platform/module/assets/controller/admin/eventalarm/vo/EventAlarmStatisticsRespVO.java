package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmStatisticsRespVO {
    @Schema(description = "告警类型")
    private String type;
    @Schema(description = "告警总数")
    private Long total;
    @Schema(description = "昨天告警数量")
    private Long yesterTotal;
}
