package com.sn.platform.module.event.enums.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 事件状态（已处理，处理中，待处理）
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum EventStatusEnum {

    /**
     * 事件完成状态
     */
    FIN(2, "已处理"),
    DEALING(1,"处理中"),
    PENDING(0, "待处理");

    private final Integer value;
    private final String describe;

}
