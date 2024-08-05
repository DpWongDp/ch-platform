package com.sn.platform.module.risk.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.cron.pattern.CronPatternUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.module.risk.enums.inspectplan.InspectPlanPeriodEnum;
import org.springframework.scheduling.support.CronExpression;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/**
 * <h1>自定义 Cron 工具类</h1>
 *
 * @author laona
 * @since 2023/11/7
 */
public class RiskCronUtil {
    
    /**
     * 列举指定日期之后（到开始日期第三年年底）内第一个匹配表达式的日期
     *
     * @param pattern       表达式
     * @param start         起始时间
     * @param isMatchSecond 是否匹配秒
     * @return 日期
     * @since 4.5.8
     */
    public static Date nextDateAfter(CronPattern pattern, Date start, boolean isMatchSecond) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
        calendar.setTime(start);
        calendar.add(Calendar.YEAR, 2);
        List<Date> matchedDates = CronPatternUtil.matchedDates(pattern,
                start.getTime(),
                calendar.getTimeInMillis(),
                1,
                isMatchSecond);
        if (CollUtil.isNotEmpty(matchedDates)) {
            return matchedDates.get(0);
        }
        throw ServiceExceptionUtil.exception("三年内没有匹配的日期");
    }
    
    /**
     * 获取 cron 表达式
     * 如果未支持的类型，会返回空值
     *
     * @param num         指定数值
     * @param periodEnum  周期类型 {@see InspectPlanPeriodEnum}
     * @param hour 时数
     * @param minute 分钟
     * @return cron 表达式
     */
    public static String getCron(Integer num, InspectPlanPeriodEnum periodEnum, Integer hour, Integer minute) {
        if (InspectPlanPeriodEnum.WEEK.equals(periodEnum)) {
            if (num < 1 || num > 7) {
                throw ServiceExceptionUtil.exception("指定数值范围: [1, 7]");
            }
            String cronExpressionStr = String.format("0 %s %s ? * %s", minute, hour, num);
            CronExpression.isValidExpression(cronExpressionStr);
            return cronExpressionStr;
        } else if (InspectPlanPeriodEnum.MONTH.equals(periodEnum)) {
            if (num < 1 || num > 31) {
                throw ServiceExceptionUtil.exception("指定数值范围: [1, 31]");
            }
            String cronExpressionStr = String.format("0 %s %s %s * ?", minute, hour, num);
            CronExpression.isValidExpression(cronExpressionStr);
            return cronExpressionStr;
        }
        return "";
    }
    
    
    /**
     * 获取 cron 表达式
     * 如果未支持的类型，会返回空值
     *
     * @param num         指定数值
     * @param periodEnum  周期类型 {@see InspectPlanPeriodEnum}
     * @param executeTime 执行时间
     * @return cron 表达式
     */
    @SuppressWarnings("unused")
    public static String getCron(Integer num, InspectPlanPeriodEnum periodEnum, LocalDateTime executeTime) {
        if (ObjectUtil.isNotNull(executeTime)) {
            int hour = executeTime.getHour();
            int minute = executeTime.getMinute();
            if (InspectPlanPeriodEnum.WEEK.equals(periodEnum)) {
                if (num < 1 || num > 7) {
                    throw ServiceExceptionUtil.exception("指定数值范围: [1, 7]");
                }
                String cronExpressionStr = String.format("0 %s %s ? * %s", minute, hour, num);
                CronExpression.isValidExpression(cronExpressionStr);
                return cronExpressionStr;
            } else if (InspectPlanPeriodEnum.MONTH.equals(periodEnum)) {
                if (num < 1 || num > 31) {
                    throw ServiceExceptionUtil.exception("指定数值范围: [1, 31]");
                }
                String cronExpressionStr = String.format("0 %s %s %s * ?", minute, hour, num);
                CronExpression.isValidExpression(cronExpressionStr);
                return cronExpressionStr;
            }
            return "";
        }
        return "";
    }
    
    /**
     * <h2>获取提前三天的 cron 表达式</h2>
     * 如果未支持的类型，会返回空值
     *
     * @param num         指定数值
     * @param periodEnum  周期类型 {@see InspectPlanPeriodEnum}
     * @param executeTime 执行时间
     * @return cron 表达式
     */
    public static String getBefore3DayCron(Integer num, InspectPlanPeriodEnum periodEnum, LocalDateTime executeTime) {
        if (ObjectUtil.isNotNull(executeTime)) {
            int hour = executeTime.getHour();
            int minute = executeTime.getMinute();
            if (InspectPlanPeriodEnum.WEEK.equals(periodEnum)) {
                if (num < 1 || num > 7) {
                    throw ServiceExceptionUtil.exception("指定数值范围: [1, 7]");
                }
                return getBefore3DayCronByWeek(num, hour, minute);
            } else if (InspectPlanPeriodEnum.MONTH.equals(periodEnum)) {
                if (num < 1 || num > 31) {
                    throw ServiceExceptionUtil.exception("指定数值范围: [1, 31]");
                }
                return getBefore3DayCronByMonth(num, hour, minute);
            }
            return "";
        }
        return getBefore3DayCron(num, periodEnum);
    }
    
    /**
     * <h2>获取提前三天的 cron 表达式</h2>
     * 如果未支持的类型，会返回空值
     *
     * @param num        指定数值
     * @param periodEnum 周期类型 {@see InspectPlanPeriodEnum}
     * @return cron 表达式
     */
    public static String getBefore3DayCron(Integer num, InspectPlanPeriodEnum periodEnum) {
        if (InspectPlanPeriodEnum.WEEK.equals(periodEnum)) {
            return getBefore3DayCronByWeek(num);
        } else if (InspectPlanPeriodEnum.MONTH.equals(periodEnum)) {
            return getBefore3DayCronByMonth(num);
        }
        return "";
    }
    
    
    /**
     * <h2>按照月生成 cron 表达式</h2>
     * 按照每个月 31 天计算
     *
     * @param num 当前天数在当月的天数,范围: [1, 31], 1=1号, 31=31号
     * @return cron 表达式
     */
    private static String getBefore3DayCronByMonth(int num) {
        num = (num + 31 - 3) % 31;
        String cronExpressionStr = String.format("0 0 9 %s * ?", num);
        CronExpression.isValidExpression(cronExpressionStr);
        return cronExpressionStr;
    }
    
    
    /**
     * <h2>按照月生成 cron 表达式</h2>
     * 按照每个月 31 天计算
     *
     * @param num 当前天数在当月的天数,范围: [1, 31], 1=1号, 31=31号
     * @return cron 表达式
     */
    private static String getBefore3DayCronByMonth(int num, Integer hour, Integer minute) {
        num = (num + 31 - 3) % 31;
        String cronExpressionStr = String.format("0 %s %s %s * ?", minute, hour, num);
        CronExpression.isValidExpression(cronExpressionStr);
        return cronExpressionStr;
    }
    
    /**
     * <h2>按照周生成 cron 表达式</h2>
     *
     * @param num 星期几,范围: [1, 7], 1=周一, 7=周天
     * @return cron 表达式
     */
    private static String getBefore3DayCronByWeek(int num) {
        // +8 -> 因为 cron 表达式中的日期是从 1=SUNDAY 星期天开启，范围: [1, 7],
        // -3 -> 提前三天生成
        num = (num + 7 - 3) % 7;
        String cronExpressionStr = String.format("0 0 9 ? * %s", num);
        CronExpression.isValidExpression(cronExpressionStr);
        return cronExpressionStr;
    }
    
    /**
     * <h2>按照周生成 cron 表达式</h2>
     *
     * @param num    星期几,范围: [1, 7], 1=周一, 7=周天
     * @param hour   小时 [0, 23]
     * @param minute 分钟 [0, 59]
     * @return cron 表达式
     */
    private static String getBefore3DayCronByWeek(int num, Integer hour, Integer minute) {
        // +8 -> 因为 cron 表达式中的日期是从 1=SUNDAY 星期天开启，范围: [1, 7],
        // -3 -> 提前三天生成
        num = (num + 7 - 3) % 7;
        String cronExpressionStr = String.format("0 %s %s ? * %s", minute, hour, num);
        CronExpression.isValidExpression(cronExpressionStr);
        return cronExpressionStr;
    }
}
