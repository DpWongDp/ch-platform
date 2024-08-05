package com.sn.platform.module.security.mq.consumer;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/29 9:22
 */

import com.sn.platform.framework.event.core.config.EventPostConstruct;
import com.sn.platform.framework.event.core.deal.EventObserver;
import com.sn.platform.framework.event.core.deal.impl.EventConcreteSubject;
import com.sn.platform.framework.event.core.enums.ServerTypeEnum;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

/**
 *
 */
@Component
public class EventInitPostConstruct implements BeanPostProcessor {

    @Value("${alarm.receive:false}")
    private boolean receive;
    @Override
    public Object postProcessAfterInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
        if(bean instanceof BizEventObserverDeal|| bean instanceof PresentEventObserverDeal){
            EventInitPostConstruct.register((EventObserver) bean, MessageTypeEnum.BIZ_MESSAGE);
        }
        if( bean instanceof AlarmEventObserverDeal && receive){
            EventInitPostConstruct.register((EventObserver) bean, MessageTypeEnum.EVENT_MESSAGE);
        }
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

    public static void register(EventObserver eventObserver, MessageTypeEnum messageTypeEnum) {
        EventConcreteSubject eventConcreteSubject = EventPostConstruct.getEventConcreteSubject(ServerTypeEnum.SECURITY);
        eventConcreteSubject.registerObserver(eventObserver, messageTypeEnum);
    }

}