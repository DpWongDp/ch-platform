package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 设备管理告警 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventAlarmRespVO extends EventAlarmBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28154")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
