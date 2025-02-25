package com.sn.platform.module.energy.controller.admin.subitemlevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Schema(description = "管理后台 - 设备层级(树结构) Response VO")
@Data
public class SubitemLevelTreeRepVO implements Serializable {
    private static final long serialVersionUID = 3958130172218868809L;

    @Schema(description = "数据ID")
    private Long id;

    @Schema(description = "父节点ID", example = "8858")
    private Long parentId;

    @Schema(description = "分项名称")
    private String name;

    @Schema(description = "子分项列表")
    private List<SubitemLevelTreeRepVO> subList;

    @Schema(description = "下一级节点总数")
    private Integer treeCount;
}
