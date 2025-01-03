package com.sn.platform.module.building.dal.dataobject.checkorder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.apache.poi.ss.formula.functions.T;

import java.time.LocalDateTime;

/**
 * 资产盘点工单 DO
 *
 * @author 顺德农商行
 */
@TableName("building_check_order")
@KeySequence("building_check_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckOrderDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 巡更编号
     */
    private String orderNumber;
    /**
     * 计划id
     */
    private Long planId;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * 任务开始时间
     */
    private LocalDateTime completeStartTime;
    /**
     * 任务结束时间
     */
    private LocalDateTime completeEndTime;
    /**
     * 处理人
     */
    private Long userId;
    /**
     * 处理人名字
     */
    private String userName;
    /**
     * 状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 任务执行开始时间
     */
    private LocalDateTime taskStartTime;
    /**
     * 任务执行结束时间
     */
    private LocalDateTime taskEndTime;
    /**
     * bpm编号
     */
    private String instanceId;
    @Schema(description = "应巡更资产")
    @TableField(exist = false)
    private Integer patrolAssetsTotal;

    @Schema(description = "已巡更资产")
    @TableField(exist = false)
    private Integer patrolledAssetsTotal;

    @Schema(description = "待巡更资产")
    @TableField(exist = false)
    private Integer pendingPatrolAssetsTotal;

    @Schema(description = "完成率")
    @TableField(exist = false)
    private Integer completionRate;
}