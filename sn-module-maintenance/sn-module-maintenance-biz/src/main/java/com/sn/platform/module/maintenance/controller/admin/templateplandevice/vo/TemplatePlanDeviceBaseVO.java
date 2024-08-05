package com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 保养计划关联设备 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TemplatePlanDeviceBaseVO {

    @Schema(description = "保养计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14757")
    @NotNull(message = "保养计划id不能为空")
    private Long maintenancePlanId;

    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5876")
    @NotNull(message = "设备id不能为空")
    private Long deviceId;

}
