package com.sn.platform.framework.mqtt.config;

import cn.hutool.core.util.StrUtil;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;

/**
 * mqtt连接工厂构建
 *
 * @author LLD
 * @date 2024-10-28
 */
@Configuration
@EnableConfigurationProperties({MqttProperties.class})
public class MqttAutoConfiguration {

    @Bean
    public MqttPahoClientFactory mqttPahoClientFactory(MqttProperties mqttProperties) {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
        if (StrUtil.isNotBlank(mqttProperties.getUrls())) {
            mqttConnectOptions.setServerURIs(mqttProperties.getUrls().split(","));
            mqttConnectOptions.setUserName(mqttProperties.getUsername());
            mqttConnectOptions.setPassword(mqttProperties.getPassword().toCharArray());
            // 自动重连
            mqttConnectOptions.setAutomaticReconnect(true);
            // 默认不开启新会话，保证数据不丢失
            mqttConnectOptions.setCleanSession(false);
            // 设置心跳间隔
            mqttConnectOptions.setKeepAliveInterval(30);
            // 设置更大分发消息
            mqttConnectOptions.setMaxInflight(1000);
        }
        factory.setConnectionOptions(mqttConnectOptions);
        return factory;
    }
}
