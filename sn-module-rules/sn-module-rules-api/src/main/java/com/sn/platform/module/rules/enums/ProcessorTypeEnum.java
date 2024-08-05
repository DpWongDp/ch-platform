package com.sn.platform.module.rules.enums;

import lombok.Getter;

/**
 * <h1>消息处理器类型枚举类</h1>
 * @author laona
 * @since 2023/11/23
 */
@Getter
public enum ProcessorTypeEnum {
    
    /**
     * 告警事件处理器
     */
    ALARM_PROCESSOR(1, "alarm_center"),
    /**
     * 事件中心处理器
     */
    EVENT_PROCESSOR(2, "event_center")
    ;
    
    
    /**
     * 名称
     */
    private final String name;
    /**
     * 编号
     */
    private final Integer code;
    
    ProcessorTypeEnum(Integer code, String name) {
        this.name = name;
        this.code = code;
    }
}
