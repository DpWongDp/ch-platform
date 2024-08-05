package com.sn.platform.module.risk.event.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>数据来源</h1>
 *
 * @author laona
 * @since 2023/11/9
 */
@Getter
@AllArgsConstructor
public enum RecordSourceTypeEnum {
    /**
     * 随手拍
     */
    CASUAL_PHOTO(1),
    /**
     * 隐患处理
     */
    VULNERABILITY_HANDING(2);

    private final Integer source;
}
