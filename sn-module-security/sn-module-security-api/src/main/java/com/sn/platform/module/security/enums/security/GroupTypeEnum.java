package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.stream.Collectors;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * 流程通行状态
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum GroupTypeEnum {
    BLACKLIST("黑名单", 0),
    WHITELIST("白名单", 1);

    /**
     * 场景
     */
    private final String desc;

    private final Integer value;


    public static GroupTypeEnum valueOf(Integer value) {
        return firstMatch(sceneEnum -> sceneEnum.getValue().equals(value.toString()), values());
    }

    public static String[] getList() {
        return  Arrays.stream(values()).map(GroupTypeEnum::getValue).collect(Collectors.toList()).toArray(new String[values().length]);
    }
}
