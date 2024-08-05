package com.sn.platform.framework.mqtt.message;

import lombok.Data;

/**
 * {@link MessageEntity},消息实体类
 * @author ：liDongMing
 */
@Data
public class MessageEntity {

    private String topic;
    private Object message;

    public MessageEntity(String topic, Object message) {
        this.topic = topic;
        this.message = message;
    }
}
