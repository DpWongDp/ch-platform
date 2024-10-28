package com.sn.platform.module.maintenance.dal.dataobject.templateplan;

import com.baomidou.mybatisplus.annotation.*;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import lombok.*;

import java.util.Date;
import java.util.List;

/**
 * 保养计划 DO
 *
 * @author 广西文船
 */
@TableName("maintenance_template_plan")
@KeySequence("maintenance_template_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplatePlanDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 保养计划名称
     */
    private String maintenanceName;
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
     * 保养开始时间
     */
    private Date startTime;
    /**
     * 保养结束时间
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
    private Long planUserId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 工单执行人名字
     */
    private String planUserName;
    /**
     * 工单关联的设备名字
     */
    @TableField(exist = false)
    private List<TemplatePlanDeviceDO> list;
    /**
     * xxl_job对应的任务id
     */
    private Integer xxlJobId;
    /**
     * 工单是否自动派单状态
     */
    private Integer dispatchStatus;
    /**
     * 租户id
     */
    private Long tenantId;
}
