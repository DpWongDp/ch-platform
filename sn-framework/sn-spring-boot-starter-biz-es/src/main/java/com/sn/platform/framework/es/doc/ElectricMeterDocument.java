package com.sn.platform.framework.es.doc;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author laona
 * @since 2024-05-16
 */
@Data
@Accessors(chain = true)
public class ElectricMeterDocument implements IDocument {
    /**
     * 主键
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String logId;
    /**
     * 设备Id
     */
    private String deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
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
    private String type;
    /**
     * 采集时间
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectionTime;
    /**
     * 上一次采集时间
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
     * 设备上报的真实值
     */
    private BigDecimal meterReading;
    /**
     * 花费
     */
    private BigDecimal cost;
    /**
     * 时间戳（为数据上报的原始时间戳，数据上报的时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "epoch_millis")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Long timestamp;
    /**
     * 创建时间（当前数据保存的时间，业务创建时间）
     */
    @IndexField(fieldType = FieldType.DATE, dateFormat = "yyyy-MM-dd HH:mm:ss")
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
     * 拓展字段(json串)
     */
    private String extended;
}
