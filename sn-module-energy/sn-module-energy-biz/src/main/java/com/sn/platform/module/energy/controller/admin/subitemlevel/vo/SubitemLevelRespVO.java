package com.sn.platform.module.energy.controller.admin.subitemlevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 分项层级配置 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SubitemLevelRespVO extends SubitemLevelBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8289")
    private Long id;

    @Schema(description = "父级ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2540")
    private Long parentId;
    
    @Schema(description = "子集分项层级")
    private List<SubitemLevelRespVO> children;
}
