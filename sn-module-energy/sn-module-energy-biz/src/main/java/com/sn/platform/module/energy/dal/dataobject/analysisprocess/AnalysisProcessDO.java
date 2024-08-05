package com.sn.platform.module.energy.dal.dataobject.analysisprocess;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 产品、工艺能耗统计 DO
 *
 * @author ZHH
 */
@TableName("energy_analysis_process")
@KeySequence("energy_analysis_process_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisProcessDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 计量时间
     */
    private Date measureTime;
    /**
     * 物量类型
     */
    private Integer quantityType;
    /**
     * 关联工艺
     */
    private Integer processType;
    /**
     * 实际产量
     */
    private BigDecimal actualProduct;
    /**
     * 单位碳排放（tCO2e）
     */
    private BigDecimal unitCarbon;
    /**
     * 单位用电量
     */
    private BigDecimal unitElect;
    /**
     * 单位用水量
     */
    private BigDecimal unitWater;
    /**
     * 单位用气量
     */
    private BigDecimal unitGas;
    /**
     * 累计总费用
     */
    private BigDecimal totalFee;
    /**
     * 累计电费
     */
    private BigDecimal totalElectFee;
    /**
     * 累计水费
     */
    private BigDecimal totalWaterFee;
    /**
     * 累计气费
     */
    private BigDecimal totalGasFee;
    /**
     * 单位电费
     */
    private BigDecimal unitElectFee;
    /**
     * 		单位水费
     */
    private BigDecimal unitWaterFee;
    /**
     * 单位气费
     */
    private BigDecimal unitGasFee;
    /**
     * 累计碳排放（tCO2e）
     */
    private BigDecimal totalCarbon;
    /**
     * 累计用气量(m³)
     */
    private BigDecimal totalGas;
    /**
     * 累计用水量(t)
     */
    private BigDecimal totalWater;
    /**
     * 累计用电量(kwh)
     */
    private BigDecimal totalElect;
    /**
     * 工程名称
     */
    private String projectName;

}
