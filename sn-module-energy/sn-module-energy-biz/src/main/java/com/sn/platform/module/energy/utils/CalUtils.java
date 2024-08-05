package com.sn.platform.module.energy.utils;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.module.energy.enums.DateIntervalEnum;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * <h1>计算工具类</h1>
 * 仅限能源使用，做成公共类需要抽取到 common 模块需要更加详尽的设计(通用性)
 * @author laona
 * @since 2024-05-22
 */
@SuppressWarnings("Duplicates")
public class CalUtils {
    
    /**
     * 100
     */
    public static final BigDecimal POSITIVE_HUNDRED = BigDecimal.valueOf(100);
    /**
     * -100
     */
    public static final BigDecimal NEGATIVE_HUNDRED = BigDecimal.valueOf(-100);
    
    /**
     * 计算比例(结果返回百分数)
     * @param val 分子
     * @param total 分母
     * @param scale 精确度
     * @return 比例(结果返回百分数)
     */
    public static BigDecimal calculateRate(BigDecimal val, BigDecimal total, Integer scale) {
        if (BigDecimal.ZERO.compareTo(total) == 0) {
            return BigDecimal.ZERO;
        }
        return val.multiply(POSITIVE_HUNDRED)
                .divide(total, scale, RoundingMode.HALF_EVEN);
    }
    
    /**
     * 同比计算（结果返回百分数）
     * (本期值−上期值) / 本期值 * 100%
     * @param last 上一周期数值
     * @param curr 当前周期数值
     * @param scale 返回小数位
     * @return 同比(百分数)
     */
    public static BigDecimal calculateYOY(BigDecimal last, BigDecimal curr, Integer scale) {
        if (BigDecimal.ZERO.compareTo(last) == 0 && BigDecimal.ZERO.compareTo(curr) == 0) {
            return BigDecimal.ZERO;
        }
        if (BigDecimal.ZERO.compareTo(last) == 0) {
            return POSITIVE_HUNDRED;
        }
        if (BigDecimal.ZERO.compareTo(curr) == 0) {
            return NEGATIVE_HUNDRED;
        }
        return curr.subtract(last)
                .multiply(POSITIVE_HUNDRED)
                .divide(curr, scale, RoundingMode.HALF_EVEN);
    }
    
    /**
     * 环比计算（结果返回百分数）
     * (本期值−上期值) / 上期值 * 100%
     * @param last 上一周期数值
     * @param curr 当前周期数值
     * @param scale 返回小数位
     * @return 环比(百分数)
     */
    public static BigDecimal calculateQOQ(BigDecimal last, BigDecimal curr, Integer scale) {
        if (BigDecimal.ZERO.compareTo(last) == 0 && BigDecimal.ZERO.compareTo(curr) == 0) {
            return BigDecimal.ZERO;
        }
        if (BigDecimal.ZERO.compareTo(last) == 0) {
            return POSITIVE_HUNDRED;
        }
        if (BigDecimal.ZERO.compareTo(curr) == 0) {
            return NEGATIVE_HUNDRED;
        }
        return curr.subtract(last)
                .multiply(POSITIVE_HUNDRED)
                .divide(last, scale, RoundingMode.HALF_EVEN);
    }
    
    /**
     * 获取时间间隔对应的枚举类
     * @return {@link DateIntervalEnum} 日期柱状图间隔常量
     */
    public static DateIntervalEnum getDateIntervalEnum(String interval) {
        return DateIntervalEnum.parse(interval);
    }
    
    /**
     * 将 {@linkplain  DateIntervalEnum 日期柱状图间隔常量} 转换成 {@linkplain DateHistogramInterval ES 时间间隔统计}
     *
     * @param dateInterval {@linkplain  DateIntervalEnum 日期柱状图间隔常量}
     * @return {@linkplain DateHistogramInterval ES 时间间隔统计}
     */
    public static DateHistogramInterval parse(DateIntervalEnum dateInterval) {
        return new DateHistogramInterval(dateInterval.getExpression());
    }
    
    /**
     * 获取 ES 时间间隔统计
     *
     * @return {@linkplain DateHistogramInterval ES 时间间隔统计}
     */
    public static DateHistogramInterval getDateHistogramInterval(String interval) {
        if (StrUtil.isBlank(interval)) {
            throw ServiceExceptionUtil.exception("参数[interval]不能为空");
        }
        return parse(DateIntervalEnum.parse(interval));
    }
    
}
