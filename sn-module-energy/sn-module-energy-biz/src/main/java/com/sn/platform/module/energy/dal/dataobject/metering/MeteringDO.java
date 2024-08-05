package com.sn.platform.module.energy.dal.dataobject.metering;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电表,水表,气表用能 DO
 *
 * @author tester11
 */
@TableName("energy_metering")
@KeySequence("energy_metering_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeteringDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 采集电表(水表,气表)读数
     */
    private BigDecimal total;
    /**
     * 上一次采集读数
     */
    private BigDecimal lastTotal;
    /**
     * 能源类型(1.电，2.水，3.气)
     */
    private Integer type;
    /**
     * 采集时间
     */
    private LocalDateTime collectionTime;
    /**
     * 上一次采集时间
     */
    private LocalDateTime lastCollectionTime;
    /**
     * 单价
     */
    private BigDecimal unitPrice;
    /**
     * 用量
     */
    private BigDecimal value;
    /**
     * 年
     */
    private Integer year;
    /**
     * 月
     */
    private Integer month;
    /**
     * 日
     */
    private Integer day;
    /**
     * 小时
     */
    private Integer hour;
    /**
     * 分
     */
    private Integer minute;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 层级关联的id
     */
    @TableField(exist = false)
    private Long levelId;

    /**
     * 设备Id
     */
    private Long deviceId;

}
