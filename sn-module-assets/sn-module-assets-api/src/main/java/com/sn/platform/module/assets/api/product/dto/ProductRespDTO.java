package com.sn.platform.module.assets.api.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 产品信息 RespDTO
 * @author lg
 * @date 2024/5/25
 */
@Data
public class ProductRespDTO {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称")
    private String productName;
}
