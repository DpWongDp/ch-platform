package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.framework.mq.rocketmq.message.BaseMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/30 10:58
 */
@Slf4j
@Component
@RequiredArgsConstructor
@SuppressWarnings("all")
public class EventRegisterEventProducer  {

    private final String TOPIC = "eventRegisterEventProducer-out-0";
    private final StreamBridge streamBridge;

    public Boolean send(BaseMessage message) {
        return send(TOPIC, message);
    }

    protected Boolean send(String topic, BaseMessage message) {
        return streamBridge.send(topic, message);
    }

}
