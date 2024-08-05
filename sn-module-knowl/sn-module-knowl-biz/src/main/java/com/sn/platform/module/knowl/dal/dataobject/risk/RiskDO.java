package com.sn.platform.module.knowl.dal.dataobject.risk;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 安全知识行业风险库 DO
 *
 * @author 广西文船
 */
@TableName("knowl_risk")
@KeySequence("knowl_risk_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiskDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 风险编号
     */
    private String riskCode;
    /**
     * 风险名称
     */
    private String riskName;
    /**
     * 风险类型(knowl_risk_type)
     */
    private Integer riskType;
    /**
     * 附件Url
     */
    private String fileUrl;

}
