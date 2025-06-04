package com.sn.platform.module.maintenance.dal.dataobject.patrolorder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 巡检工单记录管理 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_patrol_order")
@KeySequence("maintenance_patrol_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatrolOrderDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 计划id
     */
    private Long planId;
    /**
     * 工单编号
     */
    private String orderCode;
    /**
     * 名称
     */
    private String name;
    /**
     * 巡检完整开始时间
     */
    private LocalDateTime completeStartTime;
    /**
     * 巡检完整结束时间
     */
    private LocalDateTime completeEndTime;
    /**
     * 检查周期 参见系统参数
     */
    private String maintenanceCycle;
    /**
     * 当前处理人id
     */
    private Long userId;
    /**
     * 当前处理人
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 状态 系统参数maintenanceOrderStatus
     */
    private Integer status;
    /**
     * 状态 系统参数maintenanceOrderStatus 中文名
     */
    @TableField(exist = false)
    private String statusName;
    /**
     * bpm编号
     */
    private String instanceId;

    /**
     * 租户id
     */
    private String tenantId;
}
