package com.sn.platform.module.assets.mqtt.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author ZhangHuaHui
 * @date 2023/11/29 15:46
 */
@Data
public class DeviceDataChangeVO {
    /**
     * 第三方唯一标识
     */
    private String deviceCode;
    /**
     * 属性
     */
    private List<Map<String,Object>> properties;

    /**
     * 事件
     */
    private List<Map<String,Object>> event;

    /**
     * 服务
     */
    private List<Map<String,Object>> service;
}
