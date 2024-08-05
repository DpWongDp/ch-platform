package com.sn.platform.module.rules.service.mq;

import cn.hutool.core.util.RandomUtil;
import com.sn.platform.module.rules.enums.MessageTypeEnum;
import com.sn.platform.module.rules.message.EventMessage;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * <h1>RocketMQ stream测试类</h1>
 * @author laona
 * @since 2023/11/24
 */
@Slf4j
@SpringBootTest
// @PropertySource(value = {"classpath:/application-local.yaml"})
public class MqStreamTest {
    
    @Autowired
    private TestReceiveConsumer producer;
    
    @Test
    void context() {
        log.info("starting testing for rocketMQ");
    }
    
    @Test
    public void test_eventProducer() {
        EventMessage message = new EventMessage();
        message.setMessageId(RandomUtil.randomString(8));
        message.setThingId(RandomUtil.randomString(4));
        message.setMessageType(RandomUtil.randomEle(MessageTypeEnum.values()));
        // message.setPayload(JsonUtils.parseObject(message, Map.class));
        producer.accept(message);
    }
    
    @Test
    public void test_alarmProducer() {
        EventMessage message = new EventMessage();
        message.setMessageId(RandomUtil.randomString(8));
        message.setThingId(RandomUtil.randomString(4));
        message.setMessageType(RandomUtil.randomEle(MessageTypeEnum.values()));
        // message.setPayload(JSONObject.toJSONString(message));
        // rulesMessageProducer.sendAlarmMessage(message);
        producer.accept(message);
    }
    
    
    @Test
    public void test_eventConsumer() {
        EventMessage message = new EventMessage();
        message.setMessageId(RandomUtil.randomString(8));
        message.setThingId(RandomUtil.randomString(4));
        message.setMessageType(RandomUtil.randomEle(MessageTypeEnum.values()));
        // message.setPayload(JSONObject.toJSONString(message));
        // rulesMessageProducer.sendMessage(RulesTopicConstants.EVENT_CONSUMER, message);
        producer.accept(message);
    }
    
    @Test
    public void test_alarmConsumer() {
        EventMessage message = new EventMessage();
        message.setMessageId(RandomUtil.randomString(8));
        message.setThingId(RandomUtil.randomString(4));
        message.setMessageType(RandomUtil.randomEle(MessageTypeEnum.values()));
        // message.setPayload(JSONObject.toJSONString(message));
        // rulesMessageProducer.sendMessage(RulesTopicConstants.ALARM_CONSUMER, message);
        producer.accept(message);
    }
}
