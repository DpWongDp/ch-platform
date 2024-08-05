package com.sn.platform.framework.mqtt.subscribe;

import com.sn.platform.framework.mqtt.api.MqttMessage;
import com.sn.platform.framework.mqtt.message.MessageConsumer;
import com.sn.platform.framework.mqtt.queue.CommonQueue;
import org.springframework.context.annotation.Bean;

import jakarta.annotation.Resource;

/**
 * {@link MessageListenerRegistry},
 *
 * @author ：liDongMing
 */
public abstract class MessageListenerRegistry implements MqttMessage{

    protected CommonQueue commonQueue;

    protected class RegistrationImpl<T extends MqttMessage>{
        private MessageConsumer messageConsumer;
        private T message;

        public RegistrationImpl(T message) {
            this.message = message;
            messageConsumer = new MessageConsumer(this.message);
        }

        @Bean
        public MessageConsumer getMessageConsumer() {
            return messageConsumer;
        }
    }

    public CommonQueue getCommonQueue() {
        return commonQueue;
    }

    @Resource
    public void setCommonQueue(CommonQueue commonQueue) {
        this.commonQueue = commonQueue;
    }
}
