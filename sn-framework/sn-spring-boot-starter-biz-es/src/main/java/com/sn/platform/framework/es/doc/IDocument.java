package com.sn.platform.framework.es.doc;

import java.time.LocalDateTime;

/**
 * @author laona
 * @since 2024-05-15
 */
public interface IDocument {
    /**
     * 主键 ID
     */
    String getLogId();
    /**
     * 设备 ID
     */
    String getDeviceId();
    /**
     * 时间戳
     */
    Long getTimestamp();
    /**
     * 创建时间
     */
    LocalDateTime getCreateTime();
}
