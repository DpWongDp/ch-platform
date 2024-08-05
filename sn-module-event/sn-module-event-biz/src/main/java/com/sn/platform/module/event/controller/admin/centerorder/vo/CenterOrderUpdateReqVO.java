package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "事件管理 - 事件中心更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CenterOrderUpdateReqVO extends CenterOrderBaseVO {

    @Schema(description = "事件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6030")
    @NotNull(message = "事件id不能为空")
    private String id;

    @Schema(description = "用户ID")
    private Long userId;

}
