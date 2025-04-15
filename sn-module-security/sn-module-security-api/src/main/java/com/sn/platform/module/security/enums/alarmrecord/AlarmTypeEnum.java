package com.sn.platform.module.security.enums.alarmrecord;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 告警记录-告警类型枚举类
 * @date 2025/4/14
 */
@Getter
@AllArgsConstructor
public enum AlarmTypeEnum {

    security("安防告警"),
    energy("能源报警"),
    fault("故障告警"),
    deviceOffline("设备故障告警")
    ;

    private final String label;

    public Integer getCode(){return ordinal();}

}
