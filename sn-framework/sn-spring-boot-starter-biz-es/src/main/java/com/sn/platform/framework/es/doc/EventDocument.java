package com.sn.platform.framework.es.doc;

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
 * <h1>事件日志</h1>
 * @author laona
 * @since 2024-05-15
 */
@Data
@Accessors(chain = true)
public class EventDocument implements IDocument {
    /**
     * 文档ID，需要自定义
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String logId;
    /**
     * 设备 ID
     */
    private String deviceId;

    /**
     * 物模型属性
     */
    private String property;
    /**
     * 数值
     */
    private BigDecimal numberValue;
    /**
     * 数值(字符串)
     */
    private String value;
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
}
