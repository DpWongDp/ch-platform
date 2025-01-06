package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备房信息分页 Response VO")
@Data
@ToString(callSuper = true)
public class DevicePointRoomRespVO {
    @Schema(description = "区域id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String spaceId;
    @Schema(description = "区域名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String spaceName;
    @Schema(description = "当前状态", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer status;
    @Schema(description = "告警数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer total;
    @Schema(description = "温度", requiredMode = Schema.RequiredMode.REQUIRED)
    private String temperature;
    @Schema(description = "湿度", requiredMode = Schema.RequiredMode.REQUIRED)
    private String humidity;
}
