package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 产品或者设备的用电量统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceOperationPastMonthRespVO {
    @Schema(description = "统计产品或者设备的用电量")
    private Double electricityConsumption;
    @Schema(description = "时间")
    private String dateTime;
}
