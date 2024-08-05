package com.sn.platform.module.security.controller.admin.utils;

import org.joda.time.DateTime;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

/**
 * 海康时间处理工具类
 * @author LLD
 * @date 2024/1/23
 */
public class HikDateUtils {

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

    public static LocalDateTime getDateByRFC3339(String dateStr) {
        DateTime dateTime = new DateTime(dateStr);
        long timeInMillis = dateTime.toCalendar(Locale.getDefault()).getTimeInMillis();
        Date date = new Date(timeInMillis);
        LocalDateTime re = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        return re;
    }
}
