package com.sn.platform.module.assets.api.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>产品分类和设备响应 DTO</h1>
 * @author laona
 * @since 2024-05-24
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ProductCategoryAndDeviceRespDTO implements Serializable {
    /**
     * 主键 ID
     */
    private Long id;
    /**
     * 编码
     */
    private String code;
    /**
     * 名称
     */
    private String name;
    /**
     * 类型(1产品，2设备)
     */
    private Integer type;
    
    /**
     * 父级 ID
     */
    private Long parentId;
    /**
     * 父级名称
     */
    private String parentCode;
    /**
     * 父级名称
     */
    private String parentName;
    /**
     * 父级类型(1产品，2设备)
     */
    private Integer parentType;
    
    /**
     * 子集
     */
    private List<ProductCategoryAndDeviceRespDTO> children;
    
    public static ProductCategoryAndDeviceRespDTO of(Long id, String code, String name, Integer type) {
        ProductCategoryAndDeviceRespDTO result = new ProductCategoryAndDeviceRespDTO();
        result.setId(id);
        result.setCode(code);
        result.setName(name);
        result.setType(type);
        return result;
    }
}
