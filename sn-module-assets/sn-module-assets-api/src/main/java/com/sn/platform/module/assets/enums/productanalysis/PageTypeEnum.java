package com.sn.platform.module.assets.enums.productanalysis;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

@Getter
@AllArgsConstructor
public enum PageTypeEnum {
    PRODUCT_STATISTICS(1,"产品能耗统计"),
    PRODUCT_ANALYSIS(2,"产品能耗分析"),
    WORKMANSHIP_STATISTICS(3,"工艺能耗统计"),
    WORKMANSHIP_ANALYSIS(4,"工艺能耗分析");
    /**
     * 类型（1产品能耗统计 2产品能耗分析 3工艺能耗统计 4工艺能耗分析）
     */
    private final Integer value;
    private final String describe;

    public static PageTypeEnum valueOf(Integer value) {
        return firstMatch(page -> page.getValue().equals(value), values());
    }
}
