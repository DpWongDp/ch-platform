package com.sn.platform.module.risk.dal.dataobject.assmessments;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 风险研判库报告 DO
 *
 * @author 生产安全
 */
@TableName("risk_assessments_report")
@KeySequence("risk_assessments_report_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentsReportDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 隐患排查治理-隐患数
     */
    private String vulnerabilityCount;
    /**
     * 隐患排查治理-隐患状态统计
     */
    private String vulnerabilityState;
    /**
     * 隐患排查治理-隐患类型
     */
    private String vulnerabilityType;
    /**
     * 隐患排查治理-本月隐患趋势
     */
    private String vulnerabilityTrend;
    /**
     * 隐患排查治理-隐患发生频率
     */
    private String vulnerabilityFrequent;
    /**
     * 隐患排查治理-隐患责任部门TOP10
     */
    private String vulnerabilityTop;
    /**
     * 隐患排查治理-部门整改效率TOP10
     */
    private String vulnerabilityReformTop;
    /**
     * 风险辨识评估-本年度辨识范围及对象
     */
    private String riskInfoCount;
    /**
     * 风险辨识评估-风险等级分布
     */
    private String riskLevelCount;
    /**
     * 风险辨识评估-安全风险因素
     */
    private String riskFactorCount;
    /**
     * 风险辨识评估-可能导致事故或未改类型TOP10
     */
    private String riskAccidentTypeCount;
    /**
     * 风险辨识评估-可能导致事故或未改类型TOP10
     */
    private String riskOperationStationCount;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
