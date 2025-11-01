package com.sn.platform.module.security.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.sn.platform.framework.common.enums.VisitorDeviceEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行统计数据预计算定时任务
 * @date 2025/8/31
 */
@Slf4j
@Component
public class PersonnelStatisticsPreCalculateJob {

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // Redis缓存key前缀
    private static final String CACHE_KEY_PREFIX = "personnel:precalc:";

    private static final List<String> DEFAULT_ENTER_DEVICE_IDS = Arrays.asList("1868567468555333635","1868567468563722243","1868567468567916546","1868567468572110850","1868567468572110851");
    private static final List<String> DEFAULT_EXIT_DEVICE_IDS = Arrays.asList("1868567468559527938","1868567468563722242","1868567468559527939","1868567468567916545","1868567468576305153");

    /**
     * 每5分钟执行一次预计算任务
     */
    @XxlJob("preCalculateStatisticsJob")
    public void preCalculateStatistics() {
        log.info("开始执行人员通行统计数据预计算任务");
        long startTime = System.currentTimeMillis();

        try {
            // 获取默认设备列表
            List<String> enterDeviceIds = getEnterDeviceIds();
            List<String> exitDeviceIds = getExitDeviceIds();

            if (CollUtil.isEmpty(enterDeviceIds) || CollUtil.isEmpty(exitDeviceIds)) {
                log.warn("设备ID列表为空，跳过预计算任务");
                return;
            }

            // 预计算今日数据
            preCalculateTodayStatistics(enterDeviceIds, exitDeviceIds);

            // 预计算本月数据
            preCalculateMonthStatistics(enterDeviceIds, exitDeviceIds);

            // 预计算本年数据
            preCalculateYearStatistics(enterDeviceIds, exitDeviceIds);

            // 预计算环比数据
            preCalculateComparisonStatistics(enterDeviceIds, exitDeviceIds);

            long endTime = System.currentTimeMillis();
            log.info("人员通行统计数据预计算任务完成，耗时: {}ms", endTime - startTime);

        } catch (Exception e) {
            log.error("人员通行统计数据预计算任务执行失败", e);
        }
    }

