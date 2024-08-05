package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 能效目标管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EfficiencyConfigRespVO extends EfficiencyConfigBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1432")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "区域信息")
    private SpaceRespDTO spaceInfo;
    @Schema(description = "设备信息")
    private DeviceRespDTO deviceInfo;
}
