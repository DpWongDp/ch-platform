package com.sn.platform.module.risk.util;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;

import java.time.LocalDateTime;

/**
 * @author laona
 * @since 2023/12/8
 */
public class LocalDateTimeUtils extends com.sn.platform.framework.common.util.date.LocalDateTimeUtils {
    
    /**
     * 通过统计类型获取统计时间格式化格式(java)
     * @param countType {@linkplain RCountDateTypeEnum 统计类型}
     * @return Java 时间格式化格式 yyyy-MM-dd HH:mm:ss
     */
    public static String getDateFormatByJavaType(RCountDateTypeEnum countType) {
        switch (countType) {
            case RECENTLY_7DAYS:
                return "MM-dd";
            case RECENTLY_30DAYS:
                return "yyyy-MM-dd";
            case RECENTLY_12MONTHS:
                return "yyyy-MM";
            default:
                break;
        }
        throw ServiceExceptionUtil.exception("统计类型错误!");
    }

    /**
     * 通过统计类型获取统计时间格式化格式(mysql)
     * @param countType {@linkplain RCountDateTypeEnum 统计类型}
     * @return mysql 时间格式化格式 %Y-%m-%d %H:%i:%s
     */
    public static String getDateFormatBySQLType(RCountDateTypeEnum countType) {
        switch (countType) {
            case RECENTLY_7DAYS:
                return "%m-%d";
            case RECENTLY_30DAYS:
                return "%Y-%m-%d";
            case RECENTLY_12MONTHS:
                return "%Y-%m";
            default:
                // return "yyyy-MM-dd";
                break;
        }
        throw ServiceExceptionUtil.exception("统计类型错误!");
    }

    /**
     * 通过统计类型获取指定时间的统计时间段
     * @param countType {@linkplain RCountDateTypeEnum 统计类型}
     * @return 统计时间段
     */
    public static LocalDateTime[] getTimeByType(RCountDateTypeEnum countType, LocalDateTime localDateTime) {
        switch (countType) {
            case HOUR:
                break;
            case DAY:
                return day(localDateTime);
            case LAST_DAY:
                return day(localDateTime.plusDays(-1));
            case WEEK:
                return currentWeek(localDateTime);
            case LAST_WEEK:
                return currentWeek(localDateTime.plusWeeks(-1));
            case MONTH:
                return currentMonth(localDateTime);
            case LAST_MONTH:
                return currentMonth(localDateTime.plusMonths(-1));
            case YEAR:
                return currentYear(localDateTime);
            case LAST_YEAR:
                return currentYear(localDateTime.plusYears(-1));
            case RECENTLY_7DAYS:
                return last7days(localDateTime);
            case RECENTLY_30DAYS:
                return last30days(localDateTime);
            case RECENTLY_12MONTHS:
                return last12months(localDateTime);
        }
        throw ServiceExceptionUtil.exception("统计类型错误!");
    }
    
    /**
     * 通过统计类型获取统计时间段
     * @param countType {@linkplain RCountDateTypeEnum 统计类型}
     * @return 统计时间段
     */
    public static LocalDateTime[] getTimeByType(RCountDateTypeEnum countType) {
        switch (countType) {
            case HOUR:
                break;
            case DAY:
                return today();
            case LAST_DAY:
                return yesterday();
            case WEEK:
                return thisWeek();
            case LAST_WEEK:
                return lastWeek();
            case MONTH:
                return thisMonth();
            case LAST_MONTH:
                return lastMonth();
            case YEAR:
                return thisYear();
            case LAST_YEAR:
                return lastYear();
            case RECENTLY_7DAYS:
                return last7days();
            case RECENTLY_30DAYS:
                return last30days();
            case RECENTLY_12MONTHS:
                return last12months();
        }
        throw ServiceExceptionUtil.exception("统计类型错误!");
    }
}
