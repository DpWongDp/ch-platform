package com.sn.platform.module.assets.mqtt.config;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mqtt.config.MqttProperties;
import com.sn.platform.module.assets.mqtt.vo.DeviceControlMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author laona
 * @since 2024/12/6
 */
@Slf4j
@Configuration
public class ConsumerConfiguration {

    public final static Map<String, CompletableFuture<String>> syncMap = new ConcurrentHashMap<>();

    @Bean(name = "mqttInputChannel2")
    public MessageChannel mqttInputChannel2() {
        return new DirectChannel();
    }

    @Bean("inbound2")
    public MessageProducer inbound(MqttPahoClientFactory mqttPahoClientFactory,
                                   MqttProperties mqttProperties, MessageChannel mqttInputChannel2) {
        String clientId = mqttProperties.getClientId() + "-consumer2-" + System.currentTimeMillis();
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter(clientId, mqttPahoClientFactory);
        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new DefaultPahoMessageConverter());
        adapter.setOutputChannel(mqttInputChannel2);
        return adapter;
    }

    @Bean("handler2")
    @ServiceActivator(inputChannel = "mqttInputChannel2")
    public MessageHandler handler2(MessageProducer inbound2) {

        ((MqttPahoMessageDrivenChannelAdapter) inbound2).addTopic("/iot/function/invoke/reply", 1);

        return message -> {
            String response = (String) message.getPayload();
//            String requestId = message.getHeaders().get("id", String.class);
            String topic = message.getHeaders().get("mqtt_receivedTopic", String.class);
            if (!StrUtil.equals("/iot/function/invoke/reply", topic)) {
                log.info("不处理当前 topic: [{}]", topic);
                return;
            }
            DeviceControlMessage controlMessage = JSONUtil.toBean(response, DeviceControlMessage.class);
            if (controlMessage != null) {
                String messageId = controlMessage.getMessageId();
                if (syncMap.containsKey(messageId)) {
                    CompletableFuture<String> future = syncMap.remove(messageId);
                    if (future != null) {
                        log.info("正常返回了: messageId: [{}], response: [{}]", messageId, response);
                        future.complete(response);
                    }
                }
            }
        };
    }
}
