package com.sn.platform.module.event.enums.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 事件类型 需与event_level字典同步
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum EventLevelEnum {

    SERIOUS(4, "严重"),
    URGENT(3, "紧急"),
    NOTICE(2,"通知"),
    COMMONLY(1, "一般");

    private final Integer value;
    private final String describe;

}
