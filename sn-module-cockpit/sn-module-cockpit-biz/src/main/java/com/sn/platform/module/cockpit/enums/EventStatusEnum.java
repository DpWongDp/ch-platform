package com.sn.platform.module.cockpit.enums;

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
    FIN(2),
    DEALING(1),
    PENDING(0);

    private final Integer value;

}
