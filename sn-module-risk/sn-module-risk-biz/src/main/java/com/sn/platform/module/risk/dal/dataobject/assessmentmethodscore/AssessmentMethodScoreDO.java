package com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 风险评估方法分值 DO
 *
 * @author 广西文船
 */
@TableName("risk_assessment_method_score")
@KeySequence("risk_assessment_method_score_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentMethodScoreDO  {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 分值(可能性/暴露频率/严重度)
     */
    private BigDecimal score;
    /**
     * 事故发生可能性/暴露于危险环境的频繁程度/发生事故产生的后果
     */
    private String text;
    /**
     * 类型：可能性(L)/暴露频率(E)/严重度(C)
     */
    private String type;

}
