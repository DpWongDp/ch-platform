package com.sn.platform.module.assets.controller.admin.device.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备状态统计 response VO类
 * @date 2024/9/26
 */
@Schema(description = "管理后台 - 设备状态统计 VO")
@Data
public class DeviceStatisticsRespVO {

    @Schema(description = "总数")
    private Long total;

    @Schema(description = "在线数")
    private Long online;

    @Schema(description = "离线数")
    private Long offline;

    @Schema(description = "告警数")
    private Long alarm;
}
