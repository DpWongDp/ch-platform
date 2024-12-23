package com.sn.platform.module.assets.dal.dataobject.product;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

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
public class ProductDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 产品编码
     */
    private String productCode;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * 物模型
     */
    private String metadata;
    /**
     * 所属品类ID
     */
    private String classifiedId;
    /**
     * 所属品类名称
     */
    private String classifiedName;
    /**
     * 图片地址
     */
    private String photoUrl;
    /**
     * 状态(0:禁用,1:启用)
     */
    private Boolean state;
    /**
     * 网关子设备父产品id
     */
    private Long parentId;
}
