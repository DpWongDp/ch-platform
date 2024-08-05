package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Set;

@Schema(description = "安全管理 - 安全管理告警更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmEventUpdateReqVO extends AlarmEventBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    @NotNull(message = "id不能为空")
    private String id;

    @Schema(description = "指派人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    @NotNull(message = "指派人id不能为空")
    private Set<Long> assignes;

    @Schema(description = "userId", requiredMode = Schema.RequiredMode.REQUIRED, example = "26714")
    @NotNull(message = "userId不能为空")
    private Long userId;

}
