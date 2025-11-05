package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.sn.platform.framework.common.enums.VisitorDeviceEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.energy.enums.DateIntervalEnum;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.script.Script;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.*;
import org.elasticsearch.search.aggregations.metrics.Cardinality;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行报表api Service实现类
 * @date 2025/1/3
 */
@Slf4j
@Service
public class PersonnelAccessReportApiServiceImpl implements PersonnelAccessReportApiService {

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // Redis缓存key前缀
    private static final String CACHE_KEY_PREFIX = "personnel:precalc:";

    @Override
    public ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdList(List<String> enterDeviceIdList, List<String> exitDeviceIdList) {
        // 数据准备
        ComeGoStatisticsRespDTO result = ComeGoStatisticsRespDTO.of();
        if (CollUtil.isEmpty(enterDeviceIdList) || CollUtil.isEmpty(exitDeviceIdList)) {
            return result;
        }

        // 获取今日的开始和结束时间
        LocalDateTime[] todayRange = getDayRange();
        LocalDateTime startOfDay = todayRange[0];
        LocalDateTime endOfDay = todayRange[1];

        // 今日统计（不缓存，因为变化频繁）
        Long totalToday = getTodayStatistics(enterDeviceIdList, exitDeviceIdList, startOfDay, endOfDay, result);
        result.setTotalToday(totalToday);

        // 获取本月的开始和结束时间
        LocalDateTime[] thisMonthRange = getMonthRange();
        LocalDateTime startOfMonth = thisMonthRange[0];
        LocalDateTime endOfMonth = thisMonthRange[1];

        // 本月统计（不带缓存）
        Long totalThisMonth = getMonthStatistics(enterDeviceIdList, exitDeviceIdList, startOfMonth, endOfMonth);
        result.setTotalMonth(totalThisMonth);

        // 获取本年的开始和结束时间
        LocalDateTime[] thisYearRange = getYearRange();
        LocalDateTime startOfYear = thisYearRange[0];
        LocalDateTime endOfYear = thisYearRange[1];

        // 本年统计（带缓存）
        Long totalThisYear = getYearStatisticsWithCache(enterDeviceIdList, exitDeviceIdList, startOfYear, endOfYear);
        result.setTotalYear(totalThisYear);

        // 环比计算（比较）
        calculateComparisons(result, enterDeviceIdList, exitDeviceIdList);
        return result;
    }

    /**
     * 带缓存的年度统计
     */
    private Long getYearStatisticsWithCache(List<String> enterDeviceIdList, List<String> exitDeviceIdList,
                                            LocalDateTime startOfYear, LocalDateTime endOfYear) {

        // 构建缓存key
        String cacheKey = buildYearCacheKey(enterDeviceIdList, exitDeviceIdList, startOfYear, endOfYear);

        // 尝试从缓存获取
        Long cachedResult = getCachedResult(cacheKey);
        if (cachedResult != null) {
            log.info("年度统计命中缓存，key: {}, result: {}", cacheKey, cachedResult);
            return cachedResult;
        }

        // 缓存未命中，执行查询
        log.info("年度统计缓存未命中，执行查询，key: {}", cacheKey);
        Long result = getYearStatistics(enterDeviceIdList, exitDeviceIdList, startOfYear, endOfYear);

        // 将结果存入缓存，24小时过期
        setCacheResult(cacheKey, result, 24 * 60 * 60); // 24小时

        return result;
    }

    /**
     * 带缓存的月度统计（可选）
     */
    private Long getMonthStatisticsWithCache(List<String> enterDeviceIdList, List<String> exitDeviceIdList,
                                             LocalDateTime startOfMonth, LocalDateTime endOfMonth) {

        // 只对非当前月份进行缓存
        LocalDateTime now = LocalDateTime.now();
        boolean isCurrentMonth = startOfMonth.getYear() == now.getYear() && startOfMonth.getMonthValue() == now.getMonthValue();

        if (isCurrentMonth) {
            // 当前月份不缓存，直接查询
            log.info("当前月份不使用缓存，直接查询");
            return getMonthStatistics(enterDeviceIdList, exitDeviceIdList, startOfMonth, endOfMonth);
        }

        // 非当前月份使用缓存
        String cacheKey = buildMonthCacheKey(enterDeviceIdList, exitDeviceIdList, startOfMonth, endOfMonth);
        Long cachedResult = getCachedResult(cacheKey);

        if (cachedResult != null) {
            log.info("月度统计命中缓存，key: {}, result: {}", cacheKey, cachedResult);
            return cachedResult;
        }

        log.info("月度统计缓存未命中，执行查询，key: {}", cacheKey);
        Long result = getMonthStatistics(enterDeviceIdList, exitDeviceIdList, startOfMonth, endOfMonth);
        setCacheResult(cacheKey, result, 7 * 24 * 60 * 60); // 7天过期

        return result;
    }

