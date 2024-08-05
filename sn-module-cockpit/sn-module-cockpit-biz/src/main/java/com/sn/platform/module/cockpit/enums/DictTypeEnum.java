package com.sn.platform.module.cockpit.enums;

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
    EVENT_TYPE("event_type");

    private final String value;

}
