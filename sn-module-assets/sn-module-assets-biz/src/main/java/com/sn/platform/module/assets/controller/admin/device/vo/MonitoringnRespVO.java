package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class MonitoringnRespVO {
    @Schema(description = "设备Code")
    private String deviceCode;
    @Schema(description = "设备名字")
    private String deviceName;
    @Schema(description = "今日稼动率")
    private String utilizationRateDate;
    @Schema(description = "今天故障率")
    private String failureRateDate;
    @Schema(description = "统计产品或者设备的用电量")
    private Double electricityConsumption;
}