    /**
     * 构建年度缓存key
     */
    private String buildYearCacheKey(List<String> enterDeviceIdList, List<String> exitDeviceIdList,
                                     LocalDateTime startOfYear, LocalDateTime endOfYear) {

        // 对设备ID列表进行排序，确保缓存key一致性
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIdList);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIdList);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        // 构建唯一标识
        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return CACHE_KEY_PREFIX + "year:" + startOfYear.getYear() + ":" + deviceHash;
    }

    /**
     * 构建月度缓存key
     */
    private String buildMonthCacheKey(List<String> enterDeviceIdList, List<String> exitDeviceIdList,
                                      LocalDateTime startOfMonth, LocalDateTime endOfMonth) {

        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIdList);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIdList);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return CACHE_KEY_PREFIX + "month:" + startOfMonth.getYear() + "_" +
                startOfMonth.getMonthValue() + ":" + deviceHash;
    }

    /**
     * 从缓存获取结果
     */
    private Long getCachedResult(String cacheKey) {
        try {
            Object cached = redisTemplate.opsForValue().get(cacheKey);
            return cached != null ? Long.valueOf(cached.toString()) : null;
        } catch (Exception e) {
            log.warn("获取缓存失败，key: {}, error: {}", cacheKey, e.getMessage());
            return null;
        }
    }

    /**
     * 设置缓存结果
     */
    private void setCacheResult(String cacheKey, Long result, long expireSeconds) {
        try {
            redisTemplate.opsForValue().set(cacheKey, result, Duration.ofSeconds(expireSeconds));
            log.info("设置缓存成功，key: {}, value: {}, expire: {}s", cacheKey, result, expireSeconds);
        } catch (Exception e) {
            log.warn("设置缓存失败，key: {}, error: {}", cacheKey, e.getMessage());
        }
    }


    // 获取今日的开始和结束时间
    private LocalDateTime[] getDayRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();  // 今日开始
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1); // 今日结束，减去1纳秒得到当天的最后时间
        return new LocalDateTime[]{startOfDay, endOfDay};
    }

    // 获取本月的开始和结束时间
    private LocalDateTime[] getMonthRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).toLocalDate().atStartOfDay(); // 本月第一天
        LocalDateTime endOfMonth = startOfMonth.plusMonths(1).minusNanos(1); // 本月最后一天，减去1纳秒得到月末的最后时间
        return new LocalDateTime[]{startOfMonth, endOfMonth};
    }

    // 获取本年的开始和结束时间
    private LocalDateTime[] getYearRange() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfYear = now.withDayOfYear(1).toLocalDate().atStartOfDay(); // 本年第一天
        LocalDateTime endOfYear = startOfYear.plusYears(1).minusNanos(1); // 本年最后一天，减去1纳秒得到年末最后时间
        return new LocalDateTime[]{startOfYear, endOfYear};
    }

    // ==================== getTodayStatistics ====================
    private Long getTodayStatistics(
            List<String> enterDeviceIdList,
            List<String> exitDeviceIdList,
            LocalDateTime startOfDay,
            LocalDateTime endOfDay,
            ComeGoStatisticsRespDTO result) {
        Long insiderCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);
        Long insiderGo = getRecordCountMultiAccessTypes(exitDeviceIdList,
                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.EXIT.getCode()),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);

        Long visitorGo = getRecordCountMultiAccessTypes(exitDeviceIdList,
                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.EXIT.getCode()),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        Long visitorCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        // 设置返回值
        result.setInsiderCome(insiderCome);
        result.setInsiderGo(insiderGo);
        result.setVisitorGo(visitorGo);
        result.setVisitorCome(visitorCome);

        Long total = visitorCome + insiderCome;
        return total;
    }

    // ==================== getMonthStatistics ====================
    private Long getMonthStatistics(
            List<String> enterDeviceIdList,
            List<String> exitDeviceIdList,
            LocalDateTime startOfMonth,
            LocalDateTime endOfMonth) {

//        Long insiderCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
//                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
//                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
//                startOfMonth, endOfMonth);
//
//        Long visitorCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
//                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
//                PersonnelTypeEnum.VISITOR.getCode(),
//                startOfMonth, endOfMonth);

        Long total = countComeGoByPeriod(startOfMonth, endOfMonth, 3);
        return total;
    }

    // ==================== getYearStatistics ====================
    private Long getYearStatistics(
            List<String> enterDeviceIdList,
            List<String> exitDeviceIdList,
            LocalDateTime startOfYear,
            LocalDateTime endOfYear) {
//        Long insiderCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
//                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
//                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
//                startOfYear, endOfYear);
//
//        Long visitorCome = getRecordCountMultiAccessTypes(enterDeviceIdList,
//                List.of(PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelAccessTypeEnum.ENTER.getCode()),
//                PersonnelTypeEnum.VISITOR.getCode(),
//                startOfYear, endOfYear);

        Long total =  countComeGoByPeriod(startOfYear, endOfYear, 5);
        return total;
    }

    /**
     * 环比计算 - 从缓存获取，缓存未命中时实时计算
     */
    private void calculateComparisons(ComeGoStatisticsRespDTO result, List<String> enterDeviceIdList, List<String> exitDeviceIdList) {
        try {
            // 从缓存获取日环比【访客】
            Double totalOnDayComparison = getComparisonFromCache(enterDeviceIdList, exitDeviceIdList, "day-all", "all");
            if (totalOnDayComparison != null) {
                result.setDayOnDayComparison(totalOnDayComparison).setComparison(totalOnDayComparison)
                        .setTodayComparison(totalOnDayComparison);
                log.info("【全部】日环比缓存命中: {}%", totalOnDayComparison);
            } else {
                log.warn("【全部】日环比缓存未命中，执行实时计算");
                Double dayOnDayComparison = calculateTotalOnDayComparisonRealTime(enterDeviceIdList);
                result.setDayOnDayComparison(dayOnDayComparison).setComparison(dayOnDayComparison)
                        .setTodayComparison(dayOnDayComparison);
            }
            log.warn("【全部】{}", result);
            // 从缓存获取日环比【访客】
            Double dayComparison = getComparisonFromCache(enterDeviceIdList, exitDeviceIdList, "day",PersonnelTypeEnum.VISITOR.getValue());
            if (dayComparison != null) {
                result.setVisitorDayOnDayComparison(dayComparison);
                log.info("【访客】日环比缓存命中: {}%", dayComparison);
            } else {
                log.warn("【访客】日环比缓存未命中，执行实时计算");
                result.setVisitorDayOnDayComparison(calculateDayOnDayComparisonRealTime(enterDeviceIdList,PersonnelTypeEnum.VISITOR.getValue()));
            }
            // 从缓存获取日环比【园区普通员工】
            Double personnelDayOnDayComparison = getComparisonFromCache(enterDeviceIdList, exitDeviceIdList, "day",PersonnelTypeEnum.PARK_PERSONNEL.getValue());
            if (personnelDayOnDayComparison != null) {
                result.setPersonnelDayOnDayComparison(personnelDayOnDayComparison);
                log.info("【园区普通员工】日环比缓存命中: {}%", personnelDayOnDayComparison);
            } else {
                log.warn("【园区普通员工】日环比缓存未命中，执行实时计算");
                result.setPersonnelDayOnDayComparison(calculateDayOnDayComparisonRealTime(enterDeviceIdList,PersonnelTypeEnum.PARK_PERSONNEL.getValue()));
            }

            // 从缓存获取月环比
            Double monthComparison = getComparisonFromCache(enterDeviceIdList, exitDeviceIdList, "month", PersonnelTypeEnum.VISITOR.getValue());
            if (monthComparison != null) {
                result.setMonthOnMonthComparison(monthComparison);
                log.info("月环比缓存命中: {}%", monthComparison);
            } else {
                log.warn("月环比缓存未命中，执行实时计算");
                result.setMonthOnMonthComparison(calculateMonthOnMonthComparisonRealTime(enterDeviceIdList));
            }

            // 从缓存获取年环比
            Double yearComparison = getComparisonFromCache(enterDeviceIdList, exitDeviceIdList, "year", PersonnelTypeEnum.VISITOR.getValue());
            if (yearComparison != null) {
                result.setYearOnYearComparison(yearComparison);
                log.info("年环比缓存命中: {}%", yearComparison);
            } else {
                log.warn("年环比缓存未命中，执行实时计算");
                result.setYearOnYearComparison(calculateYearOnYearComparisonRealTime(enterDeviceIdList));
            }

        } catch (Exception e) {
            log.error("环比计算失败，使用默认值", e);
            // 设置默认值
            result.setVisitorDayOnDayComparison(0.0);
            result.setPersonnelDayOnDayComparison(0.0);
            result.setMonthOnMonthComparison(0.0);
            result.setYearOnYearComparison(0.0);
            result.setDayOnDayComparison(0.0);
        }
    }

    /**
     * 从缓存获取环比数据
     */
    private Double getComparisonFromCache(List<String> enterDeviceIds, List<String> exitDeviceIds, String type, String personnelType) {
        try {
            String cacheKey = buildComparisonCacheKey(enterDeviceIds, exitDeviceIds, type, personnelType);

            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached != null) {
                log.info("{}环比缓存命中，key: {}", type, cacheKey);
                return Double.valueOf(cached.toString());
            } else {
                log.warn("{}环比缓存未命中，key: {}", type, cacheKey);
            }
            return null;
        } catch (Exception e) {
            log.warn("获取{}环比缓存失败", type, e);
            return null;
        }
    }

    /**
     * 实时计算日环比（降级方法）
     */
    private Double calculateDayOnDayComparisonRealTime(List<String> enterDeviceIdList,String personnelType) {
        // 今日数据
        LocalDateTime[] todayRange = getDayRange();
        Long totalToday = 0L;
        if (PersonnelTypeEnum.VISITOR.getValue().equals(personnelType)) {
            totalToday = getTotalCountForPeriod(enterDeviceIdList, todayRange[0], todayRange[1]);
        } else if (PersonnelTypeEnum.PARK_PERSONNEL.getValue().equals(personnelType)) {
            totalToday = getPersonnelTotalCountForPeriod(enterDeviceIdList, todayRange[0], todayRange[1]);
        }

        // 昨日数据
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        LocalDateTime startOfYesterday = yesterday.toLocalDate().atStartOfDay();
        LocalDateTime endOfYesterday = startOfYesterday.plusDays(1).minusNanos(1);
        Long totalYesterday = 0L;
        if (PersonnelTypeEnum.VISITOR.getValue().equals(personnelType)) {
            totalYesterday = getTotalCountForPeriod(enterDeviceIdList, startOfYesterday, endOfYesterday);
        } else if (PersonnelTypeEnum.PARK_PERSONNEL.getValue().equals(personnelType)) {
            totalYesterday = getPersonnelTotalCountForPeriod(enterDeviceIdList, startOfYesterday, endOfYesterday);
        }
        return calculateComparisonPercentage(totalToday, totalYesterday);
    }


    private Double calculateTotalOnDayComparisonRealTime(List<String> enterDeviceIdList) {
        // 今日数据
        LocalDateTime[] todayRange = getDayRange();
        Long totalToday = 0L;
        totalToday = getPersonnelTotalCountForPeriod(enterDeviceIdList, todayRange[0], todayRange[1])
            + getTotalCountForPeriod(enterDeviceIdList, todayRange[0], todayRange[1]);

        log.info("执行实时计算: {}",totalToday);
        // 昨日数据
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        LocalDateTime startOfYesterday = yesterday.toLocalDate().atStartOfDay();
        LocalDateTime endOfYesterday = startOfYesterday.plusDays(1).minusNanos(1);
        Long totalYesterday = 0L;
        totalYesterday = getPersonnelTotalCountForPeriod(enterDeviceIdList, startOfYesterday, endOfYesterday)
            + getTotalCountForPeriod(enterDeviceIdList, startOfYesterday, endOfYesterday);

        log.info("执行实时计算: {}",totalYesterday);
        return calculateComparisonPercentage(totalToday, totalYesterday);
    }
    /**
     * 获取指定时间段的总计数（访客进入+其他类型进入）
     */
    private Long getTotalCountForPeriod(List<String> enterDeviceIds, LocalDateTime startDate, LocalDateTime endDate) {
        Long visitorCount = getRecordCountMultiAccessTypes(enterDeviceIds, List.of(PersonnelAccessTypeEnum.ENTER.getCode(), PersonnelAccessTypeEnum.OTHER_TYPE.getCode()),
                PersonnelTypeEnum.VISITOR.getCode(), startDate, endDate);

        return visitorCount;
    }

    /**
     * 获取指定时间段的总计数（园区普通人员进入+其他类型进入）
     */
    private Long getPersonnelTotalCountForPeriod(List<String> enterDeviceIds, LocalDateTime startDate, LocalDateTime endDate) {
        Long visitorCount = getRecordCountMultiAccessTypes(enterDeviceIds, List.of(PersonnelAccessTypeEnum.ENTER.getCode(), PersonnelAccessTypeEnum.OTHER_TYPE.getCode()),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(), startDate, endDate);
        return visitorCount;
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
     * 实时计算月环比（降级方法）
     */
    private Double calculateMonthOnMonthComparisonRealTime(List<String> enterDeviceIdList) {
        // 本月数据
        LocalDateTime[] thisMonthRange = getMonthRange();
        Long totalThisMonth = countComeGoByPeriod(thisMonthRange[0], thisMonthRange[1], 3);
//
//        Long totalThisMonth = getTotalCountForPeriod(enterDeviceIdList, thisMonthRange[0], thisMonthRange[1])
//                + getPersonnelTotalCountForPeriod(enterDeviceIdList, thisMonthRange[0], thisMonthRange[1]);

        // 上月数据
        LocalDateTime lastMonth = LocalDateTime.now().minusMonths(1);
        LocalDateTime startOfLastMonth = lastMonth.withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfLastMonth = startOfLastMonth.plusMonths(1).minusNanos(1);
        Long totalLastMonth =  countComeGoByPeriod(startOfLastMonth, endOfLastMonth, 3);
//        Long totalLastMonth = getTotalCountForPeriod(enterDeviceIdList, startOfLastMonth, endOfLastMonth)
//                + getPersonnelTotalCountForPeriod(enterDeviceIdList, startOfLastMonth, endOfLastMonth);

        return calculateComparisonPercentage(totalThisMonth, totalLastMonth);
    }

    /**
     * 实时计算年环比（降级方法）
     */
    private Double calculateYearOnYearComparisonRealTime(List<String> enterDeviceIdList) {
        // 本年数据
        LocalDateTime[] thisYearRange = getYearRange();
        Long totalThisYear = countComeGoByPeriod(thisYearRange[0], thisYearRange[1], 5);

        // 去年数据
        LocalDateTime lastYear = LocalDateTime.now().minusYears(1);
        LocalDateTime startOfLastYear = lastYear.withDayOfYear(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfLastYear = startOfLastYear.plusYears(1).minusNanos(1);
        Long totalLastYear = countComeGoByPeriod(startOfLastYear, endOfLastYear, 5);

        return calculateComparisonPercentage(totalThisYear, totalLastYear);
    }

    /**
     * 构建环比缓存Key（与定时任务保持一致）
     */
    private String buildComparisonCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, String type,String personnelType) {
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
            case "day-all":
                dateKey = now.toLocalDate().toString()+ "_all";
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

    @Override
    public List<ComeGoIntervalRespDTO> countComeGoByHour(ComeGoIntervalReqDTO reqDTO) {
        if (ObjectUtil.hasNull(reqDTO, reqDTO.getStartTime(), reqDTO.getEndTime(), reqDTO.getInterval(), reqDTO.getDateFormat())) {
            return Collections.emptyList();
        }
        List<ComeGoIntervalRespDTO> result = new ArrayList<>();
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        if (!personnelAccessRecordMapper.existsIndex(indexName)) {
            return result;
        }

        // 构建查询条件
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                .indexName(indexName)
                .between(PersonnelAccessRecordDocument::getAccessTime,
                        LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime()));

        if (ObjectUtil.isNotNull(reqDTO.getAccessType())) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getAccessType, reqDTO.getAccessType());
        } else if (ObjectUtil.isNotNull(reqDTO.getAccessTypes()) && !reqDTO.getAccessTypes().isEmpty()) {
            queryWrapper.in(PersonnelAccessRecordDocument::getAccessType, reqDTO.getAccessTypes());
        }
        if (ObjectUtil.isNotNull(reqDTO.getPersonnelType())) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, reqDTO.getPersonnelType());
        }
        if (CollUtil.isNotEmpty(reqDTO.getDeviceIdList()) && !Objects.equals(reqDTO.getInterval(), com.sn.platform.framework.common.enums.DateIntervalEnum.MONTH.getInterval())) {
            queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, reqDTO.getDeviceIdList());
        }

        // 选择日期间隔
        DateHistogramInterval intervalEnum;
        switch (reqDTO.getInterval()) {
            case 0: intervalEnum = DateHistogramInterval.HOUR; break;
            case 1: intervalEnum = DateHistogramInterval.DAY; break;
            case 2: intervalEnum = DateHistogramInterval.WEEK; break;
            case 3: intervalEnum = DateHistogramInterval.MONTH; break;
            case 4: intervalEnum = DateHistogramInterval.QUARTER; break;
            case 5: intervalEnum = DateHistogramInterval.YEAR; break;
            default: intervalEnum = DateHistogramInterval.DAY;
        }

        // 1. 创建运行时字段, 解决无法使用自定义时区的问题
        Map<String, Object> runtimeMappings = new HashMap<>();
        Map<String, Object> runtimeFieldProps = new HashMap<>();
        runtimeFieldProps.put("type", "date");
        String scriptSource = """
                def fieldValue = doc['access_time'].value;
                if (fieldValue instanceof Long) {
                    emit(fieldValue);
                } else {
                    emit(fieldValue.toInstant().toEpochMilli());
                }""";

        runtimeFieldProps.put("script", scriptSource);
        runtimeMappings.put("access_time_date", runtimeFieldProps);
        // 构建 SearchSourceBuilder，使用 timeZone
        SearchSourceBuilder ssb = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
        DateHistogramAggregationBuilder dateHistogram = AggregationBuilders.dateHistogram("dateHistogram")
                .field("access_time_date")
                .calendarInterval(intervalEnum)
                .minDocCount(0)
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime())
                ));

        ssb.runtimeMappings(runtimeMappings);

        boolean distinct = reqDTO.getDistinct() != null && reqDTO.getDistinct();
        if (distinct) {
//            Script userIdentityScript = new Script(
//                    "doc['organization_name.keyword'].value + '-' + doc['personnel_name.keyword'].value"
//            );
            Script userIdentityScript = new Script(
                    """
                            def org = '';
                            def person = '';
                            def personnelType = '';
                            if (doc.containsKey('organization_name.keyword') && !doc['organization_name.keyword'].empty) {
                            org = doc['organization_name.keyword'].value;
                            }
                            if (doc.containsKey('personnel_type.keyword') && !doc['personnel_type.keyword'].empty) {
                            personnelType = doc['personnel_type.keyword'].value;
                            }
                            if (doc.containsKey('personnel_name.keyword') && !doc['personnel_name.keyword'].empty) {
                            person = doc['personnel_name.keyword'].value;
                            } else {
                            return null
                            }
                            return org + '-' + person + '-' + personnelType;
                            """
            );
            dateHistogram.subAggregation(
                    AggregationBuilders.cardinality("user_unique")
                            .script(userIdentityScript)
            );
        }

        ssb.aggregation(
                dateHistogram
        ).size(0);
        queryWrapper.setSearchSourceBuilder(ssb);

        try {
            SearchResponse response = personnelAccessRecordMapper.search(queryWrapper);
            ParsedDateHistogram dh = response.getAggregations().get("dateHistogram");
            if (dh != null) {
                DateTimeFormatter fmt = DateIntervalEnum.getCustomFormatter(reqDTO.getDateFormat());
                for( Histogram.Bucket bucket: dh.getBuckets()){
                    // Elasticsearch 返回的是 UTC 时间，需要手动转为上海时区
                    ZonedDateTime utc = (ZonedDateTime) bucket.getKey();
                    Long timestamp = LocalDateTimeUtils.getTimestampUTC(utc.toLocalDateTime());
                    LocalDateTime localTime = LocalDateTimeUtils.getLocalDateTime(timestamp, ZoneId.of("Asia/Shanghai"));
                    String label = localTime.format(fmt);
                    ComeGoIntervalRespDTO.ComeGoIntervalRespDTOBuilder builder = ComeGoIntervalRespDTO.builder()
                            .label(label);
                    long value = bucket.getDocCount();
                    if (distinct) {
                        Cardinality userUnique = bucket.getAggregations().get("user_unique");
                        value = Objects.nonNull(userUnique) ? userUnique.getValue(): value;
                    }

                    builder.value(value);

                    result.add(builder.build());
                }
            }
        } catch (Exception e) {
            log.error("[countComeGoInterval] 日期直方图聚合失败, req={}, error={}",
                    JsonUtils.toJsonString(reqDTO), e.getMessage());
            throw new RuntimeException("人员通行数量聚合失败", e);
        }
        return result;
    }

    private Long countComeGoByPeriod(LocalDateTime startTime, LocalDateTime endTime, int interval) {

        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        if (!personnelAccessRecordMapper.existsIndex(indexName)) {
            return 0L;
        }

        // 构建查询条件
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                .indexName(indexName)
                .between(PersonnelAccessRecordDocument::getAccessTime,
                        LocalDateTimeUtils.getTimestamp(startTime),
                        LocalDateTimeUtils.getTimestamp(endTime));
        queryWrapper.in(PersonnelAccessRecordDocument::getAccessType, List.of(1, 3));

        // 选择日期间隔
        DateHistogramInterval intervalEnum;
        switch (interval) {
            case 3: intervalEnum = DateHistogramInterval.MONTH; break;
            case 4: intervalEnum = DateHistogramInterval.QUARTER; break;
            case 5: intervalEnum = DateHistogramInterval.YEAR; break;
            default: intervalEnum = DateHistogramInterval.MONTH;
        }

        // 1. 创建运行时字段, 解决无法使用自定义时区的问题
        Map<String, Object> runtimeMappings = new HashMap<>();
        Map<String, Object> runtimeFieldProps = new HashMap<>();
        runtimeFieldProps.put("type", "date");
        String scriptSource = """
                def fieldValue = doc['access_time'].value;
                if (fieldValue instanceof Long) {
                    emit(fieldValue);
                } else {
                    emit(fieldValue.toInstant().toEpochMilli());
                }""";

        runtimeFieldProps.put("script", scriptSource);
        runtimeMappings.put("access_time_date", runtimeFieldProps);
        // 构建 SearchSourceBuilder，使用 timeZone
        SearchSourceBuilder ssb = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
        DateHistogramAggregationBuilder dateHistogram = AggregationBuilders.dateHistogram("dateHistogram")
                .field("access_time_date")
                .calendarInterval(intervalEnum)
                .minDocCount(0)
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(startTime),
                        LocalDateTimeUtils.getTimestamp(endTime)
                ));

        ssb.runtimeMappings(runtimeMappings);
        Script userIdentityScript = new Script(
                """
                        def org = '';
                        def person = '';
                        def personnelType = '';
                        if (doc.containsKey('organization_name.keyword') && !doc['organization_name.keyword'].empty) {
                        org = doc['organization_name.keyword'].value;
                        }
                        if (doc.containsKey('personnel_type.keyword') && !doc['personnel_type.keyword'].empty) {
                        personnelType = doc['personnel_type.keyword'].value;
                        }
                        if (doc.containsKey('personnel_name.keyword') && !doc['personnel_name.keyword'].empty) {
                        person = doc['personnel_name.keyword'].value;
                        } else {
                        return null
                        }
                        return org + '-' + person + '-' + personnelType;
                        """
        );
        dateHistogram.subAggregation(
                AggregationBuilders.cardinality("user_unique")
                        .script(userIdentityScript)
        );

        ssb.aggregation(
                dateHistogram
        ).size(0);
        queryWrapper.setSearchSourceBuilder(ssb);

        try {
            SearchResponse response = personnelAccessRecordMapper.search(queryWrapper);
            ParsedDateHistogram dh = response.getAggregations().get("dateHistogram");
            if (dh != null) {
                for( Histogram.Bucket bucket: dh.getBuckets()){
                    Cardinality userUnique = bucket.getAggregations().get("user_unique");
                    return  Objects.nonNull(userUnique) ? userUnique.getValue(): 0;
                }
            }
        } catch (Exception e) {
            log.error("[countComeGoInterval] 日期直方图聚合失败");
            throw new RuntimeException("人员通行数量聚合失败", e);
        }
        return 0L;
    }

    @Override
    public PageResult<PersonnelAccessPageRespDTO> getPersonnelPageDESC(int pageNo, int pageSize) {
        //响应数据准备
        PageResult<PersonnelAccessPageRespDTO> pageResult = new PageResult<>();
        pageResult.setList(List.of());
        pageResult.setTotal(0L);
        //获取索引
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        //校验存在性
        if (personnelAccessRecordMapper.existsIndex(indexName)){
            //设置过滤条件(按时间降序)
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                    new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                            .indexName(indexName)
                            .orderByDesc(PersonnelAccessRecordDocument::getAccessTime);
            //执行分页查询
            EsPageInfo<PersonnelAccessRecordDocument> personnelAccessEsPageInfo =
                    personnelAccessRecordMapper.pageQuery(queryWrapper, pageNo, pageSize);
            //响应数据处理
            if (ObjectUtil.isNotNull(personnelAccessEsPageInfo) && CollUtil.isNotEmpty(personnelAccessEsPageInfo.getList())){
                List<PersonnelAccessRecordDocument> list = personnelAccessEsPageInfo.getList();
                long total = personnelAccessEsPageInfo.getTotal();
                //结果对象包装
                List<PersonnelAccessPageRespDTO> result = list.stream()
                        .map(document -> {
                            PersonnelAccessPageRespDTO respVO = BeanUtil.toBean(document, PersonnelAccessPageRespDTO.class);
                            respVO.setId(document.getLogId());
                            return respVO;
                        })
                        .collect(Collectors.toList());
                pageResult.setList(result);
                pageResult.setTotal(total);
            }
        }
        return pageResult;
    }

    /**
     * 按过滤条件统计人员通信记录数
     * @param deviceIdList 设备id集合
     * @param accessTypes 通行类型(0:出;1:进)
     * @param personnelType 人员类型(0:园区普通人员;1:外部访客)
     * @param startDate 查询的开始日期
     * @param endDate 查询的结束日期
     * @return 匹配数量
     */
    private Long getRecordCountMultiAccessTypes(List<String> deviceIdList, List<Integer> accessTypes, Integer personnelType, LocalDateTime startDate, LocalDateTime endDate) {

        // 枚举 thirdId 列表
        List<String> enumDeviceIds = Arrays.stream(VisitorDeviceEnum.values())
                .map(VisitorDeviceEnum::getDeviceId)
                .toList();
        return getRecordCountMultiAccessTypes(deviceIdList, accessTypes, personnelType, startDate, endDate, enumDeviceIds);
    }


    private Long getRecordCountMultiAccessTypes(List<String> deviceIdList, List<Integer> accessTypes, Integer personnelType, LocalDateTime startDate, LocalDateTime endDate, List<String> enumDeviceIds) {
        // 获取索引别名
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        boolean exists = personnelAccessRecordMapper.existsIndex(indexName);
        // 打印所有关键参数
        log.info("getRecordCount called with indexName={}, exists={}, deviceIds={}, accessTypes={}, personnelType={}, startDate={}, endDate={}, enumThirdIds={}",
                indexName, exists, deviceIdList, accessTypes, personnelType, startDate, endDate,
                String.join(",", enumDeviceIds));
        // 校验索引存在性
        if (!exists) {
            log.warn("Index {} does not exist. Returning 0.", indexName);
            return 0L;
        }
        // 过滤条件
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                        .indexName(indexName);

//        if (CollUtil.isNotEmpty(deviceIdList)) {
//            queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, deviceIdList);
//        }

        if (ObjectUtil.isNotNull(accessTypes) && !accessTypes.isEmpty()) {
            queryWrapper.in(PersonnelAccessRecordDocument::getAccessType, accessTypes);
        }

        if (ObjectUtil.isNotNull(personnelType)) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, personnelType);
        }

