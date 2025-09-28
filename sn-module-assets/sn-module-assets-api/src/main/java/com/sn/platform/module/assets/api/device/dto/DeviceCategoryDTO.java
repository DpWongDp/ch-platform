package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DeviceCategoryDTO {

    @Schema(description = "设备ID")
    private Long deviceId;

    @Schema(description = "产品类别名称")
    private String categoryName;
}
