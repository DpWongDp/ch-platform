package com.sn.platform.framework.mqtt.message;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.MessagingException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 消费者消息处理类
 *
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
public class ConsumerMessageHandle implements MessageHandler, ApplicationContextAware {
    
    private final MqttPahoMessageDrivenChannelAdapter adapter;
    private final Map<String, ConsumerMessage> consumerMessageMap = new HashMap<>();
    
    public ConsumerMessageHandle(MqttPahoMessageDrivenChannelAdapter adapter) {
        this.adapter = adapter;
    }
    
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 初始化扫描订阅的topic
        Map<String, ConsumerMessage> consumerBeans = applicationContext.getBeansOfType(ConsumerMessage.class);
        for (Map.Entry<String, ConsumerMessage> entry : consumerBeans.entrySet()) {
            ConsumerMessage message = entry.getValue();
            adapter.addTopic(message.subscribeTopic(), 0);
            consumerMessageMap.put(message.subscribeTopic(), message);
        }
    }
    
    @Override
    public void handleMessage(Message<?> message) throws MessagingException {
        String topic = String.valueOf(message.getHeaders().get("mqtt_receivedTopic"));
        ConsumerMessage consumerMessage = consumerMessageMap.get(topic);
        BaseMessage baseMessage = buildMessage(consumerMessage, message);
        if (ObjectUtil.isNull(baseMessage)) {
            log.warn("[handleMessage] MQTT解析原始数据失败，数据丢弃，topic:[{}],原始数据:[{}]", topic, message.getPayload());
            return;
        }
        consumerMessage.onMessage(topic, baseMessage);
    }
    
    /**
     * 构建统一消息
     *
     * @param consumerMessage 消费者信息
     * @param message         mqtt统一消息
     * @return BaseMessage
     */
    private BaseMessage buildMessage(ConsumerMessage consumerMessage, Message<?> message) {
        boolean isJson = JSONUtil.isTypeJSON(JSONUtil.toJsonStr(message.getPayload()));
        if (!isJson) {
            // 不是json格式消息，丢弃
            log.warn("[buildMessage]不是json格式消息，丢弃:[{}]",JSONUtil.toJsonStr(message));
            return null;
        }
        BaseMessage baseMessage = JSONUtil.toBean(JSONUtil.toJsonStr(message.getPayload()), BaseMessage.class);
        if (ObjectUtil.isNull(baseMessage) || ObjectUtil.isNull(baseMessage.getPayload())) {
            // 内容为空，丢弃
            log.warn("[buildMessage]内容为空，丢弃:[{}]",JSONUtil.toJsonStr(message));
            return null;
        }
        Optional.of(message.getHeaders())
                .map(MessageHeaders::getId)
                .ifPresentOrElse(
                        uuid -> baseMessage.setMessageId(uuid.toString()),
                        () -> baseMessage.setMessageId(IdUtil.fastSimpleUUID())
                );
        baseMessage.setMessageId(IdUtil.fastSimpleUUID());
        baseMessage.setTimestamp(System.currentTimeMillis());
        if (StrUtil.isNotBlank(baseMessage.getThingId())) {
            // 填充用户信息
            BaseMessage userInfo = consumerMessage.getUserInfo(baseMessage.getThingId());
            if (ObjectUtil.isNull(userInfo)) {
                // 有三方标识，但是查不到用户信息，丢弃
                log.warn("[buildMessage]有三方标识，但是查不到用户信息，丢弃:[{}]",JSONUtil.toJsonStr(message));
                return null;
            }
            baseMessage.setUserInfo(userInfo.getUserInfo());
            baseMessage.setExtension(userInfo.getExtension());
        }
        return baseMessage;
    }
    
}
