package com.sn.platform.module.maintenance.dal.dataobject.patrolplan;

import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import lombok.*;

import java.util.Date;
import java.util.List;

/**
 * 巡检计划 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_patrol_plan")
@KeySequence("maintenance_patrol_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatrolPlanDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 巡检计划名称
     */
    private String patrolName;
    /**
     * Cron表达式
     */
    private String cronString;
    /**
     * 提前提醒时间
     */
    private Integer remindTime;
    /**
     * 有效期开始时间
     */
    private Date periodStartTime;
    /**
     * 有限期结束时间
     */
    private Date periodEndTime;
    /**
     * 巡检开始时间
     */
    private Date startTime;
    /**
     * 巡检结束时间
     */
    private Date endTime;
    /**
     * 检查周期(maintenance_cycle_type)
     */
    private String maintenanceCycle;
    /**
     * 工单有效时长
     */
    private Integer periodOrderTime;
    /**
     * 计划是否启动
     */
    private Integer status;
    /**
     * 工单执行人
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Long patrolUserId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 工单执行人名字
     */
    private String patrolUserName;
    @TableField(exist = false)
    private List<PatrolPlanDeviceDO> list;
    /**
     * 循环任务
     */
    private Integer xxlJobId;
    /**
     * 工单是否自动派单状态(0为不自动派单,1为自动派单)
     */
    private Integer dispatchStatus;

    /**
     * 租户id
     */
    private Long tenantId;
}
