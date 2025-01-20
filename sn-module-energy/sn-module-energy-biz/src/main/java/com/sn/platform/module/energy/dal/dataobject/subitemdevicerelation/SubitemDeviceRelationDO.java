package com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分项用能配置 DO
 *
 * @author 超级管理员
 */
@TableName("energy_subitem_device_relation")
@KeySequence("energy_subitem_device_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class SubitemDeviceRelationDO extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 分项ID
     */
    private Long subitemId;
    /**
     * 设备Id
     */
    private String deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 类型(1电表,2水表,3气表)
     */
    private Integer type;

}
