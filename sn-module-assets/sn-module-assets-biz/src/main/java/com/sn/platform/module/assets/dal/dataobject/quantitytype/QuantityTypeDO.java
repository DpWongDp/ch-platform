package com.sn.platform.module.assets.dal.dataobject.quantitytype;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 物量类型宏观 DO
 *
 * @author ZhangHH
 */
@TableName("assets_quantity_type")
@KeySequence("assets_quantity_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuantityTypeDO extends BaseNotDeletedDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 物量编码
     */
    private String volume;
    /**
     * 物量单位
     */
    private String volumeUnit;
    /**
     * 物量类型
     */
    private String volumeType;

}
