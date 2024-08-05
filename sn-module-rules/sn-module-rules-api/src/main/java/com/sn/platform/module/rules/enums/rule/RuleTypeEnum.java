package com.sn.platform.module.rules.enums.rule;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>告警规则类型</h1>
 * @author laona
 * @since 2024/1/10
 */
@Getter
@AllArgsConstructor
public enum RuleTypeEnum {
    /**
     * 设备
     */
    device,
    /**
     * 事件
     */
    event,
    ;
    
    @Override
    public String toString() {
        return name();
    }
}
