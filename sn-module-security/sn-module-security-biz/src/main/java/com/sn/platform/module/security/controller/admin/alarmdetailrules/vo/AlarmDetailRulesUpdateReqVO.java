package com.sn.platform.module.security.controller.admin.alarmdetailrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 告警类型接收规则更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmDetailRulesUpdateReqVO extends AlarmDetailRulesBaseVO {

    @Schema(description = "规则id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8268")
    @NotNull(message = "规则id不能为空")
    private Long id;

}
