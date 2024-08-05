//package com.sn.platform.module.rules.mq.producer;
//
//import cn.hutool.core.bean.BeanUtil;
//import cn.hutool.core.date.LocalDateTimeUtil;
//import cn.hutool.core.map.MapUtil;
//import cn.hutool.core.util.IdUtil;
//import cn.hutool.core.util.RandomUtil;
//import cn.hutool.json.JSONUtil;
//import com.sn.platform.framework.test.core.util.RandomUtils;
//import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
//import com.sn.platform.module.rules.message.RuleEngineMessage;
//import lombok.SneakyThrows;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.rocketmq.client.producer.SendResult;
//import org.apache.rocketmq.common.message.Message;
//import org.apache.rocketmq.spring.core.RocketMQTemplate;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.cloud.stream.function.StreamBridge;
//import org.springframework.context.annotation.Import;
//
//import java.nio.charset.StandardCharsets;
//import java.time.LocalDateTime;
//import java.time.ZoneOffset;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.CountDownLatch;
//
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
///**
// * @author laona
// * @since 2024/4/2
// */
//@Slf4j
//@Import(MesMessageProducer.class)
//@SpringBootTest
//class MesMessageProducerTest {
//
//    private static final String TOPIC = "rules_message_send";
//
//    @Autowired
//    private MesMessageProducer mesMessageProducer;
//    @Autowired
//    private RocketMQTemplate rocketMQTemplate;
//    @Autowired
//    private StreamBridge streamBridge;
//
//    @Test
//    void sendMessage() {
//        RuleConfigDO configDO = new RuleConfigDO();
//        configDO.setId(IdUtil.fastUUID());
//        configDO.setName(String.valueOf(RandomUtil.randomChinese()));
//        configDO.setRespStartTime(LocalDateTimeUtil.now());
//        configDO.setRespEndTime(LocalDateTimeUtil.now().plusMinutes(10));
//        Map<String, Object> payload = BeanUtil.beanToMap(configDO);
//
//        Boolean result = mesMessageProducer.sendMessage(TOPIC, payload);
//        log.info("result: [{}], message: [{}]", result, JSONUtil.toJsonStr(payload));
//    }
//
//    @Test
//    void sendDelayMessage() {
//        LocalDateTime respStartTime = LocalDateTimeUtil.now().plusSeconds(45);
//        long delayTimeMs = respStartTime.toInstant(ZoneOffset.of("+8")).toEpochMilli();
//
//        RuleConfigDO configDO = new RuleConfigDO();
//        configDO.setId(IdUtil.simpleUUID());
//        configDO.setName("测试-laona");
//        configDO.setRespStartTime(respStartTime);
//        configDO.setRespEndTime(LocalDateTimeUtil.now().plusMinutes(10));
//        Map<String, Object> payload = BeanUtil.beanToMap(configDO);
//
//        Boolean result = mesMessageProducer.sendTimingMessage(delayTimeMs, TOPIC, payload);
//        log.info("Delivery time: [{}], result: [{}], message: [{}]", delayTimeMs, result, JSONUtil.toJsonStr(payload));
//    }
//
//    @SneakyThrows
//    @Test
//    void sendTimingMessage() {
//        RuleEngineMessage engineMessage = new RuleEngineMessage();
//        engineMessage.setMessageId(IdUtil.fastSimpleUUID());
//        engineMessage.setTimestamp(System.currentTimeMillis());
//        engineMessage.setThingId(RandomUtil.randomNumbers(6));
//        engineMessage.setPayload(MapUtil.of("时间", LocalDateTimeUtil.now().toString()));
//
//        Message message = new Message();
//        // message.setDeliverTimeMs(System.currentTimeMillis() + 3 * 24 * 60 * 60 * 1000);
//        message.setDeliverTimeMs(System.currentTimeMillis() + 5 * 60 * 1000);
//        message.setBody(JSONUtil.toJsonStr(engineMessage).getBytes(StandardCharsets.UTF_8));
//        message.setTopic("rules_message_send");
//        message.setTags("DeliverTimeMs");
//
//        SendResult result = rocketMQTemplate.getProducer().send(message);
//        log.info("发送的消息: [{}], 发送结果: [{}]", JSONUtil.toJsonStr(engineMessage), JSONUtil.toJsonStr(result));
//    }
//
//
//    @SneakyThrows
//    @Test
//    void sendTimingMessageByBatch() {
//        RuleEngineMessage engineMessage = new RuleEngineMessage();
//        engineMessage.setMessageId(IdUtil.fastSimpleUUID());
//        engineMessage.setTimestamp(System.currentTimeMillis());
//        engineMessage.setThingId(RandomUtil.randomNumbers(6));
//        engineMessage.setPayload(MapUtil.of("时间", LocalDateTimeUtil.now().toString()));
//
//        CountDownLatch counter = new CountDownLatch(3);
//
//        while (counter.getCount() > 0) {
//            Message message = new Message();
//            message.setDeliverTimeMs(System.currentTimeMillis() + 5 * 60 * 1000);
//            message.setBody(JSONUtil.toJsonStr(engineMessage).getBytes(StandardCharsets.UTF_8));
//            message.setTopic("rules_message_send");
//            message.setKeys("DeliverTimeMs");
//
//            SendResult result = rocketMQTemplate.getProducer().send(message);
//            log.info("发送的消息: [{}], 发送结果: [{}]", JSONUtil.toJsonStr(engineMessage), JSONUtil.toJsonStr(result));
//
//            counter.countDown();
//        }
//    }
//
//    /**
//     * TODO：还原批量发送1000条，出现块异常
//     */
//    @Disabled
//    @SneakyThrows
//    @Test
//    void sendBatchMessage_forTestException() {
//
//        int messageSize = 1000;
//
//        List<RuleEngineMessage> msgs = new ArrayList<>(messageSize);
//
//        for (int i = 0; i < messageSize; i++) {
//            RuleEngineMessage engineMessage = RandomUtils.randomPojo(RuleEngineMessage.class);
//            msgs.add(engineMessage);
//        }
//        // 启动需要配置对应的 bindingName
//        assertTrue(streamBridge.send("testBatchSendAndException-out-0", msgs));
//    }
//}