package com.sn.platform.module.assets.controller.admin.devicevideorelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.Date;

/**
 * 管理后台 - 设备与摄像头绑定响应 VO
 */
@Schema(description = "管理后台 - 设备与摄像头绑定响应 VO")
@Data
public class DeviceVideoRelationRespVO {

    @Schema(description = "主键ID", example = "15024")
    private String id;

    @Schema(description = "设备Id", example = "2108")
    private String deviceId;

    @Schema(description = "设备名称", example = "2108")
    private String deviceName;

    @Schema(description = "设备编号", example = "sn-123")
    private String deviceCode;

    @Schema(description = "产品Id", example = "2108")
    private String productId;

    @Schema(description = "产品名称", example = "2108")
    private String productName;

    @Schema(description = "区域Id", example = "2108")
    private String spaceId;

    @Schema(description = "区域名称", example = "2108")
    private String spaceName;

    @Schema(description = "监控设备ID", example = "abc123")
    private String cameraId;

    @Schema(description = "监控设备名称", example = "abc123")
    private String cameraName;

    @Schema(description = "监控设备第三方标识", example = "abc123")
    private String cameraThirdId;

    @Schema(description = "创建时间", example = "2022-01-01T00:00:00")
    private Date createTime;

    @Schema(description = "修改时间", example = "2022-01-02T00:00:00")
    private Date updateTime;
}

