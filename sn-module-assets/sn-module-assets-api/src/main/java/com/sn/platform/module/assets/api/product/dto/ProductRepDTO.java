package com.sn.platform.module.assets.api.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 产品信息 DTO
 * @author LLD
 * @date 2024/5/24
 */
@Data
public class ProductRepDTO {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称")
    private String productName;
}
