package com.sn.platform.module.energy.dal.dataobject.devicelevel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 仪表层级配置管理 DO
 *
 * @author 广西文船
 */
@TableName("energy_device_level")
@KeySequence("energy_device_level_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceLevelDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    private Long id;
    /**
     * 设备ID
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 父节点ID
     */
    private Long parentId;
    /**
     * 父节点名称
     */
    private String parentName;
    /**
     * 设备类型(1电表，2水表,3气表)
     */
    private int type;
    /**
     * 设备用途
     */
    private String remarks;
    /**
     * 设备code
     */
    private String deviceCode;

}
