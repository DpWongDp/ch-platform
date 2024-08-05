package com.sn.platform.module.event.mq.consumer;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Slf4j
@Component
public class EventsEventConsumer implements Consumer<EventMessage> {

    @Override
    public void accept(EventMessage eventMessage) {
        log.info("收到事件消息: [{}]", JSONUtil.toJsonStr(eventMessage));
        System.out.println("1");
    }

}
