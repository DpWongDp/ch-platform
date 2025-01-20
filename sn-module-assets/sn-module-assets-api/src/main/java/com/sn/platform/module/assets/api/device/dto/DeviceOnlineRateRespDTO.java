package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备在线率(按产品分类划分)response DTO
 * @date 2025/1/16
 */
@Data
public class DeviceOnlineRateRespDTO {

    @Schema(description = "产品分类编码")
    private String categoryCode;

    @Schema(description = "产品分类名称")
    private String categoryName;

    @Schema(description = "在线率")
    private BigDecimal onlineRate;

}
