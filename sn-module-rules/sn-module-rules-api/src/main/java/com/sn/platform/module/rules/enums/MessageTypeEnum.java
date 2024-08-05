package com.sn.platform.module.rules.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * <h1>消息类型枚举类</h1>
 *
 * @author laona
 * @since 2023/11/23
 */
@Getter
public enum MessageTypeEnum {
    /**
     * 属性上报
     */
    PROPERTY_MESSAGE(1, "property"),
    /**
     * 事件上报
     */
    EVENT_MESSAGE(2, "event"),
    /**
     * 规则引擎处理
     */
    RULE_MESSAGE(3, "rule_engine"),
    /**
     * 未知消息
     */
    UNKNOWN_MESSAGE(4, "unknown")
    ;
    
    MessageTypeEnum(Integer code, String name) {
        this.name = name;
        this.code = code;
    }
    
    /**
     * 事件名称
     */
    private final String name;
    /**
     * 编码
     */
    private final Integer code;
    
    public static MessageTypeEnum of(Integer code) {
        for (MessageTypeEnum typeEnum : values()) {
            if (Objects.equals(typeEnum.getCode(), code)) {
                return typeEnum;
            }
        }
        return UNKNOWN_MESSAGE;
    }
    
    @Override
    public String toString() {
        return getName();
    }
    
}
