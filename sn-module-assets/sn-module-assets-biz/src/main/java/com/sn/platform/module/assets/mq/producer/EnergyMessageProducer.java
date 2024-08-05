package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.framework.mq.rocketmq.message.BaseMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

/**
 * @author laona
 * @since 2024-05-17
 */
@Slf4j
@Component
@RequiredArgsConstructor
@SuppressWarnings("all")
public class EnergyMessageProducer {
    
    private final String TOPIC = "energyMessageProducer-out-0";
    private final StreamBridge streamBridge;
    
    public Boolean send(BaseMessage message) {
        return send(TOPIC, message);
    }
    
    protected Boolean send(String topic, BaseMessage message) {
        return streamBridge.send(topic, message);
    }
    
}
