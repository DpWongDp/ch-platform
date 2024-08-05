package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 生产计划返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceProductPlanRespDTO {

    @Schema(description = "工程名称")
    private String projectName;

    @Schema(description = "计划产量")
    private String plannedOutput;

    @Schema(description = "生产进度")
    private String productProgress;

    @Schema(description = "实际开始时间")
    private LocalDateTime actualBeginTime;

}
