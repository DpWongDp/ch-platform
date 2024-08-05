package com.sn.platform.module.risk.enums.assessments;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * <h1>评估方法类型枚举类</h1>
 * @author laona
 * @since 2024/4/11
 */
@AllArgsConstructor
@Getter
public enum AssessmentMethodScoreTypeEnum {
    
    possibility("可能性(L)"),
    frequencyOfExposure("暴露频率(E)"),
    severity("严重度(C)")
    ;
    
    private final String type;
    
    public static Boolean contains(String type) {
        return Arrays.stream(AssessmentMethodScoreTypeEnum.values())
                .anyMatch(e -> e.type.equals(type));
    }
    
    public static AssessmentMethodScoreTypeEnum of(String type) {
        return Arrays.stream(AssessmentMethodScoreTypeEnum.values())
                .filter(e -> e.getType().equals(type.trim()))
                .findAny()
                .orElse(null);
    }
}
