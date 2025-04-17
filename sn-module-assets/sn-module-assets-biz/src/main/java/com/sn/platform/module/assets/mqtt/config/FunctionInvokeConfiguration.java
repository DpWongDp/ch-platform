package com.sn.platform.module.assets.mqtt.config;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.mqtt.config.MqttProperties;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.ReactiveMessageHandler;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author laona
 * @since 2024/12/6
 */
@Slf4j
@Configuration
@Order(Integer.MAX_VALUE - 1)
public class FunctionInvokeConfiguration {

    public static Map<String, CompletableFuture<String>> FUNC_INVOKE_MAP = new ConcurrentHashMap<>();

    @Bean(name = "mqttInputChannel2")
    public MessageChannel mqttInputChannel2() {
        return new DirectChannel();
    }

    @Bean("inbound2")
    public MessageProducer inbound(MqttPahoClientFactory mqttPahoClientFactory,
                                   MqttProperties mqttProperties,
                                   MessageChannel mqttInputChannel2) {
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
    public ReactiveMessageHandler handler2(MessageProducer inbound2) {
        // 设置监听 topic
        ((MqttPahoMessageDrivenChannelAdapter) inbound2).addTopic(
                SubscribeTopicEnum.IOT_FUNCTION_INVOKE_REPLY_TOPIC.getSubscribeTopic(), 2);
        // 消息处理
        return message -> Mono.defer(() -> {
                    String response = (String) message.getPayload();
                    String topic = message.getHeaders().get("mqtt_receivedTopic", String.class);

                    if (!StrUtil.equals(SubscribeTopicEnum.IOT_FUNCTION_INVOKE_REPLY_TOPIC.getSubscribeTopic(), topic)) {
                        log.debug("[mqttInputChannel2] 不处理当前 topic: [{}]", topic);
                        return Mono.empty(); // 无需处理，返回空信号
                    }

                    return Mono.fromCallable(() -> {
                                DeviceControlRespMessageDTO controlRespMessageDTO = JSONUtil.toBean(response, DeviceControlRespMessageDTO.class);
                                if (controlRespMessageDTO == null) {
                                    throw ServiceExceptionUtil.exception("无法解析响应消息: " + response);
                                }
                                return controlRespMessageDTO;
                            })
                            .flatMap(controlMessage -> {
                                String messageId = controlMessage.getMessageId();
                                CompletableFuture<String> future = FUNC_INVOKE_MAP.remove(messageId);

                                if (future != null) {
                                    log.info("收到设备功能调用响应: messageId={}, success={}",
                                            messageId, controlMessage.getSuccess());
                                    future.complete(response);
                                } else {
                                    log.debug("找不到对应的请求: messageId={}", messageId);
                                }
                                // 成功处理，返回空信号
                                return Mono.empty();
                            })
                            .onErrorResume(e -> {
                                log.error("处理设备功能调用响应失败: {}", e.getMessage(), e);
                                // 可以在此处添加消息重试或者告警逻辑
                                return Mono.empty(); // 错误处理后继续处理下一条消息
                            });

                    // try {
                    //     DeviceControlRespMessageDTO controlMessage = JSONUtil.toBean(response, DeviceControlRespMessageDTO.class);
                    //     if (controlMessage != null) {
                    //         String messageId = controlMessage.getMessageId();
                    //         CompletableFuture<String> future = FUNC_INVOKE_MAP.remove(messageId);
                    //
                    //         if (future != null) {
                    //             log.debug("[mqttInputChannel2] 正常返回了: messageId: [{}], response: [{}]", messageId, response);
                    //             future.complete(response);
                    //             // 转换为 Mono<Void>
                    //             return Mono.fromFuture(future).then();
                    //         } else {
                    //             log.debug("[mqttInputChannel2] 不存在当前缓存值，messageId: [{}]", messageId);
                    //             return Mono.empty();
                    //         }
                    //     } else {
                    //         log.debug("[mqttInputChannel2] 反序列化成 DeviceControlMessage 失败, 原对象: [{}]", response);
                    //         return Mono.empty();
                    //     }
                    // } catch (Exception e) {
                    //     log.error("[mqttInputChannel2] 处理消息异常: [{}]", e.getMessage(), e);
                    //     return Mono.error(e); // 返回异常信号
                    // }
                })
                .then();
    }
}
