package com.sn.platform.module.energy.dal.dataobject.carbonpricedata;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳定价数据 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_price_data")
@KeySequence("energy_carbon_price_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonPriceDataDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 交易平台Id
     */
    private Long tradingPlatformId;
    /**
     * 交易平台名称
     */
    private String tradingPlatformName;
    /**
     * 碳定价
     */
    private BigDecimal price;
    /**
     * 定价时间
     */
    private LocalDateTime fixPriceTime;
    /**
     * 启用状态,0禁用 1 启用
     */
    private Byte useState;

}
