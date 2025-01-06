package com.sn.platform.module.assets.controller.admin.space.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 空间信息 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SpaceTreeRespVO extends SpaceBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24767")
    private String id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String deviceName;

    @Schema(description = "设备code", requiredMode = Schema.RequiredMode.REQUIRED)
    private String deviceCode;

    @Schema(description = "第三方ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String thirdId;

    @Schema(description = "设备状态", requiredMode = Schema.RequiredMode.REQUIRED)
    private String state;

    @Schema(description = "空间结构树", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<SpaceTreeRespVO> children;

    @Schema(description = "设备列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<SpaceDeviceRespVO> devices;
}
