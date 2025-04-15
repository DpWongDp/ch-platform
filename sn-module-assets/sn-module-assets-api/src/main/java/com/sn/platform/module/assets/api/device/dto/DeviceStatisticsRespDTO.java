package com.sn.platform.module.assets.api.device.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Schema(description = "管理后台 - 设备状态统计 DTO")
@Data
@Builder
public class DeviceStatisticsRespDTO {

    @Schema(description = "总数")
    private Long total;

    @Schema(description = "在线数")
    private Long online;

    @Schema(description = "离线数")
    private Long offline;

    @Schema(description = "告警数")
    private Long alarm;

    public static DeviceStatisticsRespDTO of(){
        return DeviceStatisticsRespDTO.builder()
                .total(0L)
                .online(0L)
                .offline(0L)
                .alarm(0L).build();
    }
}
