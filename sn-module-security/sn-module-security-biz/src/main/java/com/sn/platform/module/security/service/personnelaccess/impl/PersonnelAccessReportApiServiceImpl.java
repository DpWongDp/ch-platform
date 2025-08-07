package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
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
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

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

        // 今日统计
        Long totalToday = getTodayStatistics(enterDeviceIdList, exitDeviceIdList, startOfDay, endOfDay, result);
        result.setTotalToday(totalToday);

        // 获取本月的开始和结束时间
        LocalDateTime[] thisMonthRange = getMonthRange();
        LocalDateTime startOfMonth = thisMonthRange[0];
        LocalDateTime endOfMonth = thisMonthRange[1];

        // 本月统计
        Long totalThisMonth = getMonthStatistics(enterDeviceIdList, exitDeviceIdList, startOfMonth, endOfMonth);
        result.setTotalMonth(totalThisMonth);

        // 获取本年的开始和结束时间
        LocalDateTime[] thisYearRange = getYearRange();
        LocalDateTime startOfYear = thisYearRange[0];
        LocalDateTime endOfYear = thisYearRange[1];

        // 本年统计
        Long totalThisYear = getYearStatistics(enterDeviceIdList, exitDeviceIdList, startOfYear, endOfYear);
        result.setTotalYear(totalThisYear);

        // 环比计算（比较）
        calculateComparisons(result, enterDeviceIdList);
        return result;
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

        Long visitorGoToday = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        Long insiderGoToday = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);

        Long visitorComeToday = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        Long insiderComeToday = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);

        Long visitorGoTodayOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        Long insiderGoTodayOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);

        Long visitorComeTodayOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfDay, endOfDay);

        Long insiderComeTodayOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfDay, endOfDay);

        // 设置返回值
        result.setInsiderCome(insiderComeToday + insiderComeTodayOtherType);
        result.setInsiderGo(insiderGoToday + insiderGoTodayOtherType);
        result.setVisitorGo(visitorGoToday + visitorGoTodayOtherType);
        result.setVisitorCome(visitorComeToday + visitorComeTodayOtherType);

        Long total = visitorGoToday + insiderGoToday
                + visitorComeToday + insiderComeToday
                + visitorGoTodayOtherType + insiderGoTodayOtherType
                + visitorComeTodayOtherType + insiderComeTodayOtherType;
        return total;
    }

    // ==================== getMonthStatistics ====================
    private Long getMonthStatistics(
            List<String> enterDeviceIdList,
            List<String> exitDeviceIdList,
            LocalDateTime startOfMonth,
            LocalDateTime endOfMonth) {

        Long visitorGoThisMonth = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfMonth, endOfMonth);

        Long insiderGoThisMonth = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfMonth, endOfMonth);

        Long visitorComeThisMonth = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfMonth, endOfMonth);

        Long insiderComeThisMonth = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfMonth, endOfMonth);

        Long visitorGoThisMonthOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfMonth, endOfMonth);

        Long insiderGoThisMonthOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfMonth, endOfMonth);

        Long visitorComeThisMonthOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfMonth, endOfMonth);

        Long insiderComeThisMonthOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfMonth, endOfMonth);

        Long total = visitorGoThisMonth + insiderGoThisMonth
                + visitorComeThisMonth + insiderComeThisMonth
                + visitorGoThisMonthOtherType + insiderGoThisMonthOtherType
                + visitorComeThisMonthOtherType + insiderComeThisMonthOtherType;
        return total;
    }

    // ==================== getYearStatistics ====================
    private Long getYearStatistics(
            List<String> enterDeviceIdList,
            List<String> exitDeviceIdList,
            LocalDateTime startOfYear,
            LocalDateTime endOfYear) {
        Long visitorGoThisYear = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfYear, endOfYear);

        Long insiderGoThisYear = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfYear, endOfYear);

        Long visitorComeThisYear = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfYear, endOfYear);

        Long insiderComeThisYear = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfYear, endOfYear);

        Long visitorGoThisYearOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfYear, endOfYear);

        Long insiderGoThisYearOtherType = getRecordCount(exitDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfYear, endOfYear);

        Long visitorComeThisYearOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.VISITOR.getCode(),
                startOfYear, endOfYear);

        Long insiderComeThisYearOtherType = getRecordCount(enterDeviceIdList,
                PersonnelAccessTypeEnum.OTHER_TYPE.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode(),
                startOfYear, endOfYear);

        Long total = visitorGoThisYear + insiderGoThisYear
                + visitorComeThisYear + insiderComeThisYear
                + visitorGoThisYearOtherType + insiderGoThisYearOtherType
                + visitorComeThisYearOtherType + insiderComeThisYearOtherType;
        return total;
    }


    // 环比计算
    private void calculateComparisons(ComeGoStatisticsRespDTO result, List<String> enterDeviceIdList) {
        // 今日环比（与昨日比较）
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        Long totalYesterday = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.ENTER.getCode(), PersonnelTypeEnum.VISITOR.getCode(), yesterday, yesterday.plusDays(1));
        Long totalYesterdayOtherType = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelTypeEnum.VISITOR.getCode(), yesterday, yesterday.plusDays(1));
        result.setDayOnDayComparison(calculateComparison(result.getTotalToday(), totalYesterday + totalYesterdayOtherType));

        // 本月环比（与上月比较）
        LocalDateTime lastMonth = LocalDateTime.now().minusMonths(1);
        Long totalLastMonth = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.ENTER.getCode(), PersonnelTypeEnum.VISITOR.getCode(), lastMonth, lastMonth.plusMonths(1));
        Long totalLastMonthOtherType = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelTypeEnum.VISITOR.getCode(), lastMonth, lastMonth.plusMonths(1));
        result.setMonthOnMonthComparison(calculateComparison(result.getTotalMonth(), totalLastMonth + totalLastMonthOtherType));

        // 本年环比（与去年比较）
        LocalDateTime lastYear = LocalDateTime.now().minusYears(1);
        Long totalLastYear = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.ENTER.getCode(), PersonnelTypeEnum.VISITOR.getCode(), lastYear, lastYear.plusYears(1));
        Long totalLastYearOtherType = getRecordCount(enterDeviceIdList, PersonnelAccessTypeEnum.OTHER_TYPE.getCode(), PersonnelTypeEnum.VISITOR.getCode(), lastYear, lastYear.plusYears(1));
        result.setYearOnYearComparison(calculateComparison(result.getTotalYear(), totalLastYear + totalLastYearOtherType));
    }

    // 计算环比（百分比变化）
    private Double calculateComparison(Long currentValue, Long previousValue) {
        if (previousValue == 0) {
            return currentValue == 0 ? 0.0 : 100.0;
        }
        double result = (currentValue - previousValue) * 100.0 / previousValue;
        return BigDecimal.valueOf(result)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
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
        }
        if (ObjectUtil.isNotNull(reqDTO.getPersonnelType())) {
            queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, reqDTO.getPersonnelType());
        }
        if (CollUtil.isNotEmpty(reqDTO.getDeviceIdList())) {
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

        // 构建 SearchSourceBuilder，不使用 timeZone
        SearchSourceBuilder ssb = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
        ssb.aggregation(
                AggregationBuilders.dateHistogram("dateHistogram")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(PersonnelAccessRecordDocument::getAccessTime)))
                        .calendarInterval(intervalEnum)
                        .minDocCount(0)
                        .extendedBounds(new LongBounds(
                                LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                                LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime())
                        ))
        );
        queryWrapper.setSearchSourceBuilder(ssb);

        try {
            SearchResponse response = personnelAccessRecordMapper.search(queryWrapper);
            ParsedDateHistogram dh = response.getAggregations().get("dateHistogram");
            if (dh != null) {
                DateTimeFormatter fmt = DateIntervalEnum.getCustomFormatter(reqDTO.getDateFormat());
                dh.getBuckets().forEach(bucket -> {
                    // Elasticsearch 返回的是 UTC 时间，需要手动转为上海时区
                    ZonedDateTime utc = (ZonedDateTime) bucket.getKey();
                    LocalDateTime localTime = utc.withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime();
                    String label = localTime.format(fmt);
                    result.add(ComeGoIntervalRespDTO.builder()
                            .label(label)
                            .value(bucket.getDocCount())
                            .build());
                });
            }
        } catch (Exception e) {
            log.error("[countComeGoInterval] 日期直方图聚合失败, req={}, error={}",
                    JsonUtils.toJsonString(reqDTO), e.getMessage());
            throw new RuntimeException("人员通行数量聚合失败", e);
        }
        return result;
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
     * @param accessType 通行类型(0:出;1:进)
     * @param personnelType 人员类型(0:园区普通人员;1:外部访客)
     * @param startDate 查询的开始日期
     * @param endDate 查询的结束日期
     * @return 匹配数量
     */
    private Long getRecordCount(List<String> deviceIdList, Integer accessType, Integer personnelType, LocalDateTime startDate, LocalDateTime endDate) {
        // 获取索引别名
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        boolean exists = personnelAccessRecordMapper.existsIndex(indexName);
        // 枚举 thirdId 列表
        List<String> enumDeviceIds = Arrays.stream(VisitorDeviceEnum.values())
                .map(VisitorDeviceEnum::getDeviceId)
                .toList();
        // 打印所有关键参数
        log.info("getRecordCount called with indexName={}, exists={}, deviceIds={}, accessType={}, personnelType={}, startDate={}, endDate={}, enumThirdIds={}",
                indexName, exists, deviceIdList, accessType, personnelType, startDate, endDate,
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

        // 日期范围处理，直接使用 LocalDateTime
        if (startDate != null && endDate != null) {
            // 使用 LocalDateTime 的方式进行查询
            queryWrapper.between(PersonnelAccessRecordDocument::getAccessTime,
                    LocalDateTimeUtils.getTimestamp(startDate),
                    LocalDateTimeUtils.getTimestamp(endDate));
        }

        // 查询
        return personnelAccessRecordMapper.selectCount(queryWrapper);
    }

    @Override
    public PageResult<PersonnelAccessPageRespDTO> getTodayRecordList(int pageNo, int pageSize) {
        return null;
    }

    // 将 LocalDateTime 转换为 java.util.Date
    private Date convertToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }



}
