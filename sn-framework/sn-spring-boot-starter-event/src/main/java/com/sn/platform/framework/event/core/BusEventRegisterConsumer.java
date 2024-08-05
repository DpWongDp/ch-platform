package com.sn.platform.framework.event.core;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/30 12:45
 */

import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.event.core.config.EventPostConstruct;
import com.sn.platform.framework.event.core.deal.impl.EventConcreteSubject;
import com.sn.platform.framework.event.core.enums.ServerTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * 告警事件
 */
@Component
@Slf4j
public class BusEventRegisterConsumer{


    @Bean
    public Consumer<String> busConsumer(){
        return message -> {
            EventMessage event = JSON.parseObject(message, EventMessage.class);
            EventConcreteSubject subject = EventPostConstruct.getEventConcreteSubject(ServerTypeEnum.SECURITY);
            subject.notifyObservers(event);
        };
    }
}
