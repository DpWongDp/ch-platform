package com.sn.platform.module.risk.enums.inspectrecord;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>检查结果枚举类</h1>
 *
 * @author laona
 * @since 2023/12/7
 */
@Getter
@AllArgsConstructor
public enum InspectRecordResultEnum {
    /**
     * 检查不合格
     */
    UNQUALIFIED("检查不合格"),
    /**
     * 检查合格
     */
    QUALIFIED("检查合格"),
    ;
    
    private final String result;
}
