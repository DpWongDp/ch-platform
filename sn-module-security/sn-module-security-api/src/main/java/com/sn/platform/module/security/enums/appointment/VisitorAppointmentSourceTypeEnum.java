package com.sn.platform.module.security.enums.appointment;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Description: 访客预约来源
 * @Author: wenyan
 * @Date: 2025/10/29 15:29
 */
@Getter
@AllArgsConstructor
public enum VisitorAppointmentSourceTypeEnum {

    THIRD_PARTY_MANUFACTURER(0, "第三方厂家"),
    SYSTEM_NEW(1, "系统新增")
    ;

    private final Integer code;

    private final String label;
}
