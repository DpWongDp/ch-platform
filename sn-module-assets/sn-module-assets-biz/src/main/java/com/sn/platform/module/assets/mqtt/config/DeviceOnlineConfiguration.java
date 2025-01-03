package com.sn.platform.module.assets.mqtt.config;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.config.MqttProperties;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.service.business.BusinessEnergyFireDataService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

/**
 * DeviceOnlineConfiguration 配置类，负责配置 MQTT 订阅和消息处理。
 */
@Slf4j
@Configuration
@Order(Integer.MAX_VALUE - 1)
public class DeviceOnlineConfiguration {

    @Resource
    private MqttProperties mqttProperties;

    @Resource
    private MqttPahoClientFactory mqttPahoClientFactory;

    @Resource
    private BusinessEnergyFireDataService businessEnergyFireDataService;

    /**
     * 定义 MQTT 输入通道。
     *
     * @return DirectChannel 实例
     */
    @Bean(name = "mqttInputChannel3")
    public MessageChannel mqttInputChannel3() {
        return new DirectChannel();
    }

    /**
     * 定义 MQTT 消息驱动适配器，用于接收 MQTT 消息并发送到指定的消息通道。
     *
     * @param mqttInputChannel3 MQTT 输入通道
     * @return MessageProducer 实例
     */
    @Bean("inbound3")
    public MqttPahoMessageDrivenChannelAdapter inbound(MqttPahoClientFactory mqttPahoClientFactory,
                                                       MessageChannel mqttInputChannel3) {
        String clientId = mqttProperties.getClientId() + "-consumer3-" + System.currentTimeMillis();
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter(clientId, mqttPahoClientFactory);
        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new DefaultPahoMessageConverter()); // 使用自定义转换器
        adapter.setOutputChannel(mqttInputChannel3);
        return adapter;
    }

    /**
     * 定义消息处理器，用于处理接收到的 MQTT 消息。
     *
     * @param inbound3 MQTT 消息驱动适配器
     * @return MessageHandler 实例
     */
    @Bean("handler3")
    @ServiceActivator(inputChannel = "mqttInputChannel3")
    public MessageHandler handler3(MqttPahoMessageDrivenChannelAdapter inbound3) {
        // 设置监听的 Topic 及 QoS
        inbound3.addTopic(SubscribeTopicEnum.BUSINESS_ENERGY_FIRE_DATA_TOPIC.getSubscribeTopic(), 1);

        // 返回消息处理器
        return message -> {
            try {
                // 获取消息载荷
                BaseMessage baseMessage = JSONUtil.toBean(String.valueOf(message.getPayload()), BaseMessage.class);
                // 调用服务类处理消息
                businessEnergyFireDataService.handleMessage(baseMessage);
            } catch (Exception e) {
                log.error("[DeviceOnlineConfiguration]-处理消息时发生异常", e);
            }
        };
    }
}
