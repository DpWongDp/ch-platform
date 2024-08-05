package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 设备统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceProductProcessCountRespDTO {

    @Schema(description = "工艺名称")
    private String processName;

    @Schema(description = "物量名称")
    private String quantityName;

    @Schema(description = "计划量")
    private BigDecimal plan;

    @Schema(description = "完成量")
    private BigDecimal finish;
}
