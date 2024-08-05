package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 重点设备房告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmPointCountRespVO {

    @Schema(description = "近一月告警总数")
    private Integer thirtyNum;

    @Schema(description = "已处理告警总数")
    private Integer dealNum;

    @Schema(description = "未处理告警总数")
    private Integer toDealNum;
}
