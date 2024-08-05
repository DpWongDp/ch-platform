package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "安全管理 - 安全管理告警更新 Request VO")
@Data
@ToString(callSuper = true)
public class AlarmEventWebUpdateDataReqVO {

    @Schema(description = "ids逗号分隔", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714,21321")
    @NotNull(message = "ids不能为空")
    private String ids;

    @Schema(description = "低碳平台确认")
    private Boolean dtConfirm;

    @Schema(description = "是否误报 1正常 2误报")
    private Integer isFalse;

}
