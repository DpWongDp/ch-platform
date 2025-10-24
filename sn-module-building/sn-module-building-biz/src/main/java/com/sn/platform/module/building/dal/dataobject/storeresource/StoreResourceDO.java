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

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "编号")
    private String useNumber;

    private Long propertyId;

    @Schema(description = "类型")
    private String type;

    @Schema(description = "空间名字(复用仓库和位置信息，根据需要设置)")
    private String spaceName;

    @Schema(description = "位置id(复用仓库和位置信息，根据需要设置)")
    private Long spaceId;

    @Schema(description = "地址名字(复用仓库和位置信息，根据需要设置)")
    private String locationName;

    @Schema(description = "地址位置id(复用仓库和位置信息，根据需要设置)")
    private Long locationId;

    @Schema(description = "rfidCode")
    private String rfidCode;

    @Schema(description = "是否展示(0:否,1:是)")
    private Integer isDisplay;

    @Schema(description = "是否退库(领用工单绑定的资产是否已退库 0:否;1:是)")
    private Integer returnType;

    @Schema(description = "情况说明")
    private String remarks;

    /**
     * rfidId
     */
    @TableField(exist = false)
    private Long rfidId;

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