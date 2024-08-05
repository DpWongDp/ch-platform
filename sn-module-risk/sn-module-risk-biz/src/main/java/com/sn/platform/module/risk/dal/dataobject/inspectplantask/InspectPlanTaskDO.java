package com.sn.platform.module.risk.dal.dataobject.inspectplantask;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 检查计划任务 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_plan_task")
@KeySequence("risk_inspect_plan_task_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectPlanTaskDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 计划编号
     */
    private Long planId;
    /**
     * 年
     */
    private Integer yearNum;
    /**
     * 月
     */
    private Integer monthNum;
    /**
     * 日
     */
    private Integer dayNum;
    /**
     * 时
     */
    private Integer hourNum;
    /**
     * 分
     */
    private Integer minuteNum;
    /**
     * 秒
     */
    private Integer secondNum;
    /**
     * 时间格式化(yyyyMMddHHmmss)
     */
    private Long timeNum;
    /**
     * 定时任务ID
     */
    private Long jobId;
    /**
     * 生成记录ID列表
     */
    private String recordId;
    /**
     * 状态(0未操作，1已经生成记录)
     */
    private Integer state;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
