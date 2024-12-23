package com.sn.platform.module.assets.mqtt.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @author ZhangHuaHui
 * @date 2023/11/29 15:46
 */
@Data
public class DeviceDataChangeVO implements Serializable {
    /**
     * 第三方唯一标识
     */
    private String thingId;
    /**
     * 属性
     */
    private Map<String,Object> properties;

    /**
     * 事件
     */
    private Map<String,Object> event;

    /**
     * 服务
     */
    private Map<String,Object> service;

    public static DeviceDataChangeVO of(
            String thingId,
            Map<String, Object> properties,
            Map<String, Object> event,
            Map<String, Object> service
    ) {
        DeviceDataChangeVO result = new DeviceDataChangeVO();
        result.setThingId(thingId);
        result.setProperties(properties);
        result.setEvent(event);
        result.setService(service);
        return result;
    }
}
