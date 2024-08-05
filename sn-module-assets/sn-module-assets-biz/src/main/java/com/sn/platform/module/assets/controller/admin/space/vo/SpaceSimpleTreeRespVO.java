package com.sn.platform.module.assets.controller.admin.space.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Schema(description = "空间精简信息 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpaceSimpleTreeRespVO {

    @Schema(description = "空间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "空间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋道")
    private String spaceName;

    @Schema(description = "空间编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋道")
    private String spaceCode;

    @Schema(description = "父空间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long parentId;

    @Schema(description = "空间结构树", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<SpaceSimpleTreeRespVO> children;
}
