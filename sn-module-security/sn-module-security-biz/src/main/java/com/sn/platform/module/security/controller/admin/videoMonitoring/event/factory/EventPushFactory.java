package com.sn.platform.module.security.controller.admin.videoMonitoring.event.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.event.service.EventPushService;

import java.util.HashMap;
import java.util.Map;

/**
 * 事件工厂
 * @author ZHH
 * @date 2023/8/1
 */


public class EventPushFactory {


    private static Map<String, EventPushService> MAP = new HashMap<>();


    public static void register(String code, EventPushService eventPushService) {
        if (null != code) {
            MAP.put(code, eventPushService);
        }
    }

    public static EventPushService create(String code) {
        return MAP.get(code);
    }

}
