package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备物模型数据包装VO类
 * @date 2024/9/24
 */
@Data
public class DeviceMetaRespVO {

    @Schema(description = "设备id")
    private String deviceId;

    @Schema(description = "设备物模型数据")
    private List<DeviceMetaPropertyVO> property;
}
