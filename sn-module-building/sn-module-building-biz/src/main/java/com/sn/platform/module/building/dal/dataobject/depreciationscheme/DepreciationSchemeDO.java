package com.sn.platform.module.building.dal.dataobject.depreciationscheme;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * 资产折旧方案 DO
 *
 * @author 超级管理员
 */
@TableName("building_depreciation_scheme")
@KeySequence("building_depreciation_scheme_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepreciationSchemeDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 方案名称
     */
    private String name;
    /**
     * 首次折旧时间(0采购登记当月，1采购登记次月)
     */
    private Integer firstTimeDepreciation;
    /**
     * 折旧率(百分数值，默认0)
     */
    private BigDecimal rate;
    /**
     * 使用品类ID(使用逗号分割)
     */
    private String categoryCode;
    /**
     * 使用品类名称(使用逗号分割)
     */
    private String categoryName;
    /**
     * 是否启用
     */
    private Integer enabled;

}