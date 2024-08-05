package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceProductCountRespVO {

    @Schema(description = "设备分类名称")
    private String categoryName;

    @Schema(description = "设备分类code")
    private String name;

    @Schema(description = "具体设备总数")
    private Integer value;

    @Schema(description = "在线设备总数")
    private Integer online;
}
