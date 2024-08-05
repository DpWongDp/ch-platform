package com.sn.platform.module.energy.dal.dataobject.carbonquota;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳配额 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_quota")
@KeySequence("energy_carbon_quota_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonQuotaDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 统计年份
     */
    private LocalDateTime countTime;
    /**
     * 碳配额
     */
    private BigDecimal carbon;
    /**
     * 分配单位名称
     */
    private String unitName;

}