//        queryWrapper.in(PersonnelAccessRecordDocument::getThirdId, enumDeviceIds);

        // 日期范围处理，直接使用 LocalDateTime
        if (startDate != null && endDate != null) {
            // 使用 LocalDateTime 的方式进行查询
            queryWrapper.between(PersonnelAccessRecordDocument::getAccessTime,
                    LocalDateTimeUtils.getTimestamp(startDate),
                    LocalDateTimeUtils.getTimestamp(endDate));
        }

        // 查询
        return personnelAccessRecordMapper.selectDistinctPersonCount(queryWrapper);
    }

    @Override
    public PageResult<PersonnelAccessPageRespDTO> getTodayRecordList(int pageNo, int pageSize) {
        return null;
    }

    // 将 LocalDateTime 转换为 java.util.Date
    private Date convertToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    @Override
    public ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdListWithRedis(List<String> enterDeviceIdList, List<String> exitDeviceIdList) {
        // 数据准备
        ComeGoStatisticsRespDTO result = ComeGoStatisticsRespDTO.of();
        if (CollUtil.isEmpty(enterDeviceIdList) || CollUtil.isEmpty(exitDeviceIdList)) {
            return result;
        }
        // 不限定设备ID
        enterDeviceIdList.clear();
        exitDeviceIdList.clear();

        try {
            // 从缓存获取今日数据
            Map<String, Long> todayData = getTodayDataFromCache(enterDeviceIdList, exitDeviceIdList);
            if (todayData != null) {
                result.setTotalToday(todayData.getOrDefault("total", 0L));
                result.setVisitorGo(todayData.getOrDefault("visitorGo", 0L));
                result.setInsiderGo(todayData.getOrDefault("insiderGo", 0L));
                result.setVisitorCome(todayData.getOrDefault("visitorCome", 0L));
                result.setInsiderCome(todayData.getOrDefault("insiderCome", 0L));
            } else {
                // 缓存未命中，实时计算今日数据
                log.warn("今日数据缓存未命中，执行实时计算");
                LocalDateTime[] todayRange = getDayRange();
                Long totalToday = getTodayStatistics(enterDeviceIdList, exitDeviceIdList, todayRange[0], todayRange[1], result);
                result.setTotalToday(totalToday);
            }

            // 从缓存获取本月数据
            Long totalMonth = getMonthDataFromCache(enterDeviceIdList, exitDeviceIdList);
            if (totalMonth != null) {
                result.setTotalMonth(totalMonth);
            } else {
                log.warn("本月数据缓存未命中，执行实时计算");
                LocalDateTime[] monthRange = getMonthRange();
                Long realTimeMonthTotal = getMonthStatistics(enterDeviceIdList, exitDeviceIdList, monthRange[0], monthRange[1]);
                result.setTotalMonth(realTimeMonthTotal);
            }

            // 从缓存获取本年数据
            Long totalYear = getYearDataFromCache(enterDeviceIdList, exitDeviceIdList);
            if (totalYear != null) {
                result.setTotalYear(totalYear);
            } else {
                log.warn("本年数据缓存未命中，执行实时计算");
                LocalDateTime[] yearRange = getYearRange();
                Long realTimeYearTotal = getYearStatistics(enterDeviceIdList, exitDeviceIdList, yearRange[0], yearRange[1]);
                result.setTotalYear(realTimeYearTotal);
            }

            // 环比计算（简化版，如果需要也可以预计算）
            calculateComparisons(result, enterDeviceIdList, exitDeviceIdList);

        } catch (Exception e) {
            log.error("获取统计数据失败，执行降级处理", e);
            // 降级处理：如果缓存完全失败，执行原有逻辑
            return getComeGoStatisticsByDeviceIdListFallback(enterDeviceIdList, exitDeviceIdList);
        }

        return result;
    }

    /**
     * 从缓存获取今日数据
     */
    @SuppressWarnings("unchecked")
    private Map<String, Long> getTodayDataFromCache(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] todayRange = getDayRange();
            String cacheKey = buildTodayCacheKey(enterDeviceIds, exitDeviceIds, todayRange[0]);

            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached instanceof Map) {
                log.info("今日数据缓存命中，key: {}", cacheKey);
                return (Map<String, Long>) cached;
            }
            return null;
        } catch (Exception e) {
            log.warn("获取今日数据缓存失败", e);
            return null;
        }
    }

    /**
     * 从缓存获取本月数据
     */
    private Long getMonthDataFromCache(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] monthRange = getMonthRange();
            String cacheKey = buildMonthCacheKey(enterDeviceIds, exitDeviceIds, monthRange[0]);

            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached != null) {
                log.info("本月数据缓存命中，key: {}", cacheKey);
                return Long.valueOf(cached.toString());
            }
            return null;
        } catch (Exception e) {
            log.warn("获取本月数据缓存失败", e);
            return null;
        }
    }

    /**
     * 从缓存获取本年数据
     */
    private Long getYearDataFromCache(List<String> enterDeviceIds, List<String> exitDeviceIds) {
        try {
            LocalDateTime[] yearRange = getYearRange();
            String cacheKey = buildYearCacheKey(enterDeviceIds, exitDeviceIds, yearRange[0]);

            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached != null) {
                log.info("本年数据缓存命中，key: {}", cacheKey);
                return Long.valueOf(cached.toString());
            }
            return null;
        } catch (Exception e) {
            log.warn("获取本年数据缓存失败", e);
            return null;
        }
    }

    /**
     * 降级处理方法
     */
    private ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdListFallback(List<String> enterDeviceIdList, List<String> exitDeviceIdList) {
        // 执行原有的逻辑作为降级处理
        log.info("执行降级处理，使用原有统计逻辑");
        // 这里调用原来的实现逻辑
        return getComeGoStatisticsByDeviceIdList(enterDeviceIdList, exitDeviceIdList);
    }

    // 添加缓存key构建方法（与定时任务保持一致）
    private String buildTodayCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfDay) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return "personnel:precalc:today:" + startOfDay.toLocalDate().toString() + ":" + deviceHash;
    }

    private String buildMonthCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfMonth) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return "personnel:precalc:month:" + startOfMonth.getYear() + "_" + startOfMonth.getMonthValue() + ":" + deviceHash;
    }

    private String buildYearCacheKey(List<String> enterDeviceIds, List<String> exitDeviceIds, LocalDateTime startOfYear) {
        List<String> sortedEnterDevices = new ArrayList<>(enterDeviceIds);
        List<String> sortedExitDevices = new ArrayList<>(exitDeviceIds);
        Collections.sort(sortedEnterDevices);
        Collections.sort(sortedExitDevices);

        String deviceHash = DigestUtil.md5Hex(
                sortedEnterDevices.toString() + "|" + sortedExitDevices.toString()
        );

        return "personnel:precalc:year:" + startOfYear.getYear() + ":" + deviceHash;
    }

}
