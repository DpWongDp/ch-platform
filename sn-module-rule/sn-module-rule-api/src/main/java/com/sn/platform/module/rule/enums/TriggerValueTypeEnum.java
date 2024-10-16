package com.sn.platform.module.rule.enums;

/**
 * <h1>物模型上报值类型枚举类</h1>
 * @author laona
 * @since 2024-10-10
 */
public enum TriggerValueTypeEnum {
    
    
    bool,
    
    number
    ;
    
    public String getId() {
        return name();
    }
}
