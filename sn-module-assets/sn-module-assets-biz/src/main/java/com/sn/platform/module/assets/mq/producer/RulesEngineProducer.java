package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.module.rule.domain.message.CustomMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

/**
 * <h1>规则模块事件生产者</h1>
 *
 * @author laona
 * @since 2024/3/22
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RulesEngineProducer {
    
    private final String HEADERS_TOPIC_KEY = "rocketmq_TOPIC";
    private final StreamBridge streamBridge;
    
    public void sendRulesMessage(CustomMessage message) {
        // FIXME: 固定 topic，因为整个系统唯一。
        Message<CustomMessage> payload = MessageBuilder.withPayload(message).build();
        streamBridge.send("rulesEngineProducer-out-0", payload);
        log.info("[RulesEngineProducer] send message to binding({}), topic: [{}], with payload: [{}]",
                payload.getHeaders().getId(), payload.getHeaders().get(HEADERS_TOPIC_KEY),payload.getPayload());
    }
}
