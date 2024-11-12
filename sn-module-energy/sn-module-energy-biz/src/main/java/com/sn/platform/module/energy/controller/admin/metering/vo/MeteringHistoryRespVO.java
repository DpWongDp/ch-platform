package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <h1>仪表历史 VO</h1>
 *
 * @author laona
 * @since 2024-11-11
 */
@Data
public class MeteringHistoryRespVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -3986762029277557688L;
    /**
     * 主键
     */
    @Schema(description = "日志ID")
    private String logId;
    /**
     * 设备Id
     */
    @Schema(description = "设备Id")
    private String deviceId;
    /**
     * 设备编码
     */
    @Schema(description = "设备编码")
    private String deviceCode;
    /**
     * 采集电表(水表,气表)读数
     */
    @Schema(description = "采集电表(水表,气表)读数")
    private BigDecimal total;
    /**
     * 上一次采集读数
     */
    @Schema(description = "上一次采集读数")
    private BigDecimal lastTotal;
    /**
     * 能源类型(1.电，2.水，3.气)
     */
    @Schema(description = "能源类型(1.电，2.水，3.气)")
    private String type;
    /**
     * 采集时间
     */
    @Schema(description = "采集时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectionTime;
    /**
     * 上一次采集时间
     */
    @Schema(description = "上一次采集时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastCollectionTime;
    /**
     * 单价
     */
    @Schema(description = "单价")
    private BigDecimal unitPrice;
    /**
     * 用量
     */
    @Schema(description = "用量")
    private BigDecimal value;
    /**
     * 花费
     */
    @Schema(description = "花费")
    private BigDecimal cost;
    /**
     * 时间戳（为数据上报的原始时间戳，数据上报的时间）
     */
    @Schema(description = "时间戳")
    private Long timestamp;
    /**
     * 创建时间（当前数据保存的时间，业务创建时间）
     */
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /**
     * 尖电
     */
    @Schema(description = "尖电")
    private BigDecimal sharpTotal;
    /**
     * 峰电
     */
    @Schema(description = "峰电")
    private BigDecimal peakTotal;
    /**
     * 平电
     */
    @Schema(description = "平电")
    private BigDecimal flatTotal;
    /**
     * 谷电
     */
    @Schema(description = "谷电")
    private BigDecimal valleyTotal;
    /**
     * 拓展字段(json)
     */
    @Schema(description = "拓展字段(json)")
    private String extended;
}
