package com.sn.platform.module.energy.dal.dataobject.carbontradingplatform;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 碳交易平台 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_trading_platform")
@KeySequence("energy_carbon_trading_platform_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonTradingPlatformDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 平台名称
     */
    private String name;
    /**
     * 运营单位名称
     */
    private String unitName;
    /**
     * 成立时间
     */
    private LocalDateTime setupTime;
    /**
     * 交易地址
     */
    private String platformUrl;

}
