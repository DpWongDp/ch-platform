package com.sn.platform.module.rules.enums.rule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.lang.Nullable;

/**
 * <h1>规则引擎-告警级别</h1>
 * @author laona
 * @since 2024/3/26
 */
@Getter
@AllArgsConstructor
public enum RuleAlarmLevelEnum {
    /**
     * 通知
     */
    notify,
    /**
     * 一般
     */
    normal,
    /**
     * 严重
     */
    severity,
    /**
     * 紧急
     */
    urgency;
    
    /**
     * 判断是否为生成工单类型(一般、严重、紧急)
     * @param level RuleAlarmLevelEnum#name()
     */
    public static Boolean isOrderType(String level) {
        return normal.name().equalsIgnoreCase(level)
                || severity.name().equalsIgnoreCase(level)
                || urgency.name().equalsIgnoreCase(level);
    }
    
    @Nullable
    public static RuleAlarmLevelEnum of(String level) {
        for (RuleAlarmLevelEnum levelEnum : values()) {
            if (levelEnum.getId().equalsIgnoreCase(level)) {
                return levelEnum;
            }
        }
        return null;
    }
    
    public String getId() {
        return name();
    }
    
    @Override
    public String toString() {
        return name();
    }
}
