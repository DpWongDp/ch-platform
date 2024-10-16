package com.sn.platform.module.rule.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * @author laona
 * @since 2024-09-29
 */
@Getter
@AllArgsConstructor
public enum RuleTypeEnum {
    
    /**
     * 产品
     */
    product,
    /**
     * 设备
     */
    device
    ;
    
    public String getId() {
        return name();
    }
    
    public static Boolean notContains(String type) {
        return !contains(type);
    }
    
    public static Boolean contains(String type) {
        return StrUtil.isNotBlank(type) && Arrays.stream(values())
                .map(RuleTypeEnum::getId)
                .anyMatch(id -> StrUtil.equals(id, type));
    }
}
