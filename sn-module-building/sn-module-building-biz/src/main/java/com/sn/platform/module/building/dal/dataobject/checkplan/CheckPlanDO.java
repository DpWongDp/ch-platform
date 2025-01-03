package com.sn.platform.module.building.dal.dataobject.checkplan;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 盘点计划 DO
 *
 * @author 顺德农商行
 */
@TableName("building_check_plan")
@KeySequence("building_check_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckPlanDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * cron表达式
     */
    private String cronString;
    /**
     * 有效开始时间
     */
    private LocalDateTime periodStartTime;
    /**
     * 有效结束时间
     */
    private LocalDateTime periodEndTime;
    /**
     * 检查周期(property_cycle_type)
     */
    private Long patrolCycle;
    /**
     * 有限时长
     */
    private Integer periodOrderTime;
    /**
     * 生成时长
     */
    private Integer produceOrderTime;
    /**
     * 状态
     */
    private Long status;
    /**
     * 是否自动派单(0:未选执行人。1:已选执行人)
     */
    private Long patrolStatus;
    /**
     * 执行人
     */
    private Long planUserId;
    /**
     * 周期值
     */
    private Integer cycleValue;
    /**
     * 备注
     */
    private String remarks;
    @Schema(description = "有效开始时间(字符串)")
    @TableField(exist = false)
    private String periodStringStartTime;

    @Schema(description = "有效结束时间(字符串)")
    @TableField(exist = false)
    private String periodStringEndTime;
    @Schema(description = "资产列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @TableField(exist = false)
    private List<AccountDO> accountDOList;
}