package com.sn.platform.module.rule.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>物模型上报值类型枚举类</h1>
 * @author laona
 * @since 2024-10-10
 */
@Getter
@AllArgsConstructor
public enum TriggerValueTypeEnum {
    
    
    bool,
    
    number,

    string,
    ;
    
    public String getId() {
        return name();
    }
}
