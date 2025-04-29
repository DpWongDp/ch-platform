package com.sn.platform.module.building.controller.admin.rcategoryconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 资产品类管理新增/修改 Request VO")
@Data
public class RcategoryConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8082")
    private Long id;

    @Schema(description = "品类编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "品类编号不能为空")
    private String rcategoryCode;

    @Schema(description = "品类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "品类名称不能为空")
    private String rcategoryName;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "资产名称不能为空")
    private String propertyName;

    @Schema(description = "资产类型id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9686")
    @NotNull(message = "资产类型id不能为空")
    private Long typeId;

    @Schema(description = "资产类型名字", example = "赵六")
    private String typeName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格型号")
    private String specificationModel;

    @Schema(description = "安全库存上限")
    private Integer inventoryUpLimit;

    @Schema(description = "安全库存下限")
    private Integer inventoryLowerLimit;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    private String unit;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    private Integer status;

    @Schema(description = "是否有折旧方案(0:否;1:是)")
    private Integer hasDepreciationScheme;

}