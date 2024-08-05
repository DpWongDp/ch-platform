package com.sn.platform.module.energy.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>能源-单价类型枚举类</h1>
 * @author laona
 * @since 2024-05-14
 */
@Getter
@AllArgsConstructor
public enum EnergyUnitPriceTypeEnum {
    /**
     * 电
     */
    electric,
    /**
     * 水
     */
    water,
    /**
     * 气
     */
    gas
    ;
    
    
    public String getId() {
        return name();
    }
    
    public Integer getType() {
        return ordinal() + 1;
    }
}
