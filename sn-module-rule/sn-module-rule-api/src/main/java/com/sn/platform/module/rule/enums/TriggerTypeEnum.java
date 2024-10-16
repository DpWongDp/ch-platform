package com.sn.platform.module.rule.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 触发条件枚举类
 * @author laona
 * @since 2024-09-29
 */
@Getter
@AllArgsConstructor
public enum TriggerTypeEnum {
    
    /**
     * 满足所有
     */
    matchAll,
    /**
     * 满足任一
     */
    matchAny
    ;
    
    public String getId() {
        return name();
    }
    
    public static Boolean notContains(String type) {
        return !contains(type);
    }
    
    public static Boolean contains(String type) {
        return StrUtil.isNotBlank(type) && Arrays.stream(values())
                .map(TriggerTypeEnum::getId)
                .anyMatch(id -> StrUtil.equals(id, type));
    }
}
