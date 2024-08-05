package com.sn.platform.module.assets.controller.admin.devicespacerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 设备空间关系 Excel 导出 Request VO，参数和 DeviceSpaceRelationPageReqVO 是一致的")
@Data
public class DeviceSpaceRelationExportReqVO {

    @Schema(description = "设备ID", example = "13448")
    private String deviceId;

    @Schema(description = "位置ID", example = "14620")
    private String spaceId;

}
