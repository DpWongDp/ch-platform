package com.sn.platform.module.energy.enums.metering;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 能源气类型枚举
 * @author LLD
 * @date 2024/5/27
 */
@Getter
@AllArgsConstructor
public enum EnergyTypeEnum {

    ELECTRICITY(1, "电", ""),
    WATER(2, "水", ""),
    GAS_TYPE_1(3, "二氧化碳", "CARBON_GAS_METER"),
    GAS_TYPE_2(4, "压缩空气", "COMPRESSED_GAS_METER"),
    GAS_TYPE_3(5, "氧气", "OXYGEN_GAS_METER"),
    GAS_TYPE_4(6, "天然气", "NATURAL_GAS_METER"),
    ;

    /**
     * 数值
     */
    private final Integer value;
    /**
     * 名称
     */
    private final String name;
    /**
     * 产品编码
     */
    private final String productCode;

}
