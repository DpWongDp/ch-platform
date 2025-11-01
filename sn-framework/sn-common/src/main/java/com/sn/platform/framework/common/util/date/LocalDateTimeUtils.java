package com.sn.platform.framework.common.util.date;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.date.Week;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;

import java.time.*;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 时间工具类，用于 {@link LocalDateTime}
 *
 * @author 芋道源码
 */
public class LocalDateTimeUtils {

    /**
     * ZoneId
     */
    public static ZoneId zoneId = ZoneId.of("Asia/Shanghai");

    /**
     * 空的 LocalDateTime 对象，主要用于 DB 唯一索引的默认值
     */
    public static LocalDateTime EMPTY = buildTime(1970, 1, 1);

    /**
     * 解析时间
     *
     * 相比 {@link LocalDateTimeUtil#parse(CharSequence)} 方法来说，会尽量去解析，直到成功
     *
     * @param time 时间
     * @return 时间字符串
     */
    public static LocalDateTime parse(String time) {
        try {
            return LocalDateTimeUtil.parse(time, DatePattern.NORM_DATE_PATTERN);
        } catch (DateTimeParseException e) {
            return LocalDateTimeUtil.parse(time);
        }
    }

    public static LocalDateTime addTime(Duration duration) {
        return LocalDateTime.now().plus(duration);
    }

    public static LocalDateTime minusTime(Duration duration) {
        return LocalDateTime.now().minus(duration);
    }

    public static boolean beforeNow(LocalDateTime date) {
        return date.isBefore(LocalDateTime.now());
    }

    public static boolean afterNow(LocalDateTime date) {
        return date.isAfter(LocalDateTime.now());
    }

    /**
     * 创建指定时间
     *
     * @param year  年
     * @param mouth 月
     * @param day   日
     * @return 指定时间
     */
    public static LocalDateTime buildTime(int year, int mouth, int day) {
        return LocalDateTime.of(year, mouth, day, 0, 0, 0);
    }

    public static LocalDateTime[] buildBetweenTime(int year1, int mouth1, int day1,
                                                   int year2, int mouth2, int day2) {
        return new LocalDateTime[]{buildTime(year1, mouth1, day1), buildTime(year2, mouth2, day2)};
    }

    /**
     * 判指定断时间，是否在该时间范围内
     *
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param time 指定时间
     * @return 是否
     */
    public static boolean isBetween(LocalDateTime startTime, LocalDateTime endTime, String time) {
        if (startTime == null || endTime == null || time == null) {
            return false;
        }
        return LocalDateTimeUtil.isIn(parse(time), startTime, endTime);
    }

    /**
     * 判断当前时间是否在该时间范围内
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 是否
     */
    public static boolean isBetween(LocalDateTime startTime, LocalDateTime endTime) {
        if (startTime == null || endTime == null) {
            return false;
        }
        return LocalDateTimeUtil.isIn(LocalDateTime.now(), startTime, endTime);
    }

    /**
     * 判断当前时间是否在该时间范围内
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 是否
     */
    public static boolean isBetween(String startTime, String endTime) {
        if (startTime == null || endTime == null) {
            return false;
        }
        LocalDate nowDate = LocalDate.now();
        return LocalDateTimeUtil.isIn(LocalDateTime.now(),
                LocalDateTime.of(nowDate, LocalTime.parse(startTime)),
                LocalDateTime.of(nowDate, LocalTime.parse(endTime)));
    }

    /**
     * 判断时间段是否重叠
     *
     * @param startTime1 开始 time1
     * @param endTime1   结束 time1
     * @param startTime2 开始 time2
     * @param endTime2   结束 time2
     * @return 重叠：true 不重叠：false
     */
    public static boolean isOverlap(LocalTime startTime1, LocalTime endTime1, LocalTime startTime2, LocalTime endTime2) {
        LocalDate nowDate = LocalDate.now();
        return LocalDateTimeUtil.isOverlap(LocalDateTime.of(nowDate, startTime1), LocalDateTime.of(nowDate, endTime1),
                LocalDateTime.of(nowDate, startTime2), LocalDateTime.of(nowDate, endTime2));
    }

