package com.sn.platform.framework.es.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>设备日志类型枚举</h1>
 * @author laona
 * @since 2024-05-15
 */
@Getter
@AllArgsConstructor
public enum DeviceLogTypeEnum {
    
    /**
     * 属性上报
     */
    properties,
    /**
     * 事件上报
     */
    event,
    /**
     * 服务上报
     */
    services
    
    ;
    
    public String getId() {
        return name();
    }
}
