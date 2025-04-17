package com.sn.platform.framework.mqtt.config;

import com.sn.platform.framework.mqtt.message.CustomReactiveMessageHandler;
import org.aspectj.weaver.ast.Var;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.channel.ExecutorChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.ReactiveMessageHandler;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;

/**
 * MQTT 消费者通道
 *
 * @author LLD
 * @date 2024/10/28
 */
@Component
@DependsOn("mqttPahoClientFactory")
public class MqttConsumerConfiguration {

    @Bean
    public MessageChannel mqttInputChannel() {
        return new ExecutorChannel(Executors.newFixedThreadPool(4));
    }

    @Bean
    public MessageProducer inbound(MqttPahoClientFactory mqttPahoClientFactory,
                                   MqttProperties mqttProperties,
                                   MessageChannel mqttInputChannel) {
        String clientId = mqttProperties.getClientId() + "-consumer-" + System.currentTimeMillis();
        MqttPahoMessageDrivenChannelAdapter adapter = new MqttPahoMessageDrivenChannelAdapter(clientId, mqttPahoClientFactory);
        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new DefaultPahoMessageConverter());
        adapter.setOutputChannel(mqttInputChannel);
        return adapter;
    }

    @Bean
    public IntegrationFlow flow(ReactiveMessageHandler handler) {
        return IntegrationFlow.from("mqttInputChannel")
                .handle(handler)
                .get();
    }

    @Bean
    @ServiceActivator(inputChannel = "mqttInputChannel")
    public ReactiveMessageHandler handler(MessageProducer inbound) {
        return new CustomReactiveMessageHandler((MqttPahoMessageDrivenChannelAdapter) inbound);
    }

}
