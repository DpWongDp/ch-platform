package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmMapByStatusRespVO {
    @Schema(description = "告警类型")
    private Integer status;
    @Schema(description = "告警数量")
    private Long value;
}
