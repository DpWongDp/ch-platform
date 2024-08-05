package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * 流程通行状态
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum AlarmResultEnum {
    NO(0, "否"),

    YES(1, "是");

    /**
     * 场景
     */
    private final Integer value;
    /**
     * 场景名
     */
    private final String explain;


    public static AlarmResultEnum valueOf(Integer value) {
        return firstMatch(sceneEnum -> sceneEnum.getValue().equals(value), values());
    }

}
