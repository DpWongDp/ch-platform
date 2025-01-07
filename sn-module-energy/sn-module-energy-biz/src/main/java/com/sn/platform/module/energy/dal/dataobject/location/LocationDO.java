package com.sn.platform.module.energy.dal.dataobject.location;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import com.sn.platform.module.energy.enums.location.LocationIdEnum;
import lombok.*;

/**
 * 能源区域维度 DO
 *
 * @author laona
 */
@TableName("energy_location")
@KeySequence("energy_location_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationDO extends TenantBaseDO {

    public static final String PARENT_ID_ROOT = LocationIdEnum.ROOT.getId();

    /**
     * 主键
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 区域名称
     */
    private String name;
    /**
     * 区域编码
     */
    private String code;
    /**
     * 排序号
     */
    private Long sort;
    /**
     * 父id
     */
    private String parentId;

}