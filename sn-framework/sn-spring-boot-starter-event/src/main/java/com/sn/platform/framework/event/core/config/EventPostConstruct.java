package com.sn.platform.framework.event.core.config;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/29 9:22
 */

import com.sn.platform.framework.event.core.deal.impl.EventConcreteSubject;
import com.sn.platform.framework.event.core.enums.ServerTypeEnum;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 */
@Component
public class EventPostConstruct implements BeanPostProcessor {

    private static final Map<ServerTypeEnum, EventConcreteSubject> SUBJECT_MAP = new ConcurrentHashMap<>(16);


    @PostConstruct
    void initBean(){
        EventPostConstruct.register(ServerTypeEnum.SECURITY, new EventConcreteSubject());
    }


    public static void register(ServerTypeEnum eventType, EventConcreteSubject bizHandler) {
        if (!SUBJECT_MAP.containsKey(eventType)) {
            SUBJECT_MAP.put(eventType, bizHandler);
        }
    }

    public static EventConcreteSubject getEventConcreteSubject(ServerTypeEnum eventType) {
        return SUBJECT_MAP.getOrDefault(eventType, null);
    }

}