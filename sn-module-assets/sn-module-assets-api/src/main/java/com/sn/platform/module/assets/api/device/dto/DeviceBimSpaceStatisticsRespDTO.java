package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 设备分区统计 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceBimSpaceStatisticsRespDTO {

    @Schema(description = "地名")
    private String spaceName;

    @Schema(description = "数量")
    private Long count;
}
