package com.sn.platform.module.assets.mq.producer;

import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

/**
 * 告警记录生产者
 * @author laona
 * @since 2024-10-11
 */
@Slf4j
@Component
public class MessageResultProducer<T> {

    final String BINDING_NAME = "messageResultProducer-out-0";
    @Resource
    private StreamBridge streamBridge;
    
    public Boolean send(T message) {
        // String payload = JSONUtil.toJsonStr(message);
        log.info("[MessageResultProducer] 结果转发: [{}]", JSONUtil.toJsonStr(message));
        return streamBridge.send(BINDING_NAME, message);
    }
}
