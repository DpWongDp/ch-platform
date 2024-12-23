package com.sn.platform.module.assets.api.product.dto;

import lombok.Data;

import java.util.List;

/**
 * 分类 Response DTO
 *
 * @author ""
 */
@Data
public class ProductCategoryRespDTO {

    /**
     * id
     */
    private String id;
    /**
     * 编码
     */
    private String categoryCode;
    /**
     * 名称
     */
    private String categoryName;
    /**
     * 父id
     */
    private String parentId;

    private List<ProductCategoryRespDTO> children;
}
