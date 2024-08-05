package com.sn.platform.module.energy.dal.dataobject.warningconfigdevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 用能预警配置设备关联 DO
 *
 * @author 广西文船
 */
@TableName("energy_warning_config_device")
@KeySequence("energy_warning_config_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarningConfigDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 预警配置id
     */
    private String warningConfigId;
    /**
     * 设备id
     */
    private String deviceId;


}
