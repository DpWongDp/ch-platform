package com.sn.platform.module.assets.controller.admin.product.vo.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author lidongming
 */
@Schema(description = "管理后台 - 产品类别 Request VO")
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class ProductCategoryReqVo {

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String deviceType;

    @Schema(description = "类别编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String productCategory;
}
