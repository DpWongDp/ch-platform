package com.sn.platform.module.assets.api.device;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceProductQualityRespDTO {

    @Schema(description = "物量名称")
    private String quantityName;

    @Schema(description = "完成率")
    private String finishRate;
}
