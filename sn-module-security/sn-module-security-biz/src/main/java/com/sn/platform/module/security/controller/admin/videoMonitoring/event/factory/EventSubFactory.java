package com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.EventSubscriptionService;

import java.util.HashMap;
import java.util.Map;

/**
 * 事件工厂
 * @author ZHH
 * @date 2023/8/1
 */


public class EventSubFactory {

    private static Map<String, EventSubscriptionService> MAP = new HashMap<>();


    public static void register(String code, EventSubscriptionService eventSubscriptionService) {
        if (null != code) {
            MAP.put(code, eventSubscriptionService);
        }
    }

    public static EventSubscriptionService create(String code) {
        return MAP.get(code);
    }




}
