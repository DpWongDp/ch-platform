package com.sn.platform.module.building.dal.dataobject.depreciationscheme;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;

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
     * 使用品率(使用逗号分割)
     */
    private String category;
    /**
     * 是否启用
     */
    private Integer enabled;

}