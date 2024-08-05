package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 安全管理告警 Response VO")
@Data
@ToString(callSuper = true)
public class AlarmEventShowVO{

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
