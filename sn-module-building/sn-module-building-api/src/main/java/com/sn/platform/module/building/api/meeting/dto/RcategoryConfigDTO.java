package com.sn.platform.module.building.api.meeting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RcategoryConfigDTO {

    /**
     * 主键
     */
    private Long id;
    /**
     * 品类编号
     */
    private String rcategoryCode;
    /**
     * 品类名称
     */
    private String rcategoryName;
    /**
     * 资产名称
     */
    private String propertyName;
    /**
     * 资产类型id
     */
    private Long typeId;
    /**
     * 资产类型名字
     */
    private String typeName;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 规格型号
     */
    private String specificationModel;
    /**
     * 安全库存上限
     */
    private Integer inventoryUpLimit;
    /**
     * 安全库存下限
     */
    private Integer inventoryLowerLimit;
    /**
     * 计量单位
     */
    private String unit;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 启用状态
     */
    private Integer status;
    /**
     * 是否有折旧方案(0:否;1:是)
     */
    private Integer hasDepreciationScheme;
}
