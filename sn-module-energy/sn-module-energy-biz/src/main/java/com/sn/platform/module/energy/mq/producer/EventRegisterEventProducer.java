package com.sn.platform.module.energy.mq.producer;

import com.sn.platform.framework.mq.rocketmq.core.bus.AbstractBusProducer;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.bus.event.RemoteApplicationEvent;
import org.springframework.stereotype.Component;

/**广播转发
 * @author lg
 * @description
 * @date 2024/05/25 10:58
 */
@Slf4j
@Component
public class EventRegisterEventProducer extends AbstractBusProducer {


    public EventRegisterEventProducer() {
    }

    @Override
    protected void publishEvent(RemoteApplicationEvent event) {
        super.publishEvent(event);
    }

    @Override
    protected String getBusId() {
        return super.getBusId();
    }

    public void eventRegisterEventSend(EventMessage event) {
        publishEvent(new EventMessage(this, getBusId(), allDestinationService(), event.getMessageId(), event.getThingId(), event.getMessageType(), event.getPayload(), event.getTypeCode(), event.getDeviceCode(), event.getType()));
    }

}
