package com.sn.platform.module.rules.mq.producer;

import com.sn.platform.module.rules.enums.RulesTopicConstants;
import com.sn.platform.module.rules.message.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * <h1>规则引擎事件消息生产者</h1>
 *
 * @author laona
 * @since 2023/11/24
 */
@Slf4j
@Component
public class RulesMessageProducer {
    
    @Resource
    private StreamBridge streamBridge;
    
    public void send(Object data) {
        streamBridge.send(RulesTopicConstants.RULES_RULE_PRODUCER, data);
    }
    
    public void sendMessage(Message message) {
        streamBridge.send(RulesTopicConstants.RULES_RULE_PRODUCER, message);
    }
}
