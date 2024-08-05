package com.sn.platform.module.risk.dal.dataobject.report;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 风险评估报告 DO
 *
 * @author 广西文船
 */
@TableName("risk_report")
@KeySequence("risk_report_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 评估报告名称
     */
    private String name;
    /**
     * 应用年度
     */
    private LocalDateTime year;
    /**
     * 发布状态，0 未发布 1 已发布
     */
    private Integer pushState;

    /**
     * 流程id
     */
    private String instanceId;
    /**
     * 流程状态
     */
    private Integer state;

}
