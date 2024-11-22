package com.sn.platform.framework.es.enums;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * <h1>能源类型枚举</h1>
 *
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
    gas("气"),
    /**
     * 其它
     */
    other("其它");
    
    /**
     * 类型名称
     */
    private final String type;
    
    /**
     * 根据类型字符串获取对应枚举
     *
     * @param type 类型字符串
     * @return 对应枚举
     */
    public static EnergyTypeEnum ofType(String type) {
        return Arrays.stream(EnergyTypeEnum.values())
                .filter(v -> StrUtil.isNotEmpty(type) && Objects.equals(v.getId(), type))
                .findFirst()
                .orElse(EnergyTypeEnum.other);
    }
    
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
     * 数值类型， ordinal + 1
     */
    public Integer getCode() {
        return ordinal() + 1;
    }
    
    /**
     * 当前能源设备只有 水电气 三种
     */
    public Boolean isEnergyMeter() {
        return Stream.of(electric, water, gas).anyMatch(dm -> ObjectUtil.equal(this, dm));
    }
    
}
