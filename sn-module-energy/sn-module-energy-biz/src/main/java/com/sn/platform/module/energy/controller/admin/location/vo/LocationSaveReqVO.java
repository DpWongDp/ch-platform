package com.sn.platform.module.energy.controller.admin.location.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 能源区域维度新增/修改 Request VO")
@Data
public class LocationSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4662")
    private String id;

    @Schema(description = "区域名称", example = "张三")
    private String name;

    @Schema(description = "排序号")
    private Long sort;

    @Schema(description = "父id", example = "31429")
    private String parentId;

}