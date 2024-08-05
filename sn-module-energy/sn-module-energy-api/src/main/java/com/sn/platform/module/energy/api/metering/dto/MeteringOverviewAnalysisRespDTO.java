package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class MeteringOverviewAnalysisRespDTO {

    @Schema(description = "列表")
    private List<MeteringDeviceRespDTO> list;

    @Schema(description = "类型")
    private String type;

}
