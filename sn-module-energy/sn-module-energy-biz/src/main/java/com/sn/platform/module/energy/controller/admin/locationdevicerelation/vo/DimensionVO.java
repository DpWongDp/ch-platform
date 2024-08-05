package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 统一维度 VO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class DimensionVO implements Serializable {
    /**
     * 维度名称
     */
    private String dimension;
    /**
     * 数值
     */
    private BigDecimal value;
    
    public static DimensionVO ofDefaultDimensionVO() {
        return DimensionVO.of("", BigDecimal.ZERO);
    }
    
    public static DimensionVO of(String name, Long val) {
        return DimensionVO.of(name, BigDecimal.valueOf(val));
    }
    
    public static DimensionVO of(String name, Double val) {
        return DimensionVO.of(name, BigDecimal.valueOf(val));
    }
    
    public static DimensionVO of(String name, Integer val) {
        return DimensionVO.of(name, BigDecimal.valueOf(val));
    }
}