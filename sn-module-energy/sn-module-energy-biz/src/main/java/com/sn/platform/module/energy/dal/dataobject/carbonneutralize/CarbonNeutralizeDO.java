package com.sn.platform.module.energy.dal.dataobject.carbonneutralize;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_neutralize")
@KeySequence("energy_carbon_neutralize_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonNeutralizeDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 中和交易类型
     */
    private Integer neutralizeTradingType;
    /**
     * 交易时间
     */
    private LocalDateTime tradingTime;
    /**
     * 生效时间
     */
    private LocalDateTime effectiveTime;
    /**
     * 交易平台Id
     */
    private Long tradingPlatformId;
    /**
     * 交易平台名称
     */
    private String tradingPlatformName;
    /**
     * 交易编号
     */
    private String tradingCode;
    /**
     * 交易类型
     */
    private Integer tradingType;
    /**
     * 交易方式,关联交易类型
     */
    private Integer tradingWay;
    /**
     * 交易凭证
     */
    private String tradingProof;
    /**
     * 证书编号
     */
    private String certificateCode;
    /**
     * 买卖类型
     */
    private Integer buyerType;
    /**
     * 电力类型
     */
    private Integer electricityType;
    /**
     * 碳排因子
     */
    private BigDecimal carbonDivisor;
    /**
     * 交易碳量
     */
    private BigDecimal carbon;
    /**
     * 交易金额
     */
    private BigDecimal price;
    /**
     * 交易电量
     */
    private Integer electricity;

}
