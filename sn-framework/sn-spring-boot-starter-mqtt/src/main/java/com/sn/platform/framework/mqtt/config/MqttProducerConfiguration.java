package com.sn.platform.framework.mqtt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

/**
 * MQTT 生产者通道
 * @author LLD
 * @date 2024/10/28
 */
@Component
@DependsOn("mqttPahoClientFactory")
@IntegrationComponentScan
public class MqttProducerConfiguration {

    @Bean
    @ServiceActivator(inputChannel = "mqttOutboundChannel")
    public MessageHandler mqttOutbound(MqttPahoClientFactory mqttPahoClientFactory,
                                       MqttProperties mqttProperties) {
        // TODO 目前还没有用上生产者，但是也注册进来了，可以看看这个后续如何处理
        String clientId = mqttProperties.getClientId() + "-producer" + System.currentTimeMillis();
        MqttPahoMessageHandler messageHandler =
                new MqttPahoMessageHandler(clientId, mqttPahoClientFactory);
        messageHandler.setAsync(true);
        messageHandler.setDefaultTopic("testTopic");
        return messageHandler;
    }

    @Bean
    public MessageChannel mqttOutboundChannel() {
        return new DirectChannel();
    }

    @MessagingGateway(defaultRequestChannel = "mqttOutboundChannel")
    public interface MqttMessageGateway {

        void send(@Header(MqttHeaders.TOPIC) String topic, String data,@Header(MqttHeaders.QOS) Integer qos);

        default void send(@Header(MqttHeaders.TOPIC) String topic, String data) {
            send(topic, data, 2);
        }

        void send(@Header(MqttHeaders.TOPIC) String topic, Message<?> msg, @Header(MqttHeaders.QOS) Integer qos);

        default void send(@Header(MqttHeaders.TOPIC) String topic, Message<?> msg) {
            send(topic, msg, 2);
        }

    }
}
