package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "一体化平台告警更新 Request VO")
@Data
@ToString(callSuper = true)
public class AlarmEventYthUpdateDataReqVO{

    @Schema(description = "ids多个逗号分隔", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714,1232131")
    @NotNull(message = "告警记录ids不能为空")
    private String ids;

    @Schema(description = "一体化平台确认")
    private Boolean platConfirm;

    @Schema(description = "是否误报 1正常 2误报")
    private Integer isFalse;
}
