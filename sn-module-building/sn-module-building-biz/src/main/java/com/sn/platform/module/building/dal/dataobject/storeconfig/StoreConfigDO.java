package com.sn.platform.module.building.dal.dataobject.storeconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 仓库信息管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_store_config")
@KeySequence("building_store_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 仓库名称
     */
    private String storeName;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 父名称
     */
    private String parentName;
    /**
     * 地址(详细描述)
     */
    private String spaceName;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 启用状态
     */
    private Integer status;

    /**
     * 位置id(空间数据的id)
     */
    private Long locationId;
    /**
     * 位置名称(空间数据的名称)
     */
    private String locationName;

}