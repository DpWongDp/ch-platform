package com.sn.platform.framework.mqtt.message;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessagingException;

import java.util.HashMap;
import java.util.Map;

/**
 * 消费者消息处理类
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
public class ConsumerMessageHandle implements MessageHandler, ApplicationContextAware {

    Map<String, ConsumerMessage> consumerMessageMap = new HashMap<String, ConsumerMessage>();
    private final MqttPahoMessageDrivenChannelAdapter adapter;

    public ConsumerMessageHandle(MqttPahoMessageDrivenChannelAdapter adapter){
        this.adapter = adapter;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 初始化扫描订阅的topic
        Map<String, ConsumerMessage> consumerBeans = applicationContext.getBeansOfType(ConsumerMessage.class);
        for(Map.Entry<String, ConsumerMessage> entry : consumerBeans.entrySet()){
            ConsumerMessage message = entry.getValue();
            adapter.addTopic(message.subscribeTopic(), 0);
            consumerMessageMap.put(message.subscribeTopic(), message);
        }
    }

    @Override
    public void handleMessage(Message<?> message) throws MessagingException {
        String topic = String.valueOf(message.getHeaders().get("mqtt_receivedTopic"));
        consumerMessageMap.get(topic).onMessage(topic, message.getPayload());
    }

}
