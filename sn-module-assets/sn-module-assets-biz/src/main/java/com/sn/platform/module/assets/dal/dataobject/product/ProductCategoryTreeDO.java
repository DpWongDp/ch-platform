package com.sn.platform.module.assets.dal.dataobject.product;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import lombok.*;

import java.util.List;

/**
 * 产品信息 DO
 *
 * @author lidongming
 */
@TableName("assets_product")
@KeySequence("assets_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryTreeDO extends BaseDO {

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
    private Long parentId;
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
    /**
     * 产品列表
     */
    private List<ProductDO> productDOList;
    /**
     * 设备列表
     */
    private List<DeviceDO> deviceDOList;
}
