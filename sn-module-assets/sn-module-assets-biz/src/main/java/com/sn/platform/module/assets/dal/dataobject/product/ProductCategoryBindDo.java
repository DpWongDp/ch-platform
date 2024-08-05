package com.sn.platform.module.assets.dal.dataobject.product;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

@TableName("assets_device_space_relation")
@KeySequence("assets_device_space_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryBindDo extends BaseDO {
    /**
     * 分类id
     */
    private Long categoryId;
    /**
     * 产品id
     */
    private Long productId;
}
