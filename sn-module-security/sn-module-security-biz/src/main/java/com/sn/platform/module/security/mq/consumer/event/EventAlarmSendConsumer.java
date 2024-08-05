package com.sn.platform.module.security.mq.consumer.event;

import com.sn.platform.module.security.mq.message.event.EventAlarmSendMessage;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.function.Consumer;

/**
 * 针对 {@link EventAlarmSendConsumer} 的消费者
 */
@Component
@Slf4j
public class EventAlarmSendConsumer implements Consumer<EventAlarmSendMessage> {

    @Value("${dt.isDt:false}")
    private boolean isDt ;

    @Resource
    private AlarmEventService alarmEventService;

    @Override
    public void accept(EventAlarmSendMessage message) {
        if (isDt) {
            log.info("[accept][消息内容({})]", message);
            alarmEventService.updateBusiness(message);
            log.error("[新增低碳告警记录][消息内容({})]", message);
        }
    }

}
