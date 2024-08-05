package com.sn.platform.module.security.mq.producer.bim;

import com.sn.platform.framework.mq.rocketmq.core.bus.AbstractBusProducer;
import com.sn.platform.module.security.mq.message.bim.BimSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;

/**
 * bim 短信相关消息的 Producer
 */
@Slf4j
@Component
public class BimProducer extends AbstractBusProducer {

    @Resource
    private StreamBridge streamBridge;

    /**
     * 发送 {@link BimSendMessage} 消息
     * @param indexCode
     * @param status
     * @param alarmLevel
     * @param description
     * @param eventId
     * @param alarmTime
     */
    public void sendBimSendMessage(String indexCode, Integer status, Integer alarmLevel,  String description,  String eventId,  LocalDateTime alarmTime) {
        BimSendMessage message = new BimSendMessage();
        message.setIndexCode(indexCode).setStatus(status).setAlarmLevel(alarmLevel).setDescription(description).setEventId(eventId).setAlarmTime(alarmTime);
        streamBridge.send("bimSend-out-0", message);
    }

}
