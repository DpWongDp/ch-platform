package com.sn.platform.framework.mqtt.subscribe;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.framework.mqtt.props.MqttProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

import java.time.Instant;

/**
 * {@link MqttSubscribeConfiguration},
 *
 * @author ：liDongMing
 */
@Configuration
@IntegrationComponentScan
@EnableConfigurationProperties({MqttProperties.class})
public class MqttSubscribeConfiguration {

    @Value("${driver.mqtt.default.topic}")
    private String defaultTopic;

    @Value("${driver.mqtt.default.qos}")
    private Integer defaultQos;

    @Autowired
    private MqttProperties prop;
    @Autowired
    private MqttInboundMessageHandler mqttInboundMessageHandler;
    @Autowired
    private MqttPahoClientFactory mqttClientFactory;

    public MqttSubscribeConfiguration(MqttProperties prop,
                                      MqttInboundMessageHandler mqttInboundMessageHandler) {
        this.prop = prop;
        this.mqttInboundMessageHandler = mqttInboundMessageHandler;
    }

    @Bean
    public MqttPahoMessageDrivenChannelAdapter mqttInbound(MqttPahoClientFactory mqttClientFactory) {
        String[] topics = CollectionUtil.isNotEmpty(prop.getTopics())?prop.getTopics().toArray(new String[prop.getTopics().size()]):new String[]{defaultTopic};
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter(
                        prop.getClientId() + "-sub-" + Instant.now().toEpochMilli(),
                        mqttClientFactory,
                        topics);
        adapter.setConverter(new DefaultPahoMessageConverter());
        adapter.setQos(defaultQos);
        adapter.setOutputChannel(mqttInboundChannel());
        return adapter;
    }

    @Bean
    @ServiceActivator(inputChannel = "mqttInboundChannel")
    public MessageHandler InboundMessageHandler() {
        return mqttInboundMessageHandler;
    }

    @Bean
    public MessageChannel mqttInboundChannel() {
        return new DirectChannel();
    }
}
