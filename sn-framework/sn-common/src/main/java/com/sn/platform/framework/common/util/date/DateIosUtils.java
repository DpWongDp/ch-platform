/*
 *  Copyright 2019 https://github.com/romeoblog/spring-cloud.git Group.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.sn.platform.framework.common.util.date;

import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.joda.time.format.ISODateTimeFormat;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * The type date utils.
 *
 * @author willlu.zheng
 * @date 2019-05-24
 */
public class DateIosUtils extends org.apache.commons.lang3.time.DateUtils {

    /**
     * <p>
     * 把月份转换为日期格式(无异常转换)
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getDateByMonth("201302") = 2013-02-01 00:00:00
     * </p>
     *
     * @param month 月份格式为yyyyMM
     */
    public static Date getDateByMonth(String month) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Integer.parseInt(StringUtils.substring(month, 0, 4)), Integer.parseInt(StringUtils.substring(month, 4, 6)) - 1, 1, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * <p>
     * 把天转换为日期格式(无异常转换)
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getDateByDay("20130201") = 2013-02-01 00:00:00
     * </p>
     *
     * @param day 默认格式为yyyyMMdd
     */
    public static Date getDateByDay(String day) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Integer.parseInt(StringUtils.substring(day, 0, 4)), Integer.parseInt(StringUtils.substring(day, 4, 6)) - 1, Integer.parseInt(StringUtils.substring(day, 6, 8)), 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * <p>
     * 计算指定日期date相对指定类型type的偏移日期
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     *
     * @param date   日期
     * @param type   增量类型
     * @param offset 偏移量
     */
    public static Date offsetDate(Date date, int type, int offset) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        //设置偏移量
        calendar.add(type, offset);
        return calendar.getTime();
    }

    /**
     * 由{@code java.sql.Timestamp }获取{@code java.util.Date }类型的时间格式
     *
     * @param timestamp
     * @return
     */
    public static Date getDateByTimestamp(Timestamp timestamp) {
        return new Date(timestamp.getTime());
    }


    /**
     * 取当前时间戳
     *
     * @return
     */
    public static Timestamp getCurrentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }

    /**
     * 由{@code java.util.Date }获取{@code java.sql.Timestamp }类型的时间格式
     *
     * @param date
     */
    public static Timestamp getTimestampByDate(Date date) {
        return new Timestamp(date.getTime());
    }

    /**
     * 设置日期的时、分、秒和毫秒信息，返回{@code java.sql.Timestamp }类型时间
     *
     * @param date
     * @param hourOfDay
     * @param minute
     * @param second
     * @param millisecond
     */
    public static Timestamp getTimestampByDate(Date date, int hourOfDay, int minute, int second, int millisecond) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, second);
        calendar.set(Calendar.MILLISECOND, millisecond);
        return new Timestamp(calendar.getTime().getTime());
    }

    /**
     * <p>
     * 取指定月份的开始时间
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getBeginTimeOfMonth("201302") = 2013-02-01 00:00:00.0
     * </p>
     *
     * @param month 格式为yyyyMM
     */
    public static Timestamp getBeginTimeOfMonth(String month) {
        Date date = DateIosUtils.getDateByMonth(month);
        return DateIosUtils.getTimestampByDate(date, 0, 0, 0, 0);
    }

    /**
     * <p>
     * 取指定月份的结束时间
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getEndTimeOfMonth("201302") = 2013-02-28 23:59:59.999
     * </p>
     *
     * @param month 格式为yyyyMM
     */
    public static Timestamp getEndTimeOfMonth(String month) {
        Date curMonthFirstDate = DateIosUtils.getDateByMonth(month);
        Date nextMonthFirstDate = DateIosUtils.offsetDate(curMonthFirstDate, Calendar.MONTH, 1);
        Date endTime = DateIosUtils.offsetDate(nextMonthFirstDate, Calendar.DATE, -1);
        return DateIosUtils.getTimestampByDate(endTime, 23, 59, 59, 999);
    }


    /**
     * <p>
     * 取指定日期的开始时间
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getBeginTimeOfDay("20130203") = 2013-02-03 00:00:00.0
     * </p>
     *
     * @param day 格式为yyyyMMdd
     */
    public static Timestamp getBeginTimeOfDay(String day) {
        Date date = DateIosUtils.getDateByDay(day);
        return DateIosUtils.getTimestampByDate(date, 0, 0, 0, 0);
    }

    /**
     * <p>
     * 取指定日期的结束时间
     * </p>
     * <p>
     * <strong>日期时、分、秒、毫秒均为0</strong>
     * </p>
     * <p>
     * getEndTimeOfDay("20130203") = 2013-02-03 23:59:59.999
     * </p>
     *
     * @param day 格式为yyyyMMdd
     */
    public static Timestamp getEndTimeOfDay(String day) {
        Date date = DateIosUtils.getDateByDay(day);
        return DateIosUtils.getTimestampByDate(date, 23, 59, 59, 999);
    }


    /**
     * 取当前日期
     */
    public static Date getCurrentDate() {
        return new Date();
    }

    /**
     * 取当前日期（字符串）
     *
     * @param date
     * @return
     */
    public static String getCurrentDate(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
    }

    /**
     * 取相对于指定日期date的前一天
     *
     * @param date
     */
    public static Date getLastDate(Date date) {
        return DateIosUtils.addDays(date, -1);
    }

    /**
     * 取当前日期的前一天
     */
    public static Date getLastDate() {
        return DateIosUtils.getLastDate(DateIosUtils.getCurrentDate());
    }

    /**
     * 取相对于指定日期date的后一天
     *
     * @param date
     */
    public static Date getNextDate(Date date) {
        return org.apache.commons.lang3.time.DateUtils.addDays(date, 1);
    }

    /**
     * 取当前日期的后一天
     */
    public static Date getNextDate() {
        return DateIosUtils.getNextDate(DateIosUtils.getCurrentDate());
    }

    /**
     * 获取指定月 的当前月底23:59:59时间 如：2018-04-12 12:10:10  --> 2019-05-30 23:59:59
     *
     * @return
     */
    public static Date getMonthNextDate(int month) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MONTH, month);
        calendar.set(Calendar.DAY_OF_MONTH, 0);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            System.out.println(getMonthNextDate(13));
        }
    }

    /**
     * 海康--时间转IOS8601格式
     *
     * @param time 时间字符串	2019-09-21 13:38:08
     * @return
     * @author denglongguang  752855704@qq.com
     * @date 2019年9月23日 上午10:06:00
     */
    public static String timeToISO(String time) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(time);
            return sdf.format(date);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * iso8601时间格式转换成指定时间格式String
     *
     * @param ISOTime 2019-09-21T13:38:08.594+08:00
     * @param format  日期格式，如：yyyy-MM-dd HH:mm:ss
     * @return
     * @author denglongguang  752855704@qq.com
     * @date 2019年9月21日 下午2:19:11
     */
    public static String ISOToString(String ISOTime, String format) {
        try {
            DateTime date = ISODateTimeFormat.dateTime().parseDateTime(ISOTime);
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            DateFormat dft = new SimpleDateFormat(format);
            Date time = df.parse(date.toString());
            return dft.format(time);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * String 转date
     *
     * @param dateStr 日期字符串，如：2019-07-19 17:27:00
     * @param format  日期格式，如：yyyy-MM-dd HH:mm:ss
     * @return
     * @author denglongguang  752855704@qq.com
     * @date 2019年7月19日 下午4:42:35
     */
    public static Date StringToDate(String dateStr, String format) {
        Date date = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            date = sdf.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }

    /**
     * date转String
     *
     * @param date   日期类型
     * @param format 日期格式，如：yyyy-MM-dd HH:mm:ss
     * @return
     */
    public static String DateToString(Date date, String format) {
        String stringDate = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            stringDate = sdf.format(date);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stringDate;
    }

    /**
     * Date 转 LocalDate
     *
     * @param date 日期
     * @return
     */
    public static LocalDate dateToLocalDate(Date date) {
        if (null == date) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }


    /**
     * 获取上一周期的时间 (example: 上一天,上一周,上一个月,上一年)
     *
     * @param time 时间
     * @param type 类型: 天, 周, 月, 年
     * @return 返回时间字符串
     */
    public static String getPreviousPeriod(String time, DateType type) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = sdf.parse(time);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        switch (type) {
            case DAY:
                calendar.add(Calendar.HOUR_OF_DAY, -24);
                break;
            case WEEK:
                calendar.add(Calendar.DATE, -1);
                break;
            case MONTH:
                calendar.add(Calendar.MONTH, -1);
                break;
            case YEAR:
                calendar.add(Calendar.YEAR, -1);
                break;
        }
        String lastWeek = sdf.format(calendar.getTime());
        return lastWeek;
    }

    public enum DateType {
        DAY, WEEK, MONTH, YEAR;
    }

    public static Date toDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date toDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 海康--时间转IOS8601格式
     *
     * @return
     * @author denglongguang  752855704@qq.com
     * @date 2019年9月23日 上午10:06:00
     */
    public static boolean comPareTimeToISO(String beginTime, String endTime) {
        try {
            Date begin = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX").parse(beginTime);
            Date end = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX").parse(endTime);
            if (begin.compareTo(end) >= 0) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 根据起止时间间隔1小时生成时间集合
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 时间集合
     */
    public static List<LocalDateTime> generateHourlyTimes(LocalDateTime startTime, LocalDateTime endTime){
        List<LocalDateTime> timeList = new ArrayList<>();
        LocalDateTime current = startTime.truncatedTo(ChronoUnit.HOURS);
        while (!current.isAfter(endTime)){
            timeList.add(current);
            current = current.plus(1,ChronoUnit.HOURS);
        }
        return timeList;
    }

    /**
     * 根据起止时间间隔1个月生成时间集合
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 时间集合
     */
    public static List<LocalDateTime> generateMonthlyTimes(LocalDateTime startTime, LocalDateTime endTime){
        List<LocalDateTime> timeList = new ArrayList<>();
        while (!startTime.isAfter(endTime)){
            timeList.add(startTime);
            startTime = startTime.plus(1,ChronoUnit.MONTHS);
        }
        return timeList;
    }

    /**
     * 将localDate格式转化为yyyy-MM-dd HH:mm:ss格式的字符串
     *
     * @param localDateTime
     * @return
     */
    public static String localDateToStr(LocalDateTime localDateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return localDateTime.format(formatter);
    }

}
