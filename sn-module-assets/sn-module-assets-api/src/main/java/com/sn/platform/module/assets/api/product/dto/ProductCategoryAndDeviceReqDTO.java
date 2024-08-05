package com.sn.platform.module.assets.api.product.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <h1>产品分类和设备请求 DTO</h1>
 * @author laona
 * @since 2024-05-24
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ProductCategoryAndDeviceReqDTO {
    /**
     * 编码
     */
    @NotNull(message = "编码[code]不能为空")
    private String code;
    /**
     * 类型(1产品，2设备)
     */
    @NotNull(message = "类型[type]不能为空")
    private Integer type;
}
