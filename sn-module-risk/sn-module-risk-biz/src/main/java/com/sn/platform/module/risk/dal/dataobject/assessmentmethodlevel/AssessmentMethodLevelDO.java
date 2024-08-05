package com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 风险评估方法 DO
 *
 * @author 广西文船
 */
@TableName("risk_assessment_method_level")
@KeySequence("risk_assessment_method_level_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentMethodLevelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 风险值(D=L*E*C)
     */
    private String value;
    /**
     * 危险程度
     */
    private String degree;
    /**
     * 风险程度
     */
    private String level;
    /**
     * 风险对应颜色(5:红, 4:橙, 3:黄, 2:绿, 1:蓝)
     */
    private String color;

}
