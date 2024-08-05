package com.sn.platform.module.risk.dal.dataobject.assesstask;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 风险评估任务 DO
 *
 * @author 广西文船
 */
@TableName("risk_assess_task")
@KeySequence("risk_assess_task_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessTaskDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 风险清单名称
     */
    private String name;
    /**
     * 应用年度
     */
    private LocalDateTime year;
    /**
     * 截至提交时间
     */
    private LocalDateTime commitTime;
    /**
     * 实际提交时间
     */
    private LocalDateTime actualCommitTime;
    /**
     * 排序字段
     */
    private Integer indexSort;
    /**
     * 流程Id
     */
    private String instanceId;
    /**
     * 流程状态
     */
    private Integer state;

}
