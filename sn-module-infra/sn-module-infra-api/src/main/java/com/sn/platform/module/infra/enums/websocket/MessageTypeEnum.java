package com.sn.platform.module.infra.enums.websocket;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum MessageTypeEnum {

    DEVICE_SAND("point_room_device_send", "设备websocket发送"),

    DEVICE_RECEIVE("point_room_device_receive", "设备websocket接收");


    private final String value;

    private final String describe;

}
