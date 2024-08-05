package com.sn.platform.module.risk.dal.dataobject.reportrisk;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 评估报告与清单绑定 DO
 *
 * @author 生产安全
 */
@TableName("risk_report_risk")
@KeySequence("risk_report_risk_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportRiskDO{

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 评估报告id
     */
    private Long reportId;
    /**
     * 风险清单id
     */
    private Long riskId;
    /**
     * 风险清单版本
     */
    private Integer riskVersion;
    /**
     * 清单类型, 1 风险范围 2 风险对象 3 风险清单
     */
    private Integer riskType;
    /**
     * 排序字段
     */
    private Integer indexSort;
    /**
     * 是否修改，0 未修改 1 已修改
     */
    private Integer updated;
    /**
     * 是否为基础数据，0 否 1 是
     */
    private Integer basics;
    /**
     * 描述(200个字)
     */
    private String description;

}
