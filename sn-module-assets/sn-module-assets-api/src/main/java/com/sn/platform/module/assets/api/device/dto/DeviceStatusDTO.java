package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 设备状态统DTO
 */
@Data
public class DeviceStatusDTO {

    @Schema(description = "在线")
    private BigDecimal online;

    @Schema(description = "离线")
    private BigDecimal offline;

    @Schema(description = "故障")
    private BigDecimal fault;


}