    /**
     * 获取指定日期所在的月份的开始时间
     * 例如：2023-09-30 00:00:00,000
     *
     * @param date 日期
     * @return 月份的开始时间
     */
    public static LocalDateTime beginOfMonth(LocalDateTime date) {
        return date.with(TemporalAdjusters.firstDayOfMonth()).with(LocalTime.MIN);
    }

    /**
     * 获取指定日期所在的月份的最后时间
     * 例如：2023-09-30 23:59:59,999
     *
     * @param date 日期
     * @return 月份的结束时间
     */
    public static LocalDateTime endOfMonth(LocalDateTime date) {
        return date.with(TemporalAdjusters.lastDayOfMonth()).with(LocalTime.MAX);
    }

    /**
     * 获得指定日期所在季度
     *
     * @param date 日期
     * @return 所在季度
     */
    public static int getQuarterOfYear(LocalDateTime date) {
        return (date.getMonthValue() - 1) / 3 + 1;
    }

    /**
     * 获取指定日期到现在过了几天，如果指定日期在当前日期之后，获取结果为负
     *
     * @param dateTime 日期
     * @return 相差天数
     */
    public static Long between(LocalDateTime dateTime) {
        return LocalDateTimeUtil.between(dateTime, LocalDateTime.now(), ChronoUnit.DAYS);
    }

    /**
     * 获取今天的开始时间
     *
     * @return 今天
     */
    public static LocalDateTime getToday() {
        return LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
    }

    /**
     * 获取昨天的开始时间
     *
     * @return 昨天
     */
    public static LocalDateTime getYesterday() {
        return LocalDateTimeUtil.beginOfDay(LocalDateTime.now().minusDays(1));
    }

    /**
     * 获取本月的开始时间
     *
     * @return 本月
     */
    public static LocalDateTime getMonth() {
        return beginOfMonth(LocalDateTime.now());
    }

    /**
     * 获取本年的开始时间
     *
     * @return 本年
     */
    public static LocalDateTime getYear() {
        return LocalDateTime.now().with(TemporalAdjusters.firstDayOfYear()).with(LocalTime.MIN);
    }
    
    public static List<LocalDateTime[]> getDateRangeList(LocalDateTime startTime, LocalDateTime endTime, DateIntervalEnum interval) {
        return getDateRangeList(startTime, endTime, interval.getInterval());
    }
    
