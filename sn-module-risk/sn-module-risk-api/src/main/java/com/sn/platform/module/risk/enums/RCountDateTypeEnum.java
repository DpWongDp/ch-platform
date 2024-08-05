package com.sn.platform.module.risk.enums;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.Getter;

/**
 * <h1>报表统计日期枚举类</h1>
 * @author laona
 * @since 2023/12/8
 */
@Getter
public enum RCountDateTypeEnum {
    
    HOUR("hour"),
    DAY("day"),
    LAST_DAY("last-day"),
    WEEK("week"),
    LAST_WEEK("last-week"),
    MONTH("month"),
    LAST_MONTH("last-month"),
    YEAR("year"),
    LAST_YEAR("last-year"),
    // 最近7天
    RECENTLY_7DAYS("recently-7days"),
    // 最近30天
    RECENTLY_30DAYS("recently-30days"),
    // 最近12个月
    RECENTLY_12MONTHS("recently-12months"),
    
    ;
    
    private final String type;
    
    RCountDateTypeEnum(String type) {
        this.type = type;
    }
    
    public static RCountDateTypeEnum of(String type) {
        for (RCountDateTypeEnum typeEnum : values()) {
            if (StrUtil.equals(typeEnum.getType(), type)) {
                return typeEnum;
            }
        }
        throw ServiceExceptionUtil.exception(String.format("不存在当前枚举类:%s", type));
    }
}
