package com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(description = "管理后台 - 设备与摄像头查询实体类 Request VO")
@AllArgsConstructor
@Data
public class SecurityDeviceVideoRelationPageVO extends PageParam {

    private String cameraId;

    private String deviceCode;

}
