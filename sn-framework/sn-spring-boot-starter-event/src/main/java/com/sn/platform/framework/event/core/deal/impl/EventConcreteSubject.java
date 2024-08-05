package com.sn.platform.framework.event.core.deal.impl;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/28 18:49
 */

import com.sn.platform.framework.event.core.deal.EventObserver;
import com.sn.platform.framework.event.core.deal.EventSubject;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;

import java.util.HashMap;
import java.util.Map;

public class EventConcreteSubject implements EventSubject {
    private final Map<String, EventObserver> observers = new HashMap<>();

    private EventSecurityMessage eventSecurityMessage;

    private EventMessage eventMessage;

    public EventSecurityMessage getEventSecurityMessage() {
        return eventSecurityMessage;
    }

    public EventMessage getEventMessage() {
        return eventMessage;
    }

    public void setEventMessage(EventMessage eventMessage) {
        this.eventMessage = eventMessage;
    }

    public void setEventSecurityMessage(EventSecurityMessage eventSecurityMessage) {
        this.eventSecurityMessage = eventSecurityMessage;
    }

    @Override
    public void registerObserver(EventObserver observer, MessageTypeEnum messageTypeEnum) {
        observers.put(messageTypeEnum.getName(), observer);
    }

    @Override
    public void unregisterObserver(EventObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyEventObservers(EventSecurityMessage eventMessage) {
        if (eventMessage != null) {
            EventObserver eventObserver = observers.get(eventMessage.getMessageType().getName());
            if (eventObserver != null) {
                observers.get(eventMessage.getMessageType().getName()).onSecurityEvent(eventMessage);
            }
        }
    }

    @Override
    public void notifyObservers(EventMessage eventMessage) {
        if (eventMessage != null) {
            EventObserver eventObserver = observers.get(eventMessage.getMessageType().getName());
            if (eventObserver != null) {
                observers.get(eventMessage.getMessageType().getName()).onEvent(eventMessage);
            }
        }
    }

}