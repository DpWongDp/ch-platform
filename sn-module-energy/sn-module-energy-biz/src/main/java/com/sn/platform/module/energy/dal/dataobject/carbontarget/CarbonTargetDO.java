package com.sn.platform.module.energy.dal.dataobject.carbontarget;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳目标管理 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_target")
@KeySequence("energy_carbon_target_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonTargetDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 目标年份
     */
    private LocalDateTime targetYears;
    /**
     * 上年碳目标
     */
    private BigDecimal lastTargetCarbon;
    /**
     * 本年碳目标
     */
    private BigDecimal thisTargetCarbon;
    /**
     * 本年实际碳排量
     */
    private BigDecimal thisActualCarbon;
    /**
     * 单位面积碳排放
     */
    private BigDecimal areaCarbon;
    /**
     * 人均碳排放
     */
    private BigDecimal capitaCarbon;
    /**
     * 本年减排量
     */
    private BigDecimal thisReduceCarbon;
    /**
     * 本年碳交易
     */
    private BigDecimal thisTradingCarbon;
    /**
     * 本年盈缺
     */
    private BigDecimal thisProfitCarbon;

}
