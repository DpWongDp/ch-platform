package com.sn.platform.module.risk.dal.dataobject.inspectplanjob;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 检查计划定时任务 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_plan_job")
@KeySequence("risk_inspect_plan_job_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectPlanJobDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 计划ID
     */
    private Long planId;
    /**
     * 计划对象(json)
     */
    @Deprecated
    private String conf;
    /**
     * 是否已经生成计划
     */
    private Integer state;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
