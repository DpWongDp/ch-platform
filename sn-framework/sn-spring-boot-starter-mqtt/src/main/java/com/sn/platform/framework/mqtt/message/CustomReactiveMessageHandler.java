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
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.ReactiveMessageHandler;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 消费者消息处理类
 *
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
@Component
public class CustomReactiveMessageHandler implements ReactiveMessageHandler, ApplicationContextAware {

    private final MqttPahoMessageDrivenChannelAdapter adapter;
    private final Map<String, ConsumerMessage> consumerMessageMap = new ConcurrentHashMap<>();
    private final Scheduler scheduler;

    public CustomReactiveMessageHandler(MqttPahoMessageDrivenChannelAdapter adapter) {
        this.adapter = adapter;
        this.scheduler = Schedulers.boundedElastic();
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 初始化扫描订阅的topic
        Map<String, ConsumerMessage> consumerBeans = applicationContext.getBeansOfType(ConsumerMessage.class);
        for (Map.Entry<String, ConsumerMessage> entry : consumerBeans.entrySet()) {
            ConsumerMessage message = entry.getValue();
            adapter.addTopic(message.subscribeTopic(), 2);
            consumerMessageMap.put(message.subscribeTopic(), message);
        }
    }

    @Override
    public Mono<Void> handleMessage(Message<?> message) throws MessagingException {
        if (ObjectUtil.isEmpty(message)) {
            return Mono.empty();
        }
        String topic = String.valueOf(message.getHeaders().get("mqtt_receivedTopic"));
        if (StrUtil.isBlank(topic)) {
            return Mono.empty();
        }
        ConsumerMessage consumerMessage = consumerMessageMap.get(topic);
        BaseMessage baseMessage = buildMessage(consumerMessage, message);
        if (ObjectUtil.isNull(baseMessage)) {
            log.warn("[handleMessage] MQTT解析原始数据失败，数据丢弃，topic:[{}],原始数据:[{}]", topic, message.getPayload());
            return Mono.empty();
        }
        return Mono.fromRunnable(() -> {
                    try {
                        consumerMessage.onMessage(topic, baseMessage);
                    } catch (Exception e) {
                        log.error("[handleMessage] Error processing message. Topic: {}, Payload: {}",
                                topic, message.getPayload(), e);
                        throw new RuntimeException("处理消息失败", e); // 传递异常以便后续处理
                    }
                })
                .subscribeOn(scheduler)
                .onErrorResume(e -> {
                    // 可在此添加重试逻辑或发送到死信队列
                    log.error("[handleMessage] 消息处理失败，已忽略. Topic: {}", topic, e);
                    return Mono.empty();
                })
                .then();
    }

     /**
     * 构建统一消息
     *
     * @param consumerMessage 消费者信息
     * @param message         mqtt统一消息
     * @return BaseMessage
     */
    private BaseMessage buildMessage(ConsumerMessage consumerMessage, Message<?> message) {
        try {
            boolean isJson = JSONUtil.isTypeJSON(JSONUtil.toJsonStr(message.getPayload()));
            if (!isJson) {
                // 不是json格式消息，丢弃
                log.warn("[buildMessage]不是json格式消息，丢弃:[{}]", JSONUtil.toJsonStr(message));
                return null;
            }
            BaseMessage baseMessage = JSONUtil.toBean(JSONUtil.toJsonStr(message.getPayload()), BaseMessage.class);
            if (ObjectUtil.isNull(baseMessage) || ObjectUtil.isNull(baseMessage.getPayload())) {
                // 内容为空，丢弃
                log.warn("[buildMessage]内容为空，丢弃:[{}]", JSONUtil.toJsonStr(message));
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
                    log.warn("[buildMessage]有三方标识，但是查不到用户信息，丢弃:[{}]", JSONUtil.toJsonStr(message));
                }else {
                    baseMessage.setUserInfo(userInfo.getUserInfo());
                    baseMessage.setExtension(userInfo.getExtension());
                }
            }
            return baseMessage;
        }catch (Exception e) {
            log.error("[buildMessage]构建消息失败:[{}]",e.getMessage(), e);
            return null;
        }
    }

}
