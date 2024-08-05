package com.sn.platform.module.risk.service.assessments;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * <h1>风险研判库测试类</h1>
 * @author laona
 * @since 2024/3/29
 */
@Slf4j
public class AssessmentLibraryTest {
    
    @Test
    void contextLoad() {
    
    }
    
    @Test
    void test_vulnerabilityOccurFrequency_casualPhoto() {
        
        LocalDateTime now = LocalDateTimeUtil.now();
        // 当前天数
        int dayOfMonth =now.getDayOfMonth();
        int weekOfMonth = calculateWeekOfMonth(dayOfMonth);
        
        // 本月总数
        BigDecimal currentMonthTotal = BigDecimal.valueOf(54);
        // 上月总数
        BigDecimal lastMonthTotal = BigDecimal.valueOf(66);
        // 本月日均
        BigDecimal currentMonthAvgByDay = currentMonthTotal.divide(BigDecimal.valueOf(dayOfMonth), 2, RoundingMode.HALF_UP);
        // 上月日均
        BigDecimal lastMonthAvgByDay = lastMonthTotal.divide(BigDecimal.valueOf(dayOfMonth), 2, RoundingMode.HALF_UP);
        // 上月周均
        BigDecimal currentMonthAvgByWeek = currentMonthTotal.divide(BigDecimal.valueOf(weekOfMonth), 2, RoundingMode.HALF_UP);
        // 本月周均
        BigDecimal lastMonthAvgByWeek = lastMonthTotal.divide(BigDecimal.valueOf(weekOfMonth), 2, RoundingMode.HALF_UP);
        // 月环比
        BigDecimal monthRingRate = currentMonthTotal.subtract(lastMonthTotal).multiply(BigDecimal.valueOf(100)).divide(lastMonthTotal, 2, RoundingMode.HALF_UP);
        
        log.info("随手拍-本月总数: [{}], 上月总数: [{}], 本月日均: [{}], 上月日均: [{}], 上月周均: [{}], 本月周均: [{}], 月环比: [{}]",
                currentMonthTotal, lastMonthTotal, currentMonthAvgByDay, lastMonthAvgByDay, currentMonthAvgByWeek, lastMonthAvgByWeek, monthRingRate);
    }
    
    @Test
    void test_vulnerabilityOccurFrequency_inspect() {
        
        LocalDateTime now = LocalDateTimeUtil.now();
        // 当前天数
        int dayOfMonth =now.getDayOfMonth();
        int weekOfMonth = calculateWeekOfMonth(dayOfMonth);
        
        // 本月总数
        BigDecimal currentMonthTotal = BigDecimal.valueOf(41);
        // 上月总数
        BigDecimal lastMonthTotal = BigDecimal.valueOf(23);
        // 本月日均
        BigDecimal currentMonthAvgByDay = currentMonthTotal.divide(BigDecimal.valueOf(dayOfMonth), 2, RoundingMode.HALF_UP);
        // 上月日均
        BigDecimal lastMonthAvgByDay = lastMonthTotal.divide(BigDecimal.valueOf(dayOfMonth), 2, RoundingMode.HALF_UP);
        // 上月周均
        BigDecimal currentMonthAvgByWeek = currentMonthTotal.divide(BigDecimal.valueOf(weekOfMonth), 2, RoundingMode.HALF_UP);
        // 本月周均
        BigDecimal lastMonthAvgByWeek = lastMonthTotal.divide(BigDecimal.valueOf(weekOfMonth), 2, RoundingMode.HALF_UP);
        // 月环比
        BigDecimal monthRingRate = currentMonthTotal.subtract(lastMonthTotal).multiply(BigDecimal.valueOf(100)).divide(lastMonthTotal, 2, RoundingMode.HALF_UP);
        
        log.info("安全检查-本月总数: [{}], 上月总数: [{}], 本月日均: [{}], 上月日均: [{}], 上月周均: [{}], 本月周均: [{}], 月环比: [{}]",
                currentMonthTotal, lastMonthTotal, currentMonthAvgByDay, lastMonthAvgByDay, currentMonthAvgByWeek, lastMonthAvgByWeek, monthRingRate);
    }
    
    @Test
    void test_dayOfWeek() {
        LocalDateTime[] localDateTimes = LocalDateTimeUtils.currentMonth(LocalDateTime.now());
        LocalDateTime startTime = localDateTimes[0];
        LocalDateTime enfTime = localDateTimes[1];
        log.info("时间: [{} - {}]", startTime, enfTime);
        
        while (startTime.isBefore(enfTime)) {
            int dayOfMonth = startTime.getDayOfMonth();
            int weekOfMonth = calculateWeekOfMonth(dayOfMonth);
            log.info("日期: [{}], 天数: [{}], 周数：[{}]", startTime, dayOfMonth, weekOfMonth);
            startTime = startTime.plusDays(1);
        }
    }
    
    /**
     * 获取当前是第几周
     * @param dayOfMonth 在月中的天数, 范围: [1, 31]
     * @return 第几周, 范围: [1, 5]
     */
    private int calculateWeekOfMonth(int dayOfMonth) {
        return (dayOfMonth - 1) / 7 + 1;
    }
}
