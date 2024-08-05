package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>BIM 维度 VO</h1>
 * @author laona
 * @since 2024/1/16
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor(staticName = "of")
public class BimDimensionVO implements Serializable {
    /**
     * 维度名称
     */
    private String name;
    /**
     * 值
     */
    private BigDecimal value;
    /**
     * 单位
     */
    private String unit;
    
    public static BimDimensionVO defaultBimDimensionVO() {
        return BimDimensionVO.of(StrUtil.EMPTY, BigDecimal.ZERO, StrUtil.EMPTY);
    }
}
