package com.sn.platform.framework.mqtt.publish;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.mqtt.props.MqttProperties;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

import java.time.Instant;

/**
 * {@link MqttPublishConfiguration},
 *
 * @author ：liDongMing
 */
@Configuration
@IntegrationComponentScan
@EnableConfigurationProperties({MqttProperties.class})
public class MqttPublishConfiguration {
    @Value("${driver.mqtt.default.topic}")
    private String defaultTopic;

    @Value("${driver.mqtt.default.qos}")
    private Integer defaultQos;
    @Autowired
    private MqttProperties prop;

    @Bean("commonMqttClientFactory")
    public MqttPahoClientFactory mqttClientFactory() {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        if(StrUtil.isNotBlank(prop.getUrl()))
            mqttConnectOptions.setServerURIs(new String[]{prop.getUrl()});
        if(StrUtil.isNotBlank(prop.getUsername()))
            mqttConnectOptions.setUserName(prop.getUsername());
        if(StrUtil.isNotBlank(prop.getPassword()))
            mqttConnectOptions.setPassword(prop.getPassword().toCharArray());
        // 客户端断线时暂时不清除，直到超时注销
        mqttConnectOptions.setCleanSession(false);
        mqttConnectOptions.setAutomaticReconnect(true);
//        mqttConnectOptions.setMaxInflight(32000);
        mqttConnectOptions.setMaxInflight((Runtime.getRuntime().availableProcessors() * 2) * 6);
        factory.setConnectionOptions(mqttConnectOptions);
        return factory;
    }

    @Bean
    @ServiceActivator(inputChannel = "mqttOutboundChannel")
    public MessageHandler mqttOutbound(MqttPahoClientFactory mqttClientFactory) {
        MqttPahoMessageHandler messageHandler = new MqttPahoMessageHandler(
                prop.getClientId() + "-pub-" + Instant.now().toEpochMilli(), mqttClientFactory);
        messageHandler.setAsync(true);
        messageHandler.setDefaultRetained(false);
        messageHandler.setAsyncEvents(true);
        // Exactly Once
        messageHandler.setDefaultQos(defaultQos);
        messageHandler.setDefaultTopic(defaultTopic);
        return messageHandler;
    }

    @Bean
    public MessageChannel mqttOutboundChannel() {
        return new DirectChannel();
    }

}
