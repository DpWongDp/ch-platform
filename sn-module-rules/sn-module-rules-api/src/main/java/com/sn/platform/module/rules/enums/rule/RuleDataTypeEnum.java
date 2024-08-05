package com.sn.platform.module.rules.enums.rule;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>属性数据类型枚举类</h1>
 * 支持数值类型和布尔型
 * @author laona
 * @since 2024/1/10
 */
@Getter
@AllArgsConstructor
public enum RuleDataTypeEnum {
    
    number("数值类型"),
    bool("布尔型"),
    
    ;
    
    private final String alias;
    
    
    @Override
    public String toString() {
        return getAlias();
    }
}
