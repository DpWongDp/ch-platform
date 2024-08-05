package com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 保养计划关联设备更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanDeviceUpdateReqVO extends TemplatePlanDeviceBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19868")
    @NotNull(message = "id不能为空")
    private Long id;

}
