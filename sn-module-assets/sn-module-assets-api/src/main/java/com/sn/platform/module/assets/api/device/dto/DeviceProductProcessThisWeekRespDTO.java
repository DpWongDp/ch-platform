package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceProductProcessThisWeekRespDTO {

    @Schema(description = "工程名称")
    private String column1;

    @Schema(description = "计划名称")
    private String column2;

    @Schema(description = "生产进度")
    private String column3;

    @Schema(description = "计划量")
    private String column4;

}
