package com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和-充电/光伏 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_neutralize_electricity")
@KeySequence("energy_carbon_neutralize_electricity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonNeutralizeElectricityDO extends BaseNotDeletedDO {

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
     * 统计时间
     */
    private LocalDateTime countTime;
    /**
     * 发/充电量
     */
    private BigDecimal electricityNum;
    /**
     * 等效发电时长
     */
    private BigDecimal electricityTime;
    /**
     * 碳减排量
     */
    private BigDecimal carbonNum;

}
