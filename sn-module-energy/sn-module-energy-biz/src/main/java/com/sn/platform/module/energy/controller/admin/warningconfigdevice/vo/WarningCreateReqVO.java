package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
@Data
public class WarningCreateReqVO {
    @Schema(description = "预警配置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27772")
    @NotNull(message = "预警配置id不能为空")
    private String warningConfigId;
    @Schema(description = "设备列表")
    private List<WarningConfigDeviceCreateReqVO> list;
}
