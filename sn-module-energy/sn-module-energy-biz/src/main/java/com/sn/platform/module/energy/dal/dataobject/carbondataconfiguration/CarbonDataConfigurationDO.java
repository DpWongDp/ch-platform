package com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.util.Date;

/**
 * 碳数据配置关联 DO
 *
 * @author 广西文船
 */
@TableName("energy_carbon_data_configuration")
@KeySequence("energy_carbon_data_configuration_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonDataConfigurationDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 适用时间
     */
    private Date appliyTime;
    /**
     * 能源名称
     */
    private String name;
    /**
     * 拆标准煤
     */
    private String standardCoal;
    /**
     * 碳排因子（二氧化碳）
     */
    private String carbonDioxide;
    /**
     * 碳排系数
     */
    private String carbonCoefficient;
    /**
     * 启停状态(0关闭,1启动)
     */
    private Integer status;
    /**
     * 能源类型(1水表,2电表)
     */
    private Integer type;

}
