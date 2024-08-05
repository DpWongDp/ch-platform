package com.sn.platform.module.assets.controller.admin.productplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 生产计划 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductPlanRespVO extends ProductPlanBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28995")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "物量类型名称", example = "1")
    private String quantityTypeName;

    @Schema(description = "物量类型单位", example = "1")
    private String quantityTypeUnit;

    @Schema(description = "产品类型名称", example = "1")
    private String productName;

    @Schema(description = "关联设备名称（逗号分割）", example = "你猜")
    private String deviceNames;
}
