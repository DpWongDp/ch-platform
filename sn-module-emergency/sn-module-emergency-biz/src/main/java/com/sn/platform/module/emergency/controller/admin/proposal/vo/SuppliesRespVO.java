package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 应急物资 Response VO")
@Data
@ToString(callSuper = true)
public class SuppliesRespVO  {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19672")
    private Long id;

    @Schema(description = "物资名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "物资名字不能为空")
    private String materialsName;

    @Schema(description = "物资类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "物资类型不能为空")
    private String materialsType;
    @Schema(description = "物资类型名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String materialsTypeName;
    @Schema(description = "规格类型", example = "2")
    private String specificationsType;

    @Schema(description = "物资数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "物资数量不能为空")
    private Long materialsNum;

    @Schema(description = "存放位置")
    private String location;
    @Schema(description = "备注", example = "你猜")
    private String remark;
}
