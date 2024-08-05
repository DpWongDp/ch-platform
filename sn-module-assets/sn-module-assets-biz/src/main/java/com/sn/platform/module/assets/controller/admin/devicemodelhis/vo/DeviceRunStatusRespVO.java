package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备历史数据关联 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceRunStatusRespVO {

    @Schema(description = "时间值")
    private String time;

    @Schema(description = "在线时间")
    private Integer onlineTime;

    @Schema(description = "运行时间")
    private Integer runTime;

    @Schema(description = "待机时间")
    private Integer standbyTime;

    @Schema(description = "故障时间")
    private Integer faultTime;

    @Schema(description = "离线时间")
    private Integer offlineTime;
}
