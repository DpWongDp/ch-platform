package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 用能预警配置设备关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningConfigDeviceRespVO extends WarningConfigDeviceBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19832")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
