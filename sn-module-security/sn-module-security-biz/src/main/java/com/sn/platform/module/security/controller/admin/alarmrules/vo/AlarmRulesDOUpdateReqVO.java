package com.sn.platform.module.security.controller.admin.alarmrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 告警规则更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmRulesDOUpdateReqVO extends AlarmRulesDOBaseVO {

    @Schema(description = "事件编码id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8750")
    @NotNull(message = "事件编码id不能为空")
    private String id;

}
