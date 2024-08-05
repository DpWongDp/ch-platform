package com.sn.platform.module.risk.event.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author LLD
 * @date 2024/1/31
 */
@Getter
@AllArgsConstructor
public enum RiskEventTypeEnum {

    /**
     * 风险评估
     */
    RISK("risk"),
    /**
     * 风险评估任务
     */
    RISK_TASK("risk_task"),
    /**
     * 风险评估报告
     */
    RISK_REPOST("risk_repost");

    private final String source;
}
