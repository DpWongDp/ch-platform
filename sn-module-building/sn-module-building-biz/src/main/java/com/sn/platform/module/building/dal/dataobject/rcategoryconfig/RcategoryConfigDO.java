package com.sn.platform.module.building.dal.dataobject.rcategoryconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 资产品类管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_rcategory_config")
@KeySequence("building_rcategory_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RcategoryConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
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