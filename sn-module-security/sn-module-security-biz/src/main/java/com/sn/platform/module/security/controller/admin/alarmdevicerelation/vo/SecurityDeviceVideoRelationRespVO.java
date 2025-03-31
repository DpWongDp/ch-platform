package com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.Date;

/**
 * 管理后台 - 设备与摄像头绑定响应 VO
 */
@Schema(description = "管理后台 - 设备与摄像头绑定响应 VO")
@Data
public class SecurityDeviceVideoRelationRespVO {

    @Schema(description = "主键ID", example = "15024")
    private Long id;

    @Schema(description = "设备编号", example = "2108")
    private String deviceCode;

    @Schema(description = "摄像头第三方标识", example = "abc123")
    private String cameraId;

    @Schema(description = "创建时间", example = "2022-01-01T00:00:00")
    private Date createTime;

    @Schema(description = "修改时间", example = "2022-01-02T00:00:00")
    private Date updateTime;
}

