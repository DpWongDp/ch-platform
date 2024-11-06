package com.sn.platform.module.security.enums.alarmrecord;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 告警处理状态枚举类
 *
 * @author LLD
 * @date 2024/10/30
 */
@Getter
@AllArgsConstructor
public enum AlarmRecordStatusEnum {
    
    /**
     * 告警处理状态枚举类
     */
    unconfirmed("未确认"),
    
    confirmed("已确认"),
    ;
    
    private final String label;
    
    public Integer getCode() {
        return ordinal();
    }
}
