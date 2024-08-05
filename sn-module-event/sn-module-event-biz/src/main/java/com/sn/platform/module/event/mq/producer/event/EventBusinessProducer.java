package com.sn.platform.module.event.mq.producer.event;

import com.sn.platform.framework.mq.rocketmq.core.bus.AbstractBusProducer;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.mq.message.event.EventBusinessSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 *远程更新事件中心数据的 Producer
 */
@Slf4j
@Component
public class EventBusinessProducer extends AbstractBusProducer {

    @Resource
    private StreamBridge streamBridge;

    /**
     * 发送 {@link EventBusinessSendMessage} 消息
     */
    public void sendEventBusinessMessage(CenterOrderBusinessReqDTO centerOrderBusinessReqDTO) {
        EventBusinessSendMessage message = new EventBusinessSendMessage();
        BeanUtils.copyProperties( centerOrderBusinessReqDTO, message);
        streamBridge.send("eventBusinessSend-out-0", message);
    }

}
