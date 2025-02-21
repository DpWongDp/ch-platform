package com.sn.platform.module.building.dal.dataobject.storeresource;

import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 资产仓库台账信息中间 DO
 *
 * @author 顺德农商行
 */
@TableName("building_store_resource")
@KeySequence("building_store_resource_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreResourceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 编号
     */
    @Schema(description = "编号")
    private String useNumber;
    /**
     * 资产台账id
     */
    private Long propertyId;
    /**
     * 类型
     */
    @Schema(description = "类型")
    private String type;
    /**
     * 空间名字
     */
    @Schema(description = "空间名字")
    private String spaceName;
    /**
     * 位置id
     */
    @Schema(description = "位置id")
    private Long spaceId;

    /**
     *  rfidCode
     */
    @Schema(description = "rfidCode")
    private String rfidCode;
    /**
     * 新的空间id
     */
    @TableField(exist = false)
    private Long rfidId;
    /**
     * 是否展示(0:否,1:是)
     */
    private Integer isDisplay;
    /**
     * 情况说明
     */
    @Schema(description = "情况说明")
    private String remarks;
    /**
     * 新的空间id
     */
    @TableField(exist = false)
    private Long newSpaceId;
    /**
     * 新的空间名字
     */
    @TableField(exist = false)
    private String newSpaceName;
    /**
     * 经办人
     */
    @TableField(exist = false)
    private String updaterName;

}