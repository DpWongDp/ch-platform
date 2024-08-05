package com.sn.platform.module.event.enums.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 事件统计接口类型
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum EventCountTypeEnum {

    /**
     * 事件统计接口类型
     */
    EVENT_PROCESSING_STATUS(1),
    EVENT_ANALYSIS(2),
    EVENT_TRENDS(3);

    private final Integer value;

}
