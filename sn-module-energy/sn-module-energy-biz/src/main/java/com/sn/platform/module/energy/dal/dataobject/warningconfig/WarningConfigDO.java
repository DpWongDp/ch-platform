package com.sn.platform.module.energy.dal.dataobject.warningconfig;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import lombok.*;

import java.util.List;

/**
 * 用能预警配置 DO
 *
 * @author 广西文船
 */
@TableName("energy_warning_config")
@KeySequence("energy_warning_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarningConfigDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 策略编号
     */
    private String strategyCode;
    /**
     * 策略名称
     */
    private String strategyName;
    /**
     * 能源类型,1电 2水
     */
    private Integer energyType;
    /**
     * 是否启用,0未启用 1已启用
     */
    private Integer enable;
    /**
     * 监测类型,month:月
     */
    private String monitorType;

    @TableField(exist = false)
    private Long total;

    @TableField(exist = false)
    private List<WarningThresholdDO> warningThresholdDOList;

    private String remarks;
}
