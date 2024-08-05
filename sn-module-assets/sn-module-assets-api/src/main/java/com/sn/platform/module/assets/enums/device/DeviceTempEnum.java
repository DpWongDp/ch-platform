package com.sn.platform.module.assets.enums.device;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  设备物模型  产品物模型
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DeviceTempEnum {

    /**
     * property:属性,service:服务,event:事件
     */
    property("property"),
    service("service"),
    event("event");

    private final String value;

}
