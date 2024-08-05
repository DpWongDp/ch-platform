package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2024/3/22
 */
@Schema(description = "管理后台 - 设备运行概览VO")
@Data
public class DeviceRunOverviewVO {

    @Schema(description = "空间Id")
    private String spaceId;

    @Schema(description = "产品类型Code")
    private String categoryCode;

    @Schema(description = "产品Id")
    private Long productId;
}
