package com.sn.platform.module.risk.enums.riskinfo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 风险清单类型枚举类
 * @author LLD
 * @date 2023/11/6
 */
@Getter
@AllArgsConstructor
public enum RiskTypeEnum {

    /**
     * 风险清单类型枚举类
     */
    RISK_RANGE(1, "风险范围"),
    RISK_OBJECT(2, "风险对象"),
    RISK(3, "风险清单");

    private Integer key;

    private String value;
}
