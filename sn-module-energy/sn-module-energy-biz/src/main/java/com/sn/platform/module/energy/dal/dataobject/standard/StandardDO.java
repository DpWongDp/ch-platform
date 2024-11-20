package com.sn.platform.module.energy.dal.dataobject.standard;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

/**
 * 基准值配置 DO
 *
 * @author 广西文船
 */
@TableName("energy_standard")
@KeySequence("energy_standard_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandardDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 基准名称
     */
    private String standardName;
    /**
     * 基准值
     */
    private Double standardValue;
    /**
     * 基准单位
     */
    private String unit;
    /**
     * 启用状态
     */
    private int status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 时间类型
     */
    private Integer timeType;
    /**
     * 基准值统计对象
     */
    private Integer standardType;
    /**
     * 基准值类型(standard_child_type)
     */
    private Integer standardChildType;
}
