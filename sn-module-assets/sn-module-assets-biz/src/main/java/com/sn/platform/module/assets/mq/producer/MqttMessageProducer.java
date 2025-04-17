package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.util.Asserts;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

/**
 * <h1>MQTT 消息发送</h1>
 * @author laona
 * @since 2025/4/15
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MqttMessageProducer {

    private final StreamBridge streamBridge;

    /**
     * 发送分区消息
     * @param message 消息内容
     * @param partitionKey 分区键 - 通常使用设备ID或其他业务键
     */
    public void sendMessage(DeviceMessageEvent message, String partitionKey) {
        Asserts.notNull(message, "消息不能为空");
        Asserts.notNull(partitionKey, "分区键不能为空");

        // 创建消息并设置分区键
        Message<DeviceMessageEvent> msg = MessageBuilder
                .withPayload(message)
                .setHeader("partitionKey", partitionKey)
                .build();

        log.debug("发送MQTT消息到分区，消息内容: {}, 分区键: {}", message, partitionKey);
        streamBridge.send("mqttMessageProducer-out-0", msg);
    }

    /**
     * 使用 thingId 作为分区键发送消息
     */
    public void sendMessage(DeviceMessageEvent message) {
        Asserts.notNull(message, "消息不能为空");
        // message 中的 thingId 是必须有的
        Asserts.notNull(message.getMessage(), "消息不能为空");
        Asserts.notNull(message.getMessage().getThingId(), "设备ID不能为空");

        sendMessage(message, message.getMessage().getMessageId());
    }
}
