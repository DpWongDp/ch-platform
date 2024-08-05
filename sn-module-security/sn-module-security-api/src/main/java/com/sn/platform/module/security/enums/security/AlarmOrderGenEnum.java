package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * 是否生成工单
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum AlarmOrderGenEnum {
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


    public static AlarmOrderGenEnum valueOf(Integer value) {
        return firstMatch(sceneEnum -> sceneEnum.getValue().equals(value), values());
    }

}
