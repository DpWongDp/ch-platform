package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备用能配置列表 Response VO")
@Data
@ToString(callSuper = true)
public class ProductDeviceRespVO {
    @Schema(description = "产品或者设备id")
    private String productOrDeviceId;
    @Schema(description = "产品或者设备名字")
    private String productOrDeviceName;
    @Schema(description = "上一级节点")
    private String upOneLevelName;
    @Schema(description = "关联的设备总数")
    private Long deviceNum;
    @Schema(description = "类型")
    private Integer type;
}
