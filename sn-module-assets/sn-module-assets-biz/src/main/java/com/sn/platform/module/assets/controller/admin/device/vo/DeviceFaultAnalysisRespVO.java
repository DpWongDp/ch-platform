package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备信息分页 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceFaultAnalysisRespVO {
    @Schema(description = "设备名称")
    private String deviceName;
    @Schema(description = "告警次数")
    private Long alarmTotal;
    @Schema(description = "故障次数")
    private Long faultTotal;
}
