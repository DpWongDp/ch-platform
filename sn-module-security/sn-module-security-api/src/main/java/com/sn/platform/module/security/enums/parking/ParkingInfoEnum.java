package com.sn.platform.module.security.enums.parking;

import lombok.Getter;

/**
 * 停车场信息
 * @author LLD
 * @date 2025/1/14
 */
@Getter
public enum ParkingInfoEnum {

    /**
     * 从化停车场信息
     */
    IN("001", "国家版本馆室内"),
    OUT("02", "国家版本馆室外"),
    ;


    private String code;

    private String name;

    ParkingInfoEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
}
