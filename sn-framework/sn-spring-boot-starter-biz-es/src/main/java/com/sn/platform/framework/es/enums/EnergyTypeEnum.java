package com.sn.platform.framework.es.enums;

import lombok.AllArgsConstructor;

import java.util.Arrays;

/**
 * <h1>能源类型枚举</h1>
 * @author laona
 * @since 2024-05-16
 */
@AllArgsConstructor
public enum EnergyTypeEnum {
    
    /**
     * 电
     */
    electric("电"),
    /**
     * 水
     */
    water("水"),
    /**
     * 气
     */
    gas("气")
    ;
    
    /**
     * 类型名称
     */
    private final String type;
    
    /**
     * 获取类型名称
     * <p>
     * 推荐使用 {@link com.sn.platform.framework.es.enums.EnergyTypeEnum#getId()} 作为标识符
     */
    @Deprecated
    public String getType() {
        return type;
    }
    
    /**
     * 获取枚举类名称
     */
    public String getId() {
        return name();
    }
    
    /**
     * 根据类型字符串获取对应枚举
     *
     * @param type 类型字符串
     * @return 对应枚举
     */
    public static EnergyTypeEnum ofType(String type) {
        return Arrays.stream(EnergyTypeEnum.values())
                .filter(v -> v.getType().equals(type))
                .findFirst()
                .orElse(EnergyTypeEnum.electric);
    }
    
}