    public static List<LocalDateTime[]> getDateRangeList(LocalDateTime startTime,
                                                         LocalDateTime endTime,
                                                         Integer interval) {
        // 1.1 找到枚举
        DateIntervalEnum intervalEnum = DateIntervalEnum.valueOf(interval);
        Assert.notNull(intervalEnum, "interval({}} 找不到对应的枚举", interval);
        // 1.2 将时间对齐
        if (!DateIntervalEnum.HOUR.equals(intervalEnum)) {
            startTime = LocalDateTimeUtil.beginOfDay(startTime).truncatedTo(ChronoUnit.SECONDS);
            endTime = LocalDateTimeUtil.endOfDay(endTime).truncatedTo(ChronoUnit.SECONDS);
        }

        // 2. 循环，生成时间范围
        List<LocalDateTime[]> timeRanges = new ArrayList<>();
        switch (intervalEnum) {
            case HOUR:
                while (startTime.isBefore(endTime)) {
                    timeRanges.add(new LocalDateTime[]{
                            startTime.truncatedTo(ChronoUnit.SECONDS),
                            startTime.plusHours(1).minusNanos(1).truncatedTo(ChronoUnit.SECONDS)
                    });
                    startTime = startTime.plusHours(1);
                }
                break;
            case DAY:
                while (startTime.isBefore(endTime)) {
                    timeRanges.add(new LocalDateTime[]{
                            startTime.truncatedTo(ChronoUnit.SECONDS),
                            startTime.plusDays(1).minusNanos(1).truncatedTo(ChronoUnit.SECONDS)
                    });
                    startTime = startTime.plusDays(1);
                }
                break;
            case WEEK:
                while (startTime.isBefore(endTime)) {
                    LocalDateTime endOfWeek = startTime.with(DayOfWeek.SUNDAY).plusDays(1).minusNanos(1);
                    timeRanges.add(new LocalDateTime[]{
                            startTime.truncatedTo(ChronoUnit.SECONDS),
                            endOfWeek.truncatedTo(ChronoUnit.SECONDS)
                    });
                    startTime = endOfWeek.plusNanos(1);
                }
                break;
            case MONTH:
                while (startTime.isBefore(endTime)) {
                    LocalDateTime endOfMonth = startTime.with(TemporalAdjusters.lastDayOfMonth()).plusDays(1).minusNanos(1);
                    timeRanges.add(new LocalDateTime[]{
                            startTime.truncatedTo(ChronoUnit.SECONDS),
                            endOfMonth.truncatedTo(ChronoUnit.SECONDS)
                    });
                    startTime = endOfMonth.plusNanos(1);
                }
                break;
            case QUARTER:
                while (startTime.isBefore(endTime)) {
                    int quarterOfYear = getQuarterOfYear(startTime);
                    LocalDateTime quarterEnd = quarterOfYear == 4
                            ? startTime.with(TemporalAdjusters.lastDayOfYear()).plusDays(1).minusNanos(1)
                            : startTime.withMonth(quarterOfYear * 3 + 1).withDayOfMonth(1).minusNanos(1);
                    timeRanges.add(new LocalDateTime[]{
                            startTime.truncatedTo(ChronoUnit.SECONDS),
                            quarterEnd.truncatedTo(ChronoUnit.SECONDS)
                    });
                    startTime = quarterEnd.plusNanos(1);
                }
                break;
            case YEAR:
                while (startTime.isBefore(endTime)) {
                    LocalDateTime endOfYear = startTime.with(TemporalAdjusters.lastDayOfYear()).plusDays(1).minusNanos(1);
                    timeRanges.add(new LocalDateTime[]{startTime, endOfYear});
                    startTime = endOfYear.plusNanos(1);
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid interval: " + interval);
        }
        // 3. 兜底，最后一个时间，需要保持在 endTime 之前
        LocalDateTime[] lastTimeRange = CollUtil.getLast(timeRanges);
        if (lastTimeRange != null) {
            lastTimeRange[1] = endTime;
        }
        return timeRanges;
    }

    /**
     * 格式化时间范围
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param interval  时间间隔
     * @return 时间范围
     */
    public static String formatDateRange(LocalDateTime startTime, LocalDateTime endTime, Integer interval) {
        // 1. 找到枚举
        DateIntervalEnum intervalEnum = DateIntervalEnum.valueOf(interval);
        Assert.notNull(intervalEnum, "interval({}} 找不到对应的枚举", interval);

        // 2. 循环，生成时间范围
        switch (intervalEnum) {
            case DAY:
                return LocalDateTimeUtil.format(startTime, DatePattern.NORM_DATE_PATTERN);
            case WEEK:
                return LocalDateTimeUtil.format(startTime, DatePattern.NORM_DATE_PATTERN)
                        + StrUtil.format("(第 {} 周)", LocalDateTimeUtil.weekOfYear(startTime));
            case MONTH:
                return LocalDateTimeUtil.format(startTime, DatePattern.NORM_MONTH_PATTERN);
            case QUARTER:
                return StrUtil.format("{}-Q{}", startTime.getYear(), getQuarterOfYear(startTime));
            case YEAR:
                return LocalDateTimeUtil.format(startTime, DatePattern.NORM_YEAR_PATTERN);
            default:
                throw new IllegalArgumentException("Invalid interval: " + interval);
        }
    }


    /**
     * 当前时间(带时区，Asia/Shanghai)
     */
    public static LocalDateTime now() {
        return LocalDateTime.now(zoneId);
    }


    /**
     * 检查时间重叠 不包含日期
     *
     * @param startTime1 需要校验的开始时间
     * @param endTime1   需要校验的结束时间
     * @param startTime2 校验所需的开始时间
     * @param endTime2   校验所需的结束时间
     * @return 是否重叠
     */
    // TODO @puhui999：LocalDateTimeUtil.isOverlap() 是不是可以满足呀？
    public static boolean checkTimeOverlap(LocalTime startTime1, LocalTime endTime1, LocalTime startTime2, LocalTime endTime2) {
        // 判断时间是否重叠
        // 开始时间在已配置时段的结束时间之前 且 结束时间在已配置时段的开始时间之后 []
        return startTime1.isBefore(endTime2) && endTime1.isAfter(startTime2)
                // 开始时间在已配置时段的开始时间之前 且 结束时间在已配置时段的开始时间之后 (] 或 ()
                || startTime1.isBefore(startTime2) && endTime1.isAfter(startTime2)
                // 开始时间在已配置时段的结束时间之前 且 结束时间在已配值时段的结束时间之后 [) 或 ()
                || startTime1.isBefore(endTime2) && endTime1.isAfter(endTime2);
    }

    public static LocalDateTime[] last7days(LocalDateTime localDateTime) {
        LocalDateTime[] today = day(localDateTime);
        return getLocalDateTime(today[0].plusDays(-6), today[1]);
    }

    public static LocalDateTime[] this7days() {
        LocalDateTime[] today = today();
        return getLocalDateTime(today[0], today[1].plusDays(6));
    }

    public static LocalDateTime[] last7days() {
        LocalDateTime[] today = today();
        return getLocalDateTime(today[0].plusDays(-6), today[1]);
    }

    public static LocalDateTime[] lastWeek() {
        LocalDateTime[] currentWeek = currentWeek(LocalDateTimeUtil.now());
        return getLocalDateTime(currentWeek[0].plusDays(-6), currentWeek[1].plusDays(-6));
    }

    public static LocalDateTime[] thisWeek() {
        LocalDateTime[] currentWeek = currentWeek(LocalDateTimeUtil.now());
        return getLocalDateTime(currentWeek[0], currentWeek[1]);
    }

    public static LocalDateTime[] last30days(LocalDateTime localDateTime) {
        LocalDateTime[] today = day(localDateTime);
        return getLocalDateTime(today[0].plusDays(-30), today[1]);
    }

    public static LocalDateTime[] last30days() {
        LocalDateTime[] today = today();
        return getLocalDateTime(today[0].plusDays(-30), today[1]);
    }

    public static LocalDateTime[] lastMonth() {
        LocalDateTime[] currentMonth = currentMonth(LocalDateTime.now());
        LocalDateTime startOfPreviousMonth = currentMonth[0].plusMonths(-1);
        return getLocalDateTime(startOfPreviousMonth, startOfPreviousMonth.with(TemporalAdjusters.lastDayOfMonth()));
    }

    public static LocalDateTime[] thisMonth() {
        LocalDateTime[] currentMonth = currentMonth(LocalDateTime.now());
        return getLocalDateTime(currentMonth[0], currentMonth[1]);
    }

    public static LocalDateTime[] last12months(LocalDateTime localDateTime) {
        LocalDateTime[] currentMonth = currentMonth(localDateTime);
        return getLocalDateTime(
                LocalDateTimeUtil.beginOfDay(currentMonth[0].plusMonths(-11).with(TemporalAdjusters.firstDayOfMonth())),
                currentMonth[1]
        );
    }

    public static LocalDateTime[] last12months() {
        return last12months(LocalDateTimeUtil.now());
    }

    public static LocalDateTime[] lastYear() {
        LocalDateTime[] currentYear = currentYear(LocalDateTime.now());
        return getLocalDateTime(currentYear[0].plusYears(-1), currentYear[1].plusYears(-1));
    }

    public static LocalDateTime[] thisYear() {
        LocalDateTime[] currentYear = currentYear(LocalDateTime.now());
        return getLocalDateTime(currentYear[0], currentYear[1]);
    }

    /**
     * 获取当前年的开始时间和结束时间
     * @param dateTime 当前时间
     * @return 开始时间和结束时间
     */
    public static LocalDateTime[] currentYear(LocalDateTime dateTime) {
        return new LocalDateTime[]{
                LocalDateTimeUtil.beginOfDay(dateTime.with(TemporalAdjusters.firstDayOfYear())),
                LocalDateTimeUtil.endOfDay(dateTime.with(TemporalAdjusters.lastDayOfYear()), true)
        };
    }

    /**
     * 获取当前月的开始时间和结束时间（截止到当前时间）
     * @param dateTime 当前时间
     * @return 开始时间和结束时间
     */
    public static LocalDateTime[] currentMonthUtil(LocalDateTime dateTime) {
        return new LocalDateTime[]{
                LocalDateTimeUtil.beginOfDay(dateTime.with(TemporalAdjusters.firstDayOfMonth())),
                LocalDateTimeUtil.endOfDay(dateTime, true)
        };
    }

    /**
     * 获取当前月的开始时间和结束时间
     * @param dateTime 当前时间
     * @return 开始时间和结束时间
     */
    public static LocalDateTime[] currentMonth(LocalDateTime dateTime) {
        return new LocalDateTime[]{
                LocalDateTimeUtil.beginOfDay(dateTime.with(TemporalAdjusters.firstDayOfMonth())),
                LocalDateTimeUtil.endOfDay(dateTime.with(TemporalAdjusters.lastDayOfMonth()), true)
        };
    }

    /**
     * 获取当前周的开始时间和结束时间
     * @param dateTime 当前时间
     * @return 开始时间和结束时间
     */
    public static LocalDateTime[] currentWeek(LocalDateTime dateTime) {
        Week weekDay = LocalDateTimeUtil.dayOfWeek(LocalDate.from(dateTime));
        int dayOfWeek = weekDay.getIso8601Value();
        return new LocalDateTime[]{
                LocalDateTimeUtil.beginOfDay(dateTime.plusDays(1 - dayOfWeek)),
                LocalDateTimeUtil.endOfDay(dateTime.plusDays(7 - dayOfWeek), true)
        };
    }

    /**
     * 获取今天开始时间和结束时间
     */
    public static LocalDateTime[] today() {
        return getLocalDateTime(LocalDateTime.now(), LocalDateTime.now());
    }

    /**
     * 获取当天开始时间和结束时间
     */
    public static LocalDateTime[] day(LocalDateTime dateTime) {
        return getLocalDateTime(dateTime, dateTime);
    }

    /**
     * 获取昨天开始时间和结束时间
     */
    public static LocalDateTime[] yesterday() {
        return getLocalDateTime(LocalDateTimeUtil.endOfDay(LocalDateTime.now().plusDays(-1), true),
                LocalDateTimeUtil.endOfDay(LocalDateTime.now().plusDays(-1), true));
    }

    /**
     * 获取开始时间和结束时间
     */
    public static LocalDateTime[] getLocalDateTime(LocalDateTime startTime, LocalDateTime endTime) {
        return new LocalDateTime[] {
                LocalDateTimeUtil.beginOfDay(startTime),
                LocalDateTimeUtil.endOfDay(endTime, true)
        };
    }

    /**
     * 获取当前时间的时间戳（13位，带时区）
     */
    public static Long getTimestamp() {
        return getTimestamp(LocalDateTime.now());
    }

    /**
     * 获取时间戳(13位)
     *
     * @param localDateTime LocalDateTime
     * @return 13位时间戳
     */
    public static Long getTimestamp(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.of("Asia/Shanghai")).toInstant().toEpochMilli();
    }

