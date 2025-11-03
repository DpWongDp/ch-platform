package com.sn.platform.framework.mqtt.message;

import cn.hutool.core.date.StopWatch;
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
import java.util.concurrent.RejectedExecutionException;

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
    //分组前缀
    private final String groupPrefix = "$share/assets/";

    public CustomReactiveMessageHandler(MqttPahoMessageDrivenChannelAdapter adapter) {
        this.adapter = adapter;
        this.scheduler = Schedulers.newBoundedElastic(
                Runtime.getRuntime().availableProcessors() * 2,
                1000,
                "mqtt-rxhandler",
                60,
                true
        );
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 初始化扫描订阅的topic
        Map<String, ConsumerMessage> consumerBeans = applicationContext.getBeansOfType(ConsumerMessage.class);
        for (Map.Entry<String, ConsumerMessage> entry : consumerBeans.entrySet()) {
            ConsumerMessage message = entry.getValue();
            // 需要保证消息抵达，所以将 qos 设置为 2
            int qos = Optional.of(message.getQoS()).orElse(0);
            adapter.addTopic(groupPrefix+message.subscribeTopic(), qos);

            consumerMessageMap.put(message.subscribeTopic().replaceAll(groupPrefix, ""), message);
            log.info("[CustomReactiveMessageHandler] 订阅MQTT主题: {}, QoS: {}", message.subscribeTopic(), qos);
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
            log.warn("[CustomReactiveMessageHandler] MQTT解析原始数据失败，数据丢弃，topic:[{}],原始数据:[{}]", topic, message.getPayload());
            return Mono.empty();
        }

        StopWatch stopwatch = new StopWatch();
        stopwatch.start();
        return Mono.fromRunnable(() -> {
                    try {
                        consumerMessage.onMessage(topic, baseMessage);

                        // 记录处理成功的日志和性能数据
                        if (log.isDebugEnabled()) {
                            stopwatch.stop();
                            log.debug("消息处理成功 - 主题: {}, 消息ID: {}, 处理时间: {}ms",
                                    topic, baseMessage.getMessageId(), stopwatch.getTotalTimeMillis());
                        }
                    } catch (Exception e) {
                        log.error("[CustomReactiveMessageHandler] 处理消息异常. 主题: {}, 消息ID: {}, 负载: {}",
                                topic, baseMessage.getMessageId(), baseMessage.getPayload(), e);
                        throw new RuntimeException("处理消息失败", e); // 传递异常以便后续处理
                    }
                })
                .subscribeOn(scheduler)
                .onErrorResume(e -> {
                    if (e instanceof RejectedExecutionException) {
                        log.warn("[CustomReactiveMessageHandler] 任务队列已满，消息丢弃: [{}]", topic);
                    }
                    // 可在此添加重试逻辑或发送到死信队列
                    log.error("[CustomReactiveMessageHandler] 消息处理失败，已忽略. Topic: {}", topic, e);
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
            String payload = message.getPayload().toString();
            if (!JSONUtil.isTypeJSON(payload)) {
                log.warn("[buildMessage] 非JSON格式消息，丢弃: {}", payload);
                return null;
            }

            BaseMessage baseMessage = JSONUtil.toBean(payload, BaseMessage.class);
            if (ObjectUtil.isNull(baseMessage) || ObjectUtil.isNull(baseMessage.getPayload())) {
                log.warn("[CustomReactiveMessageHandler] 消息内容为空，丢弃: {}", payload);
                return null;
            }

            // 设置消息ID，优先使用消息头ID
            baseMessage.setMessageId(Optional.ofNullable(message.getHeaders().getId())
                    .map(Object::toString)
                    .orElseGet(IdUtil::fastSimpleUUID));

            baseMessage.setTimestamp(System.currentTimeMillis());

            // 填充用户信息
            if (StrUtil.isNotBlank(baseMessage.getThingId())) {
                BaseMessage userInfo = consumerMessage.getUserInfo(baseMessage.getThingId());
             /*   if (ObjectUtil.isNull(userInfo)) {
                    log.warn("[CustomReactiveMessageHandler] 设备ID: {} 查询不到用户信息，消息将缺少用户上下文",
                            baseMessage.getThingId());
                } else {
                    baseMessage.setUserInfo(userInfo.getUserInfo());
                    baseMessage.setExtension(userInfo.getExtension());
                }*/
                if (ObjectUtil.isNotNull(userInfo)){
                    baseMessage.setUserInfo(userInfo.getUserInfo());
                    baseMessage.setExtension(userInfo.getExtension());
                }
            }

            return baseMessage;
        } catch (Exception e) {
            log.error("[CustomReactiveMessageHandler]构建消息失败:[{}]", e.getMessage(), e);
            return null;
        }
    }

}
