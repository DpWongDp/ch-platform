package com.sn.platform.module.assets.mq.consumer;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * <h1>MQTT 消息处理</h1>
 * @author laona
 * @since 2025/4/15
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MqttMessageConsumer implements Consumer<DeviceMessageEvent> {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public void accept(DeviceMessageEvent deviceMessageEvent) {
        try {
            // 获取设备ID或其他相关标识，用于日志记录
            String thingId = deviceMessageEvent.getMessage().getThingId();
            if (log.isDebugEnabled()) {
                log.debug("[MqttMessageConsumer] 接收到设备消息, thingId: {}, 消息内容: {}", thingId, JSONUtil.toJsonStr(deviceMessageEvent));
            }

            // 实现业务处理逻辑
            processDeviceMessage(deviceMessageEvent);

        } catch (Exception e) {
            log.error("[MqttMessageConsumer] 处理MQTT消息异常", e);
            // 考虑异常处理策略 - 记录、重试或死信队列
        }
    }

    private void processDeviceMessage(DeviceMessageEvent event) {
        // 套娃
        eventPublisher.publishEvent(event);
    }

}
