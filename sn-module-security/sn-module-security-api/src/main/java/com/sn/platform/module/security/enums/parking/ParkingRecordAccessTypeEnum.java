package com.sn.platform.module.security.enums.parking;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 过车记录-进出类型枚举类
 * @date 2024/11/13
 */
@Getter
@AllArgsConstructor
public enum ParkingRecordAccessTypeEnum {

    /**
     * 过车记录-进出类型枚举类
     */
    EXIT(0, "出"),

    ENTER(1, "进");

    private Integer code;

    private String name;
}
