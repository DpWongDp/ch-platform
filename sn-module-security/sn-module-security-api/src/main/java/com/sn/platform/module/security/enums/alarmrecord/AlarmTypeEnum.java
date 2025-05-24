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

    security(1,"安防报警"),
    energy(2,"能源报警"),
    fault(3,"故障报警"),
    offline(4,"离线报警")
    ;

    private final Integer code;

    private final String label;

}
