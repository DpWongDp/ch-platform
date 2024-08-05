package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 重点设备房运行概览管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmPointRunCountRespVO {

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "在线")
    private Integer online;

    @Schema(description = "离线")
    private Integer offline;

    @Schema(description = "故障")
    private Integer fault;
}
