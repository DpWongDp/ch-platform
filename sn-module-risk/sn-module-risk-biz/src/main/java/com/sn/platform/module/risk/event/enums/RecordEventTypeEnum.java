package com.sn.platform.module.risk.event.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>记录事件类型枚举类</h1>
 * @author laona
 * @since 2023/11/9
 */
@Getter
@AllArgsConstructor
public enum RecordEventTypeEnum {

    CREATE,
    UPDATE,
    DELETE,
    QUERY
}
