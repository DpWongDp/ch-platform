package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response DTO")
@Data
@ToString(callSuper = true)
public class MeteringStatisticsRespDTO {
    private String type;
    private Long total;
    private Long yesterTotal;
}
