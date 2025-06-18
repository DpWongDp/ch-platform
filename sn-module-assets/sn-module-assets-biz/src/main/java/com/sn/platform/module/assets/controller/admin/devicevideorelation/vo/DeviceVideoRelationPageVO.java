package com.sn.platform.module.assets.controller.admin.devicevideorelation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(description = "管理后台 - 设备与摄像头查询实体类 Request VO")
@AllArgsConstructor
@Data
public class DeviceVideoRelationPageVO extends PageParam {

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "产品Id")
    private String productId;

    @Schema(description = "空间位置Id")
    private String spaceId;

    @Schema(description = "监控名称")
    private String cameraName;

}
