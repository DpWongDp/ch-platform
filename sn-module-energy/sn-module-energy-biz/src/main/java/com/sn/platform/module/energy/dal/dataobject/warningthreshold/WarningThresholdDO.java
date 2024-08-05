package com.sn.platform.module.energy.dal.dataobject.warningthreshold;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * 预警阈值 DO
 *
 * @author 广西文船
 */
@TableName("energy_warning_threshold")
@KeySequence("energy_warning_threshold_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarningThresholdDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 预警配置id
     */
    private Long warningConfigId;
    /**
     * 阈值key
     */
    private String thresholdKey;
    /**
     * 阈值key对应的值
     */
    private BigDecimal thresholdValue;

}
