package com.sn.platform.module.energy.controller.admin.location.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 能源区域维度新增/修改 Request VO")
@Data
public class LocationSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id;

    @Schema(description = "区域名称")
    private String name;

    @Schema(description = "排序号")
    private Long sort;

    @Schema(description = "父id")
    private String parentId;

}