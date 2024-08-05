package com.sn.platform.module.energy.dal.dataobject.divisionconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 产值录入管理 DO
 *
 * @author 超级管理员
 */
@TableName("energy_division_config")
@KeySequence("energy_division_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DivisionConfigDO extends BaseNotDeletedDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 产值
     */
    private BigDecimal divisionValue;
    /**
     * 单位
     */
    private String unit;
    /**
     * 统计时间
     */
    private LocalDateTime statisticsTime;
    /**
     * 转换时间(yyyy-MM)
     */
    private String convertTime;
    /**
     * 区域id
     */
    private Long spaceId;
    /**
     * 启用状态(0禁用，1启动)
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;

}
