package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Schema(description = "管理后台 - 设备层级(树结构) Response VO")
@Data
public class DeviceLevelTreeRepVO implements Serializable {
    private static final long serialVersionUID = 3958130172218868809L;

    @Schema(description = "数据ID")
    private Long id;

    @Schema(description = "父节点ID", example = "8858")
    private Long parentId;

    @Schema(description = "设备ID")
    private String deviceId;

    @Schema(description = "设备名称")
    private String name;

    @Schema(description = "设备详细信息")
    private DeviceRespDTO deviceRespDTO;

    @Schema(description = "子设备列表")
    List<DeviceLevelTreeRepVO> subList;

    @Schema(description = "下一级节点总数")
    private Integer treeCount;
}
