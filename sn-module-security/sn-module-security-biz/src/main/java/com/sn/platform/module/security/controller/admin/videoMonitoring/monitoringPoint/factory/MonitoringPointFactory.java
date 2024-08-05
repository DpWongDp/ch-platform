package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.factory;

import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.service.MonitoringPointService;

import java.util.HashMap;
import java.util.Map;

/**
 * 监控点 工厂类
 * @author ZHH
 * @date 2023/7/29
 */

public class MonitoringPointFactory {

    private static Map<String, MonitoringPointService> MAP = new HashMap<>();

    public static void register(String code, MonitoringPointService monitoringPointService) {
        if (null != code) {
            MAP.put(code, monitoringPointService);
        }
    }

    public static MonitoringPointService create(String code) {
        return MAP.get(code);
    }


}
