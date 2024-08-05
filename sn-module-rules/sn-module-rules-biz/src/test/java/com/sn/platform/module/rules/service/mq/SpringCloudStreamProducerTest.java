package com.sn.platform.module.rules.service.mq;

import cn.hutool.core.util.RandomUtil;
import com.sn.platform.module.rules.enums.MessageTypeEnum;
import com.sn.platform.module.rules.message.Message;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.HashMap;
import java.util.Map;

/**
 * <h1>SpringCloud Stream 生产者</h1>
 * @author laona
 * @since 2024/3/19
 */
@Slf4j
// @PropertySource(value = {"classpath:/application-local.yaml"})
@ExtendWith(SpringExtension.class)
@SpringBootApplication
public class SpringCloudStreamProducerTest {
    
    @Autowired
    private StreamBridge streamBridge;
    
    @Test
    void contextLoad() {
    }
    
    @Test
    void testSendMessage() {
        Message message = new Message();
        message.setMessageId(RandomUtil.randomString(20));
        message.setMessageType(MessageTypeEnum.PROPERTY_MESSAGE);
        message.setTimestamp(System.currentTimeMillis());
        message.setThingId(RandomUtil.randomNumbers(6));
        
        Map<String, Object> payload = new HashMap<>();
        payload.put("producer", SpringCloudStreamProducerTest.class.getSimpleName());
        payload.put("author", "老衲");
        message.setPayload(payload);
        
        streamBridge.send("rulesMessageConsumer-out-0", message);
    }
}
