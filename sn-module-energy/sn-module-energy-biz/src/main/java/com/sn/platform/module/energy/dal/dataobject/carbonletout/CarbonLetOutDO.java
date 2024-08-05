package com.sn.platform.module.energy.dal.dataobject.carbonletout;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳排放管理 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_let_out")
@KeySequence("energy_carbon_let_out_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonLetOutDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 统计时间
     */
    private LocalDateTime countTime;
    /**
     * 设备类型
     */
    private Integer deviceType;
    /**
     * 能源类型
     */
    private Integer energyType;
    /**
     * 范围类型
     */
    private Integer radiusType;
    /**
     * 排放类型
     */
    private Integer letOutType;
    /**
     * 本年消耗量
     */
    private BigDecimal thisEnergyExpend;
    /**
     * 碳排因子
     */
    private BigDecimal carbonDivisor;
    /**
     * 本年碳排量
     */
    private BigDecimal thisCarbon;
    /**
     * 人均碳排放
     */
    private BigDecimal capitaCarbon;

}
