package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author LLD
 */
@Schema(description = "管理后台 - 重点设备房运行概览管理 Response DTO")
@Data
@ToString(callSuper = true)
public class EventAlarmPointRunCountRespDTO {

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "在线")
    private Integer online;

    @Schema(description = "离线")
    private Integer offline;

    @Schema(description = "故障")
    private Integer fault;
}
