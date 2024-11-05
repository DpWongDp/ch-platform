package com.sn.platform.framework.common.util.date;

import cn.hutool.core.lang.Assert;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <h1>LocalDateTimeUtils 单元测试类</h1>
 *
 * @author laona
 * @since 2024-10-31
 */
@Slf4j
public class LocalDateTimeUtilsTest {
    
    @Test
    void test_contextLoad() {
    }
    
    @Test
    void test_utilTest() {
        LocalDateTime today = LocalDateTimeUtils.getToday();
        log.info("today:{}", today);
    }
    
    
    @Test
    void test_getDateRangeList() {
        LocalDateTime endTime = LocalDateTime.of(2024, 10, 31, 23, 59, 59, 999_999_999);
        // hours
        LocalDateTime startTime1 = endTime.minusDays(1).plusNanos(1);
        List<LocalDateTime[]> hours = LocalDateTimeUtils.getDateRangeList(startTime1, endTime, DateIntervalEnum.HOUR.getInterval());
        hours.forEach(h -> log.info("hours: [{} - {}]", h[0], h[1]));
        Assert.notEmpty(hours, "hours 时间为空!");
        Assert.equals(24, hours.size(), "hours 时间为空!");
        
        // days
        LocalDateTime startTime2 = endTime.minusMonths(1).plusNanos(1);
        List<LocalDateTime[]> days = LocalDateTimeUtils.getDateRangeList(startTime2, endTime, DateIntervalEnum.DAY.getInterval());
        days.forEach(h -> log.info("days: [{} - {}]", h[0], h[1]));
        Assert.notEmpty(days, "days 时间为空!");
        Assert.equals(31, days.size(), "days 时间为空!");
        
        // month
        LocalDateTime startTime3 = endTime.minusYears(1).plusNanos(1);
        List<LocalDateTime[]> months = LocalDateTimeUtils.getDateRangeList(startTime3, endTime, DateIntervalEnum.MONTH.getInterval());
        months.forEach(y -> log.info("months: [{} - {}]", y[0], y[1]));
    }
}
