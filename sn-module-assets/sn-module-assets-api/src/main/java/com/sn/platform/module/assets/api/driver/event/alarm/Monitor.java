package com.sn.platform.module.assets.api.driver.event.alarm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 传感器
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Monitor {
    /**
     * id
     */
    private String id;
    /**
     * 监测类型
     */
    private String monitorTypeCode;
    /**
     * 监测名称
     */
    private String monitorTypeName;
    /**
     * 监测值
     */
    private String monitorValue;
    /**
     * 监测值所属通道Id
     */
    private String monitorChannelId;
    /**
     * 监测小类名称
     */
    private String monitorSpecificName;
    /**
     * 监测小类key
     */
    private String monitorTypeKey;
}
