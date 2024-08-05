package com.sn.platform.module.security.mq.producer.event;

import com.sn.platform.framework.mq.rocketmq.core.bus.AbstractBusProducer;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.security.api.security.dto.EventAlarmBusinessCreateDTO;
import com.sn.platform.module.security.mq.message.event.EventAlarmSendMessage;
import com.sn.platform.module.security.mq.message.event.EventSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * bim 短信相关消息的 Producer
 */
@Slf4j
@Component
public class EventProducer extends AbstractBusProducer {

    @Resource
    private StreamBridge streamBridge;

    /**
     * 发送 {@link EventSendMessage} 消息
     */
    public void sendEventSendMessage(CenterOrderBusinessReqDTO centerOrderBusinessReqDTO) {
        EventSendMessage message = new EventSendMessage();
        message.setStatus(centerOrderBusinessReqDTO.getStatus()).setEventType(centerOrderBusinessReqDTO.getEventType()).setBusinessKey(centerOrderBusinessReqDTO.getBusinessKey()).setDeviceCode(centerOrderBusinessReqDTO.getDeviceCode()).setDeviceId(centerOrderBusinessReqDTO.getDeviceId());
        streamBridge.send("eventSend-out-0", message);
    }

    public void sendEventBusinessMessage(EventAlarmBusinessCreateDTO dto) {

        EventAlarmSendMessage message = new EventAlarmSendMessage();
        BeanUtils.copyProperties(dto, message);
        streamBridge.send("eventAlarmSend-out-0", message);
    }
}
