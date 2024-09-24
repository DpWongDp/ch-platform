package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 获取设备物模型的请求实体
 * @author wangyusi
 */
@Data
public class DeviceMetaReqVO {

    @Schema(description = "设备id",requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "设备id不能为空")
    private Long deviceId;

    @Schema(description = "设备物模型key")
    @NotNull(message = "设备物模型key不能为空")
    private List<String> propertyCodeList;
}
