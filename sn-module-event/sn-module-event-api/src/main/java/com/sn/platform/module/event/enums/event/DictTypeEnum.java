package com.sn.platform.module.event.enums.event;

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
     * 事件完成状态
     */
    EVENT_STATUS("event_status"),
    /**
     * 事件统计类型
     */
    EVENT_COUNT_TYPE("event_count_type"),
    /**
     * 事件类型
     */
    EVENT_TYPE("event_type"),
    /**
     * 低碳时间类型
     */
    DTGC_EVENT_TYPE("dtgc_event_type"),
    /**
     * 安全生产ai告警类型
     */
    ALARM_TYPE("alarm_type"),
    /**
     * 安全生产ai告警等级
     */
    ALARM_LEVEL("alarm_level");

    private final String value;

}