    /**
     * 获取时间戳(13位)
     *
     * @param date date
     * @return 13位时间戳
     */
    public static Long getTimestamp(Date date) {
        return date.getTime();
    }
    
    
    /**
     * 将日期格式化成显示格式
     *
     * @param datetime 日期
     * @param interval {@link DateIntervalEnum} DateIntervalEnum
     * @return 0时，1日，3月，2024年
     */
    public static String getDimensionNameOf(LocalDateTime datetime, DateIntervalEnum interval) {
        switch (interval) {
            case HOUR -> {
                return datetime.getHour() + interval.getName();
            }
            case DAY -> {
                return datetime.getDayOfMonth() + "日";
            }
            case WEEK -> {
                return datetime.getDayOfWeek().name() + interval.getName();
            }
            case MONTH -> {
                return datetime.getMonthValue() + interval.getName();
            }
            case YEAR -> {
                return datetime.getYear() + interval.getName();
            }
            default -> {
                return datetime.toString();
            }
        }
    }


    /**
     * 根据指定的时间间隔获取时间区间的起始时间
     *
     * @param dateTime  原始时间
     * @param interval  时间间隔类型（0: 时，1: 天，2: 周，3: 月，4: 季度，5: 年）
     * @return          时间区间的起始时间
     */
    public static LocalDateTime getIntervalStart(LocalDateTime dateTime, Integer interval) {
        switch (interval) {
            case 0 -> { // 时
                return dateTime.truncatedTo(ChronoUnit.HOURS);
            }
            case 1 -> { // 天
                return dateTime.toLocalDate().atStartOfDay();
            }
            case 2 -> { // 周 (以周一为起始)
                return dateTime.with(DayOfWeek.MONDAY).toLocalDate().atStartOfDay();
            }
            case 3 -> { // 月
                return dateTime.with(TemporalAdjusters.firstDayOfMonth()).toLocalDate().atStartOfDay();
            }
            case 4 -> { // 季度
                int currentQuarter = (dateTime.getMonthValue() - 1) / 3 + 1;
                return dateTime.withMonth((currentQuarter - 1) * 3 + 1)
                        .with(TemporalAdjusters.firstDayOfMonth())
                        .toLocalDate()
                        .atStartOfDay();
            }
            case 5 -> { // 年
                return dateTime.with(TemporalAdjusters.firstDayOfYear()).toLocalDate().atStartOfDay();
            }
            default -> throw new IllegalArgumentException("Unsupported interval: " + interval);
        }
    }

