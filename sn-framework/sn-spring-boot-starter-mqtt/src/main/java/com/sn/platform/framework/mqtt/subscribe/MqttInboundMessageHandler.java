package com.sn.platform.framework.mqtt.subscribe;

import com.sn.platform.framework.mqtt.message.MessageConsumer;
import com.sn.platform.framework.mqtt.message.MessageEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * {@link MqttInboundMessageHandler},
 *
 * @author ：liDongMing
 */
@Slf4j
@Component
public class MqttInboundMessageHandler implements MessageHandler {

    private MessageConsumer messageConsumer;

    public MqttInboundMessageHandler() {
    }

    @Override
    public void handleMessage(Message<?> message) throws MessagingException {
        Object payload = message.getPayload();
        MessageHeaders headers = message.getHeaders();
        String mqtt_receivedTopic = (String)headers.get("mqtt_receivedTopic");
        messageConsumer.offer(new MessageEntity(mqtt_receivedTopic,payload));
    }

    @Resource
    public void setMessageConsumer(MessageConsumer messageConsumer) {
        this.messageConsumer = messageConsumer;
    }
}