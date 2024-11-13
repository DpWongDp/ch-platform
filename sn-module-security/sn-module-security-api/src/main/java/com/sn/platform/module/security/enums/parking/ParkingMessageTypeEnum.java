package com.sn.platform.module.security.enums.parking;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场消息类型枚举类
 * @date 2024/11/12
 */
@Getter
@AllArgsConstructor
public enum ParkingMessageTypeEnum {

    /**
     * 停车场信息上报
     */
    PARKING_INFO(0,"parking_info"),

    /**
     * 车辆通行记录上报
     */
    RECORD_INFO(1,"record_info")
    ;

    private final Integer code;

    private final String name;

}
