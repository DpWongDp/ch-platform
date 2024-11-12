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

    /**
     * String 的type转Integer 并通过getType反向指向对应类型(由于ES和单价的表分别是String和Integer)
     */
    public static EnergyUnitPriceTypeEnum fromType(String type) {
        return switch (type) {
            case "1", "electric" -> electric;
            case "2", "water" -> water;
            case "3", "gas" -> gas;
            default -> null;
        };
    }
}
