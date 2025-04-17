package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 设备状态数据传输对象（DTO）。
 * 用于表示设备的在线、离线以及总数等信息。
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备状态DTO类")
public class DeviceBimStatusDTO {

    /**
     * 设备类型，如 "HZ-FHM-CB"。
     */
    @Schema(description = "设备类型")
    private String deviceType;

    /**
     * 离线设备数量。
     */
    @Schema(description = "离线设备数量")
    private int offline;

    /**
     * 故障设备数量。
     */
    @Schema(description = "故障设备数量")
    private int fault;

    /**
     * 设备的总数量。
     */
    @Schema(description = "设备总数")
    private int total;

    /**
     * 在线设备数量。
     */
    @Schema(description = "在线设备数量")
    private int online;

    /**
     * 在线率，以百分比表示，如 "0.0%"。
     */
    @Schema(description = "在线率")
    private String onlineRate;

}
