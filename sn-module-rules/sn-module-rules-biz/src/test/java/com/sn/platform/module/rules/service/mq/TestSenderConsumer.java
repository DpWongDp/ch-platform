package com.sn.platform.module.rules.service.mq;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rules.enums.RulesTopicConstants;
import com.sn.platform.module.rules.message.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;

import java.util.function.Consumer;

@Slf4j
// @Component
public class TestSenderConsumer implements Consumer<Message> {
    
    private final StreamBridge streamBridge;
    
    public TestSenderConsumer(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }
    
    @Override
    public void accept(Message message) {
        
        String payload = JSONUtil.toJsonStr(message);
        boolean sendResult = streamBridge.send(RulesTopicConstants.RULES_CONSUMER_TOPIC, payload);
        log.info("发送结果: [{}], 消息体: [{}]", sendResult, payload);
    }
}