    /**
     * 根据时间间隔类型返回时间维度格式
     * @param interval 时间间隔类型（0: 时，1: 天，2: 周，3: 月，4: 季度，5: 年）
     * @return 时间格式
     */
    public static String getFormatToInterval(Integer interval){
        switch (interval) {
            case 0 -> { // 时
                return DateUtils.FORMAT_HOUR_MINUTE;
            }
            case 1 -> { // 天
                return DateUtils.FORMAT_YEAR_MONTH_DAY;
            }
            case 2 -> { // 周 (以周一为起始)
                return DateUtils.FORMAT_YEAR_MONTH_DAY;
            }
            case 3 -> { // 月
                return DateUtils.FORMAT_YEAR_MONTH_DAY;
            }
            case 4 -> { // 季度
                return DateUtils.FORMAT_YEAR_MONTH_DAY;
            }
            case 5 -> { // 年
                return DateUtils.FORMAT_YEAR_MONTH;
            }
            default -> throw new IllegalArgumentException("Unsupported interval: " + interval);
        }
    }

    // 修改时间戳生成逻辑，使用UTC时区
    public static long getTimestampUTC(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.of("UTC")).toInstant().toEpochMilli();
    }

    public static LocalDateTime getLocalDateTime(long timestamp, ZoneId zoneId) {
        return LocalDateTime.ofInstant(
                Instant.ofEpochMilli(timestamp),
                zoneId
        );
    }


}
