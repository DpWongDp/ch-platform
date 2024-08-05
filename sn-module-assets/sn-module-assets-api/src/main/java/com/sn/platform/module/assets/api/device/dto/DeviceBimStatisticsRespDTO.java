package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 重点设备作业 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceBimStatisticsRespDTO {

    @Schema(description = "名字")
    private String name;
    @Schema(description = "单位")
    private String unit;
    @Schema(description = "值")
    private String value;
}
