package com.sn.platform.framework.mq.rocketmq.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * <h1>消息类型枚举类</h1>
 *
 * @since 2023/11/23
 */
@Getter
public enum MessageTypeEnum {

    /**
     * 上报消息
     */
    REPORT_MESSAGE(0, "report"),
    /**
     * 属性上报消息
     */
    PROPERTY_MESSAGE(1, "property"),
    /**
     * 事件上报消息
     */
    EVENT_MESSAGE(2, "event"),
    /**
     * 业务数据
     */
    BIZ_MESSAGE(3, "biz"),
    /**
     * 未知消息
     */
    UNKNOWN_MESSAGE(-1, "unknown"),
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
}
