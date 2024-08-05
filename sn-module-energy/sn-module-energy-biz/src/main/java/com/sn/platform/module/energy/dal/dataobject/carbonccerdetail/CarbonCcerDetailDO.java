package com.sn.platform.module.energy.dal.dataobject.carbonccerdetail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳中和CCER明细 DO
 *
 * @author 超级管理员
 */
@TableName("energy_carbon_ccer_detail")
@KeySequence("energy_carbon_ccer_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonCcerDetailDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 项目ID
     */
    private Long projectId;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 签发时间
     */
    private LocalDateTime signTime;
    /**
     * 核验单位名称
     */
    private String verifiUnit;
    /**
     * 报告文件
     */
    private String reportFile;
    /**
     * 签发碳减排量
     */
    private BigDecimal carbon;

}
