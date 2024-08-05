package com.sn.platform.module.rules.mq.producer;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rules.message.RuleEngineMessage;
import com.sn.platform.module.rules.mq.consumer.RulesConfigConsumer;
import com.sn.platform.module.rules.mq.consumer.RulesMessageConsumer;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.ComponentScan;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;

/**
 * @author laona
 * @since 2024/3/20
 */
@Slf4j
@ComponentScan(
        excludeFilters = @ComponentScan.Filter(
                classes = {RulesConfigConsumer.class, RulesMessageConsumer.class}
        )
)
@SpringBootTest
class RulesMessageProducerTest {
    
    @Resource
    private RulesMessageProducer producer;
    @Resource
    private RocketMQTemplate rocketMQTemplate;
    @Resource
    private StreamBridge streamBridge;
    
    @Test
    void sendDelayMessage() throws InterruptedException, MQBrokerException, RemotingException, MQClientException {
        
        CountDownLatch countDownLatch = new CountDownLatch(1);
        while (countDownLatch.getCount() > 0) {
            
            Message message = new Message();
            message.setDeliverTimeMs(System.currentTimeMillis() + 2 * 60 * 1000L);
            message.setTopic("tp_rules_message_send");
            
            RuleEngineMessage engineMessage = new RuleEngineMessage();
            engineMessage.setMessageId(String.valueOf(countDownLatch.getCount()));
            engineMessage.setTimestamp(System.currentTimeMillis());
            engineMessage.setThingId(RandomUtil.randomNumbers(6));
            engineMessage.setPayload(
                    MapUtil.of("当前时间",
                            LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
            );
            
            message.setBody(JSONUtil.toJsonStr(engineMessage).getBytes(StandardCharsets.UTF_8));
            
            rocketMQTemplate.getProducer().send(message);
            countDownLatch.countDown();
        }
        countDownLatch.await();
        
        Assertions.assertDoesNotThrow(() -> new Exception());
    }
    
    
    @SneakyThrows
    @Test
    void send() {
        CountDownLatch countDownLatch = new CountDownLatch(10);
        while (countDownLatch.getCount() > 0) {
            RuleEngineMessage engineMessage = new RuleEngineMessage();
            engineMessage.setMessageId(RandomUtil.randomString(16));
            engineMessage.setTimestamp(System.currentTimeMillis());
            engineMessage.setThingId(RandomUtil.randomNumbers(6));
            engineMessage.setPayload(MapUtil.of("ext", "阿里嘎多" + RandomUtil.randomString(2)));
            producer.send(engineMessage);
            countDownLatch.countDown();
            Thread.sleep(200);
        }
    }
    
    @SneakyThrows
    @Test
    void send_delayMessage() {
        CountDownLatch countDownLatch = new CountDownLatch(10);
        while (countDownLatch.getCount() > 0) {
            
            RuleEngineMessage engineMessage = new RuleEngineMessage();
            engineMessage.setMessageId(String.valueOf(countDownLatch.getCount()));
            engineMessage.setTimestamp(System.currentTimeMillis());
            engineMessage.setThingId(RandomUtil.randomNumbers(6));
            
            countDownLatch.countDown();
            
            // long delay = System.currentTimeMillis() + RandomUtil.randomInt(100);
            long delay = System.currentTimeMillis() + 13_000;
           
            Message message = new Message();
            message.setTopic("rules_message_send");
            message.setDeliverTimeMs(delay);
            message.setBody(JSONUtil.toJsonStr(engineMessage).getBytes(StandardCharsets.UTF_8));
            
            rocketMQTemplate.getProducer().send(message);
        }
        
        // 20s 后再发一条消息
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                RuleEngineMessage engineMessage = new RuleEngineMessage();
                engineMessage.setMessageId(String.valueOf(countDownLatch.getCount()));
                engineMessage.setTimestamp(System.currentTimeMillis());
                engineMessage.setThingId(RandomUtil.randomNumbers(6));
                
                countDownLatch.countDown();
                
                // long delay = System.currentTimeMillis() + RandomUtil.randomInt(100);
                long delay = System.currentTimeMillis() + 13_000;
                
                Message message = new Message();
                message.setTopic("rules_message_send");
                message.setDeliverTimeMs(delay);
                message.setBody(JSONUtil.toJsonStr(engineMessage).getBytes(StandardCharsets.UTF_8));
                
                try {
                    log.info("当前时间: [{}]", LocalDateTimeUtil.now());
                    rocketMQTemplate.getProducer().send(message);
                } catch (MQClientException | RemotingException | MQBrokerException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, 20);
    }
}