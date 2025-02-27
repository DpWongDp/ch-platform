package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.module.security.api.alarm.message.DeviceStateMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

/**
 * <h1>设备状态告警生产者</h1>
 *
 * @author laona
 * @since 2025/2/27
 */
@Slf4j
@Component
public class DeviceStateAlarmProducer {

    private static final String binderName = "deviceStateAlarmProducer-out-0";
    @Resource
    private StreamBridge streamBridge;

    public Boolean send(DeviceStateMessage message) {
        return send(binderName, message);
    }

    protected Boolean send(String topic, DeviceStateMessage message) {
        return streamBridge.send(topic, message);
    }
}
