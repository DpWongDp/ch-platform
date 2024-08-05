package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 字典类型
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DictTypeEnum {

    /**
     * 进出状态
     */
    IN_AND_OUT_TYPE("in_and_out_type"),
    /**
     * ai告警类型
     */
    ALARM_TYPE("alarm_type"),
    /**
     * ai告警宏观类型
     */
    ORDER_TYPE("order_type");

    private final String value;

}
