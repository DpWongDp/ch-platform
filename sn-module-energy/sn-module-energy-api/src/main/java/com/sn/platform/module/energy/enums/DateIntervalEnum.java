package com.sn.platform.module.energy.enums;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;

/**
 * <h1>日期柱状图间隔常量</h1>
 *
 * @author laona
 * @since 2024-05-21
 */
@Deprecated
@Getter
@AllArgsConstructor
public enum DateIntervalEnum {
    
    // SECOND("1s", "yyyy-MM-dd HH:mm:ss"),
    // MINUTE("1m", "yyyy-MM-dd HH:mm"),
    HOUR("1h", "yyyy-MM-dd HH"),
    DAY("1d", "yyyy-MM-dd"),
    // WEEK("1w", "yyyy-MM-dd"),
    MONTH("1M", "yyyy-MM"),
    // QUARTER("1q", "yyyy-MM-dd HH:mm:ss"),
    YEAR("1y", "yyyy"),
    
    ;
    
    /**
     * 表达式
     */
    final String expression;
    final String format;
    
    /**
     * 判断表达式是否存在(合理性校验)
     * @param expression 表达式
     * @return 存在 true
     */
    Boolean contains(String expression) {
        return Arrays.stream(DateIntervalEnum.values())
                .map(DateIntervalEnum::getExpression)
                .anyMatch(val -> StrUtil.equals(val, expression));
    }
    
    /**
     * 转换
     * @param expression 表达式
     */
    public static DateIntervalEnum parse(String expression) {
        return Arrays.stream(DateIntervalEnum.values())
                .filter(val -> StrUtil.equals(val.getExpression(), expression))
                .findAny()
                .orElseThrow(() -> ServiceExceptionUtil.exception("当前类型不存在"));
    }
    
    /**
     * 获取日期格式器
     */
    public DateTimeFormatter getFormatter() {
        return DateTimeFormatter.ofPattern(this.getFormat(), Locale.SIMPLIFIED_CHINESE)
                .withZone(ZoneId.of("Asia/Shanghai"));
    }

    /**
     * 获取自定义日期格式器
     */
    public static DateTimeFormatter getCustomFormatter(String format) {
        return DateTimeFormatter.ofPattern(format, Locale.SIMPLIFIED_CHINESE)
                .withZone(ZoneId.of("Asia/Shanghai"));
    }
    
    /**
     * 获取相邻上一个周期的时间
     * 适用于环比
     * @param expression 表达式
     * @param localDateTime 对应时间
     * @return 通过 plus() 扣除相应数值
     */
    public static LocalDateTime getPreviousTime(String expression, LocalDateTime localDateTime) {
        DateIntervalEnum intervalEnum = parse(expression);
        if (DateIntervalEnum.HOUR.equals(intervalEnum)) {
            return localDateTime.plusHours(-1);
        } else if (DateIntervalEnum.DAY.equals(intervalEnum)) {
            return localDateTime.plusDays(-1);
        } else if (DateIntervalEnum.MONTH.equals(intervalEnum)) {
            return localDateTime.plusDays(-1);
        } else if (DateIntervalEnum.YEAR.equals(intervalEnum)) {
            return localDateTime.plusDays(-1);
        }
        throw ServiceExceptionUtil.exception("非法表达式");
    }
    
    /**
     * 获取同时期上一个周期的时间
     * 适用于同比
     * @param localDateTime 对应时间
     * @return 一年前的时间
     */
    public static LocalDateTime getLastTime(LocalDateTime localDateTime) {
        return localDateTime.plusYears(-1);
    }
}
