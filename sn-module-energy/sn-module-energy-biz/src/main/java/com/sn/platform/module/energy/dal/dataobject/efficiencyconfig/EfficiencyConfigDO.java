package com.sn.platform.module.energy.dal.dataobject.efficiencyconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 能效目标管理 DO
 *
 * @author 超级管理员
 */
@TableName("energy_efficiency_config")
@KeySequence("energy_efficiency_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EfficiencyConfigDO extends BaseNotDeletedDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 统计时间
     */
    private LocalDateTime statisticsTime;

    /**
     *  转换时间(yyyy-MM)
     */
    private String convertTime;
    /**
     * 计划产值
     */
    private BigDecimal planValue;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * 统计能源类型对象(energy_type)
     */
    private Integer type;
    /**
     * 计划总能耗
     */
    private BigDecimal planTotal;
    /**
     * 配置选项id(如区域id,设备id)
     */
    private String configId;
    /**
     * 配置选项(energy_config_type)
     */
    private Integer configTypeId;
    /**
     * 计划单位能耗
     */
    private BigDecimal planUnitValue;
    /**
     * 碳排因子
     */
    private BigDecimal carbonDioxide;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 统计能源类型对象名称
     */
    @TableField(exist = false)
    private String typeName;

}
