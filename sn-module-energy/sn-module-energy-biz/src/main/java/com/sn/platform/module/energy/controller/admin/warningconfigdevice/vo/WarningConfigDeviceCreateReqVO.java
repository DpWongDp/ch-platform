package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 用能预警配置设备关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningConfigDeviceCreateReqVO extends WarningConfigDeviceBaseVO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19832")
    private Long id;
}
