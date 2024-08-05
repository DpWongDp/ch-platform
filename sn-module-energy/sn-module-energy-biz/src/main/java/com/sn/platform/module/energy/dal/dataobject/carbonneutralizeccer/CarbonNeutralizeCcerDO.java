package com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和CCER DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_neutralize_ccer")
@KeySequence("energy_carbon_neutralize_ccer_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonNeutralizeCcerDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 证书编号
     */
    private String certificateCode;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目年限
     */
    private BigDecimal projectYears;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
    /**
     * 证书图片
     */
    private String certificateImg;
    /**
     * 累计碳量总数
     */
    private BigDecimal carbonTotal;

}
