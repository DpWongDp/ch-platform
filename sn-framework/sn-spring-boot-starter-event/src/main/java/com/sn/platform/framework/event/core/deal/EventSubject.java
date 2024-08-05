package com.sn.platform.framework.event.core.deal;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/28 18:47
 */
public interface EventSubject {
    void registerObserver(EventObserver observer, MessageTypeEnum messageTypeEnum);
    void unregisterObserver(EventObserver observer);
    void notifyObservers(EventMessage eventMessage);
    void notifyEventObservers(EventSecurityMessage  eventMessage);
}
