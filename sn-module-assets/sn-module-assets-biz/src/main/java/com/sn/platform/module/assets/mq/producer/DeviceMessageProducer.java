package com.sn.platform.module.assets.mq.producer;

import com.sn.platform.framework.mq.rocketmq.core.bus.AbstractBusProducer;
import com.sn.platform.framework.mq.rocketmq.message.DeviceMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.bus.event.RemoteApplicationEvent;
import org.springframework.stereotype.Component;

/**
 * @author lg
 * @description
 * @date 2024/03/14 10:58
 */
@Slf4j
@Component
public class DeviceMessageProducer extends AbstractBusProducer {

    @Override
    protected void publishEvent(RemoteApplicationEvent event) {
        super.publishEvent(event);
    }

    @Override
    protected String getBusId() {
        return super.getBusId();
    }

    public void eventSendEvent(DeviceMessage event) {
        //广播
        this.publishEvent(new DeviceMessage(this, getBusId(), allDestinationService(),event.getMessageId(),
                event.getThingId(), event.getMessageType(), event.getPayload(), event.getTypeCode(),
                event.getDeviceCode(), event.getType()));

    }
}
