package com.sn.platform.module.energy.dal.dataobject.targetmanage;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 能效目标管理 DO
 *
 * @author 超级管理员
 */
@TableName("energy_target_manage")
@KeySequence("energy_target_manage_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TargetManageDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 统计日期
     */
    private LocalDateTime statisticDate;
    /**
     * 统计类型
     */
    private String statisticType;
    /**
     * 能源类型
     */
    private String energyType;
    /**
     * 所属区域ID
     */
    private Long locationId;
    /**
     * 所属区域名称
     */
    private String locationName;
    /**
     * 设备ID列表
     */
    private String deviceIds;
    /**
     * 设备名称列表
     */
    private String deviceName;
    /**
     * 计划能耗
     */
    private BigDecimal planConsume;
    /**
     * 计划产值(万元)
     */
    private BigDecimal planValue;
    /**
     * 计划单位能耗
     */
    private BigDecimal planUnitConsume;

}
