package com.sn.platform.module.building.controller.admin.typeconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - 资产类型信息管理新增/修改 Request VO")
@Data
public class TypeConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24431")
    private Long id;

    @Schema(description = "类型code", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "类型code不能为空")
    private String typeCode;

    @Schema(description = "类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "类型名称不能为空")
    private String typeName;

    @Schema(description = "父id", example = "19520")
    private Long parentId;

    @Schema(description = "父名称", example = "李四")
    private String parentName;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    private Integer status;

}