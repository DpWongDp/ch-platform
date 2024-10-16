package com.sn.platform.module.rule.mq.producer;

import jakarta.annotation.Resource;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

/**
 * @author laona
 * @since 2024-10-11
 */
@Component
public class MessageResultProducer<T> {

    final String BINDING_NAME = "messageResultProducer-out-0";
    @Resource
    private StreamBridge streamBridge;
    
    public Boolean send(T message) {
        return streamBridge.send(BINDING_NAME, message);
    }
}
