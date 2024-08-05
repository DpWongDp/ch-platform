package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 设备告警统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceOperationMonitoringnRespVO {
    @Schema(description = "告警总数")
    private Long total;
    @Schema(description = "设备名称")
    private List<MonitoringnRespVO> list;
}
