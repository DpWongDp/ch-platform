package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 用能预警配置设备关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class WarningConfigDeviceBaseVO {

    @Schema(description = "预警配置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27772")
    @NotNull(message = "预警配置id不能为空")
    private String warningConfigId;

    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31209")
    @NotNull(message = "设备id不能为空")
    private String deviceId;
}
