package com.sn.platform.module.assets.dal.dataobject.product;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 产品分类信息 DO
 *
 * @author lidongming
 */
@TableName("assets_product_category")
@KeySequence("assets_product_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 类别编码
     */
    private String categoryCode;
    /**
     * 类别名称
     */
    private String categoryName;
    /**
     * 父id
     */
    private String parentId;
    /**
     * 排序序号
     */
    private Long sortIndex;

    /**
     * 分类状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
}
