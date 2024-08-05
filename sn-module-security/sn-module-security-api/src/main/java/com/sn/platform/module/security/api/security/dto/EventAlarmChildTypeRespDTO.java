package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmChildTypeRespDTO {
    @Schema(description = "总数")
    private Long value;
    @Schema(description = "类型")
    private String name;
}
