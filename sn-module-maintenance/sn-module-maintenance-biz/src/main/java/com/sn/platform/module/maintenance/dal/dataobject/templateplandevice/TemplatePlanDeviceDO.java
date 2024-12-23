package com.sn.platform.module.maintenance.dal.dataobject.templateplandevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import lombok.*;

/**
 * 保养计划关联设备 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template_plan_device")
@KeySequence("maintenance_template_plan_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplatePlanDeviceDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 保养计划id
     */
    private Long maintenancePlanId;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备信息
     */
    @TableField(exist = false)
    private DeviceRespDTO deviceRespDTO;
}
