package com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import lombok.*;

import java.util.List;

/**
 * 巡检工单关联设备管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_patrol_order_device")
@KeySequence("maintenance_patrol_order_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatrolOrderDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 订单id
     */
    private Long orderId;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 系统参数CommonOrderDeviceStatus
     */
    private Integer status;
    /**
     * 设备关联题目的list
     */
    @TableField(exist = false)
    private List<PatrolOrderDeitemsDO> list;
    @TableField(exist = false)
    private DeviceRespDTO deviceRespDTO;
}