    /**
     * 预计算今日统计数据
     */
    private void preCalculateTodayStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] todayRange = getDayRange();
            LocalDateTime startOfDay = todayRange[0];
            LocalDateTime endOfDay = todayRange[1];

            // 构建缓存key
            String cacheKey = buildTodayCacheKey(enterDeviceIds, exitDeviceIds, startOfDay);

            // 计算今日统计数据
            Map<String, Long> todayData = calculateTodayStatistics(enterDeviceIds, exitDeviceIds, startOfDay, endOfDay);

            // 缓存今日数据，过期时间6小时
            setCacheResult(cacheKey, todayData, 6 * 60 * 60);

            log.info("今日统计数据预计算完成，key: {}, data: {}", cacheKey, todayData);

        } catch (Exception e) {
            log.error("今日统计数据预计算失败", e);
        }
    }

    /**
     * 预计算本月统计数据
     */
    private void preCalculateMonthStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] monthRange = getMonthRange();
            LocalDateTime startOfMonth = monthRange[0];
            LocalDateTime endOfMonth = monthRange[1];

            // 构建缓存key
            String cacheKey = buildMonthCacheKey(enterDeviceIds, exitDeviceIds, startOfMonth);

            // 计算本月统计数据
            Long monthTotal = calculatePeriodStatistics(enterDeviceIds, exitDeviceIds, startOfMonth, endOfMonth);

            // 缓存本月数据，过期时间12小时
            setCacheResult(cacheKey, monthTotal, 12 * 60 * 60);

            log.info("本月统计数据预计算完成，key: {}, total: {}", cacheKey, monthTotal);

        } catch (Exception e) {
            log.error("本月统计数据预计算失败", e);
        }
    }

    /**
     * 预计算本年统计数据
     */
    private void preCalculateYearStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] yearRange = getYearRange();
            LocalDateTime startOfYear = yearRange[0];
            LocalDateTime endOfYear = yearRange[1];

            // 构建缓存key
            String cacheKey = buildYearCacheKey(enterDeviceIds, exitDeviceIds, startOfYear);

            // 计算本年统计数据
            Long yearTotal = calculatePeriodStatistics(enterDeviceIds, exitDeviceIds, startOfYear, endOfYear);

            // 缓存本年数据，过期时间24小时
            setCacheResult(cacheKey, yearTotal, 24 * 60 * 60);

            log.info("本年统计数据预计算完成，key: {}, total: {}", cacheKey, yearTotal);

        } catch (Exception e) {
            log.error("本年统计数据预计算失败", e);
        }
    }

    /**
     * 计算今日详细统计数据
     */
    private Map<String, Long> calculateTodayStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds,
                                                       LocalDateTime startOfDay, LocalDateTime endOfDay) {
        Map<String, Long> result = new HashMap<>();

        // 访客离开统计
        Long visitorGoToday = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startOfDay, endOfDay);
        Long visitorGoTodayOther = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startOfDay, endOfDay);

        // 内部人员离开统计
        Long insiderGoToday = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startOfDay, endOfDay);
        Long insiderGoTodayOther = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startOfDay, endOfDay);

        // 访客进入统计
        Long visitorComeToday = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startOfDay, endOfDay);
        Long visitorComeTodayOther = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startOfDay, endOfDay);

        // 内部人员进入统计
        Long insiderComeToday = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startOfDay, endOfDay);
        Long insiderComeTodayOther = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startOfDay, endOfDay);

        // 汇总数据
        result.put("visitorGo", visitorGoToday + visitorGoTodayOther);
        result.put("insiderGo", insiderGoToday + insiderGoTodayOther);
        result.put("visitorCome", visitorComeToday + visitorComeTodayOther);
        result.put("insiderCome", insiderComeToday + insiderComeTodayOther);

        Long totalToday = visitorGoToday + insiderGoToday + visitorComeToday + insiderComeToday +
                visitorGoTodayOther + insiderGoTodayOther + visitorComeTodayOther + insiderComeTodayOther;
        result.put("total", totalToday);

        return result;
    }

    /**
     * 计算指定时间段统计数据
     */
    private Long calculatePeriodStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds,
                                           LocalDateTime startDate, LocalDateTime endDate) {

        Long visitorGo = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);
        Long visitorGoOther = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);

        Long insiderGo = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);
        Long insiderGoOther = getRecordCount(exitDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);

        Long visitorCome = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);
        Long visitorComeOther = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);

        Long insiderCome = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);
        Long insiderComeOther = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);

        return visitorGo + visitorGoOther + insiderGo + insiderGoOther +
                visitorCome + visitorComeOther + insiderCome + insiderComeOther;
    }

    /**
     * 统计记录数
     */
    private Long getRecordCount(List<String> deviceIdList, Integer accessType, Integer personnelType,
                                LocalDateTime startDate, LocalDateTime endDate) {

        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        boolean exists = personnelAccessRecordMapper.existsIndex(indexName);

        if (!exists) {
            log.warn("Index {} does not exist. Returning 0.", indexName);
            return 0L;
        }

        List<String> enumDeviceIds = Arrays.stream(VisitorDeviceEnum.values())
                .map(VisitorDeviceEnum::getDeviceId)
                .toList();

        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                        .indexName(indexName);

        if (CollUtil.isNotEmpty(deviceIdList)) {
            queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, deviceIdList);
        }

        if (ObjectUtil.isNotNull(accessType)) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getAccessType, accessType);
        }

        if (ObjectUtil.isNotNull(personnelType)) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, personnelType);
        }

        queryWrapper.in(PersonnelAccessRecordDocument::getThirdId, enumDeviceIds);

        if (startDate != null && endDate != null) {
            queryWrapper.between(PersonnelAccessRecordDocument::getAccessTime,
                    LocalDateTimeUtils.getTimestamp(startDate),
                    LocalDateTimeUtils.getTimestamp(endDate));
        }

        return personnelAccessRecordMapper.selectDistinctPersonCount(queryWrapper);
    }

    /**
     * 获取进入设备ID列表
     */
    private List<String> getEnterDeviceIds() {
        return DEFAULT_ENTER_DEVICE_IDS;
    }

    /**
     * 获取离开设备ID列表
     */
    private List<String> getExitDeviceIds() {
        return DEFAULT_EXIT_DEVICE_IDS;
    }

    /**
     * 预计算环比统计数据
     */
    private void preCalculateComparisonStatistics(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            log.info("开始预计算环比数据");

            // 计算访客日环比
            Double dayOnDayComparisonByVisitor = calculateDayOnDayComparison(enterDeviceIds,PersonnelTypeEnum.VISITOR.getValue());
            String dayComparisonKeyByVisitor = buildComparisonCacheKey(enterDeviceIds, exitDeviceIds, "day", PersonnelTypeEnum.VISITOR.getValue());
            setCacheResult(dayComparisonKeyByVisitor, dayOnDayComparisonByVisitor, 6 * 60 * 60); // 6小时过期

            // 计算园区普通人员日环比
            Double dayOnDayComparisonByPersonnel = calculateDayOnDayComparison(enterDeviceIds,PersonnelTypeEnum.PARK_PERSONNEL.getValue());
            String dayComparisonKeyByPersonnel = buildComparisonCacheKey(enterDeviceIds, exitDeviceIds, "day", PersonnelTypeEnum.PARK_PERSONNEL.getValue());
            setCacheResult(dayComparisonKeyByPersonnel, dayOnDayComparisonByPersonnel, 6 * 60 * 60); // 6小时过期

            // 计算月环比
            Double monthOnMonthComparison = calculateMonthOnMonthComparison(enterDeviceIds);
            String monthComparisonKey = buildComparisonCacheKey(enterDeviceIds, exitDeviceIds, "month", PersonnelTypeEnum.VISITOR.getValue());
            setCacheResult(monthComparisonKey, monthOnMonthComparison, 12 * 60 * 60); // 12小时过期

            // 计算年环比
            Double yearOnYearComparison = calculateYearOnYearComparison(enterDeviceIds);
            String yearComparisonKey = buildComparisonCacheKey(enterDeviceIds, exitDeviceIds, "year", PersonnelTypeEnum.VISITOR.getValue());
            setCacheResult(yearComparisonKey, yearOnYearComparison, 24 * 60 * 60); // 24小时过期

            log.info("环比数据预计算完成 - 访客日环比: {}%, 园区普通人员日环比: {}%, 月环比: {}%, 年环比: {}%",
                    dayOnDayComparisonByVisitor, dayOnDayComparisonByPersonnel, monthOnMonthComparison, yearOnYearComparison);

        } catch (Exception e) {
            log.error("环比数据预计算失败", e);
        }
    }

    /**
     * 计算日环比
     */
    private Double calculateDayOnDayComparison(List<String> enterDeviceIds, String personnelType) {
        // 今日数据
        LocalDateTime[] todayRange = getDayRange();
        Long totalToday = 0L;
        if (PersonnelTypeEnum.VISITOR.getValue().equals(personnelType)) {
            totalToday = getTotalCountForPeriod(enterDeviceIds, todayRange[0], todayRange[1]);
        } else if (PersonnelTypeEnum.PARK_PERSONNEL.getValue().equals(personnelType)) {
            totalToday = getPersonnelTotalCountForPeriod(enterDeviceIds, todayRange[0], todayRange[1]);
        }

        // 昨日数据
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        LocalDateTime startOfYesterday = yesterday.toLocalDate().atStartOfDay();
        LocalDateTime endOfYesterday = startOfYesterday.plusDays(1).minusNanos(1);
        Long totalYesterday = 0L;
        if (PersonnelTypeEnum.VISITOR.getValue().equals(personnelType)) {
            totalYesterday = getTotalCountForPeriod(enterDeviceIds, startOfYesterday, endOfYesterday);
        } else if (PersonnelTypeEnum.PARK_PERSONNEL.getValue().equals(personnelType)) {
            totalYesterday = getPersonnelTotalCountForPeriod(enterDeviceIds, startOfYesterday, endOfYesterday);
        }
        return calculateComparisonPercentage(totalToday, totalYesterday);
    }



    /**
     * 计算月环比
     */
    private Double calculateMonthOnMonthComparison(List<String> enterDeviceIds) {
        // 本月数据
        LocalDateTime[] thisMonthRange = getMonthRange();
        Long totalThisMonth = getTotalCountForPeriod(enterDeviceIds, thisMonthRange[0], thisMonthRange[1]);

        // 上月数据
        LocalDateTime lastMonth = LocalDateTime.now().minusMonths(1);
        LocalDateTime startOfLastMonth = lastMonth.withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfLastMonth = startOfLastMonth.plusMonths(1).minusNanos(1);
        Long totalLastMonth = getTotalCountForPeriod(enterDeviceIds, startOfLastMonth, endOfLastMonth);

        return calculateComparisonPercentage(totalThisMonth, totalLastMonth);
    }

    /**
     * 计算年环比
     */
    private Double calculateYearOnYearComparison(List<String> enterDeviceIds) {
        // 本年数据
        LocalDateTime[] thisYearRange = getYearRange();
        Long totalThisYear = getTotalCountForPeriod(enterDeviceIds, thisYearRange[0], thisYearRange[1]);

        // 去年数据
        LocalDateTime lastYear = LocalDateTime.now().minusYears(1);
        LocalDateTime startOfLastYear = lastYear.withDayOfYear(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfLastYear = startOfLastYear.plusYears(1).minusNanos(1);
        Long totalLastYear = getTotalCountForPeriod(enterDeviceIds, startOfLastYear, endOfLastYear);

        return calculateComparisonPercentage(totalThisYear, totalLastYear);
    }

    /**
     * 获取指定时间段的总计数（访客进入+其他类型进入）
     */
    private Long getTotalCountForPeriod(List<String> enterDeviceIds, LocalDateTime startDate, LocalDateTime endDate) {
        Long visitorCount = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);
        Long visitorOtherCount = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);

        return visitorCount + visitorOtherCount;
    }

    /**
     * 获取指定时间段的总计数（园区普通人员进入+其他类型进入）
     */
    private Long getPersonnelTotalCountForPeriod(List<String> enterDeviceIds, LocalDateTime startDate, LocalDateTime endDate) {
        Long visitorCount = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);
        Long visitorOtherCount = getRecordCount(enterDeviceIds, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);

        return visitorCount + visitorOtherCount;
    }

    /**
     * 计算环比百分比
     */
    private Double calculateComparisonPercentage(Long currentValue, Long previousValue) {
        if (previousValue == 0) {
            return currentValue == 0 ? 0.0 : 100.0;
        }
        double result = (currentValue - previousValue) * 100.0 / previousValue;
        return BigDecimal.valueOf(result)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * 构建环比缓存Key
     * @param enterDeviceIds
     * @param exitDeviceIds
     * @param type
     * @param personnelType 访客：visitor  园区普通人员：personnel
     * @return
     */
    private String buildComparisonCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, String type, String personnelType) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        LocalDateTime now = LocalDateTime.now();
        String dateKey;
        switch (type) {
            case "day":
                dateKey = now.toLocalDate().toString();
                break;
            case "month":
                dateKey = now.getYear() + "_" + now.getMonthValue();
                break;
            case "year":
                dateKey = String.valueOf(now.getYear());
                break;
            default:
                dateKey = now.toLocalDate().toString();
        }

        return CACHE_KEY_PREFIX + "comparison:" + type + ":" + personnelType + ":" + dateKey + ":" + deviceHash;
    }

    // 构建缓存key的方法
    private String buildTodayCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfDay) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return CACHE_KEY_PREFIX + "today:" + startOfDay.toLocalDate().toString() + ":" + deviceHash;
    }

    private String buildMonthCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfMonth) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return CACHE_KEY_PREFIX + "month:" + startOfMonth.getYear() + "_" + startOfMonth.getMonthValue() + ":" + deviceHash;
    }

    private String buildYearCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfYear) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return CACHE_KEY_PREFIX + "year:" + startOfYear.getYear() + ":" + deviceHash;
    }

    // 时间范围获取方法
    private LocalDateTime[] getDayRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
        return new LocalDateTime[]{startOfDay, endOfDay};
    }

    private LocalDateTime[] getMonthRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfMonth = startOfMonth.plusMonths(1).minusNanos(1);
        return new LocalDateTime[]{startOfMonth, endOfMonth};
    }

    private LocalDateTime[] getYearRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfYear = now.withDayOfYear(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfYear = startOfYear.plusYears(1).minusNanos(1);
        return new LocalDateTime[]{startOfYear, endOfYear};
    }

    private void setCacheResult(String cacheKey, Object result, long expireSeconds) {
        try {
            redisTemplate.opsForValue().set(cacheKey, result, Duration.ofSeconds(expireSeconds));
            log.info("缓存设置成功，key: {}, expire: {}s", cacheKey, expireSeconds);
        } catch (Exception e) {
            log.warn("缓存设置失败，key: {}, error: {}", cacheKey, e.getMessage());
        }
    }
}
