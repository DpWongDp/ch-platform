package com.sn.platform.module.assets.service.util;

import cn.hutool.core.date.StopWatch;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mqtt.config.MqttProducerConfiguration;
import com.sn.platform.framework.test.core.util.RandomUtils;
import com.sn.platform.module.assets.mqtt.vo.DeviceControlMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static com.sn.platform.module.assets.mqtt.config.ConsumerConfiguration.syncMap;

/**
 * @author laona
 * @since 2024/12/5
 */
@SpringBootTest
@Slf4j
public class DeviceDriverUtilsTest {

    @Resource
    private MqttProducerConfiguration.MqttMessageGateway messageGateway;

    @Test
    void test_mqttConnect() {
        messageGateway.send("testTopic", "testMessage");
    }

    @Test
    void test_mqttSync() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        DeviceControlMessage controlMessage = RandomUtils.randomPojo(DeviceControlMessage.class);
        String messageId = controlMessage.getMessageId();

        CompletableFuture<String> future = new CompletableFuture<>();
        syncMap.put(messageId, future);

        String topic = "testTopic";
        Message<String> message = MessageBuilder.withPayload(JSONUtil.toJsonStr(controlMessage)).build();
        messageGateway.send(topic, message);

        try {
            future.get(10, TimeUnit.SECONDS);
        } catch (Exception ignored) {
            log.warn("请求超时❌: topic: [{}], messageId: [{}]", topic, messageId);
        } finally {
            syncMap.remove(messageId);
        }

        syncMap.remove(messageId);
        stopWatch.stop();
        log.info("请求完成✅: \n{}", stopWatch.prettyPrint(TimeUnit.MILLISECONDS));
    }

}
