package com.sn.platform.module.energy.controller.admin.divisionconfig.vo;

import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 产值录入管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DivisionConfigRespVO extends DivisionConfigBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20612")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "区域信息")
    private SpaceRespDTO spaceInfo;
}
