package com.sn.platform.module.energy.service.locationdevicerelation;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceBannerRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportDataRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.*;
import com.sn.platform.module.energy.api.metering.vo.ProductDeviceReportRespVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.enums.DateIntervalEnum;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.location.LocationService;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import com.sn.platform.module.energy.utils.CalUtils;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.ScriptQueryBuilder;
import org.elasticsearch.script.Script;
import org.elasticsearch.script.ScriptType;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.AggregationBuilder;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.AggregatorFactories;
import org.elasticsearch.search.aggregations.BucketOrder;
import org.elasticsearch.search.aggregations.bucket.filter.FilterAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.filter.ParsedFilter;
import org.elasticsearch.search.aggregations.bucket.global.ParsedGlobal;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedMax;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.aggregations.metrics.ParsedTopHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import reactor.util.function.Tuple4;
import reactor.util.function.Tuples;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <h1>区域用能报表统计服务</h1>
 * 没必要写接口，冗余。本来就是单独一层。
 *
 * @author laona
 * @since 2024-05-20
 */
@Slf4j
@Service
@SuppressWarnings("Duplicates")
public class LocationDeviceReportService {

    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private LocationDeviceRelationService locationDeviceRelationService;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private SpaceApi spaceApi;
    @Resource
    private UnitPriceService unitPriceService;
    @Resource
    private LocationService locationService;
    @Resource
    @Lazy
    private LocationDeviceRelationOperator relationOperator;

    /**
     * 获取固定的 banner
     *
     * @param reportReqVO 区域 ReqVO
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceBannerRespVO getFixedBanner(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceBannerRespVO result = LocationDeviceBannerRespVO.of();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        // 若是最顶层，则返回所有
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = null;
        if ("1".equals(reportReqVO.getLocationId())) {
            // 查询所以parentId等于0的
            List<LocationDO> allTopLocationList = locationService.getAllTopLocation();
            if (CollUtil.isNotEmpty(allTopLocationList)) {
                tp4 = before(
                        allTopLocationList.stream().map(LocationDO::getId)
                                .collect(Collectors.toList()), reportReqVO.getType(), methodName);
            }
        } else {
            tp4 = before(
                    reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        }
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        final String valueSumKey = "valueSum";

        // 统计维度：昨天用量
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexNames.toArray(new String[0]));
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(yesterday[0]), LocalDateTimeUtils.getTimestamp(yesterday[1]))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse yesterdayResponse = electricMeterMapper.search(yesterdayWrapper);

        result.setYesterdayTotal(BigDecimal.valueOf(((ParsedSum) yesterdayResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));

        // 统计维度：今天用量
        LocalDateTime[] today = LocalDateTimeUtils.today();
        LambdaEsQueryWrapper<ElectricMeterDocument> todayWrapper = new LambdaEsQueryWrapper<>();
        todayWrapper.indexName(indexNames.toArray(new String[0]));
        todayWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse todayResponse = electricMeterMapper.search(todayWrapper);
        result.setTodayTotal(BigDecimal.valueOf(((ParsedSum) todayResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));

        // 统计维度：日环比
        result.setDayQOQ(CalUtils.calculateQOQ(result.getYesterdayTotal(), result.getTodayTotal(), 2));

        // 统计维度：上月用量
        LocalDateTime[] lastMonth = LocalDateTimeUtils.lastMonth();
        LambdaEsQueryWrapper<ElectricMeterDocument> lastMonthWrapper = new LambdaEsQueryWrapper<>();
        lastMonthWrapper.indexName(indexNames.toArray(new String[0]));
        lastMonthWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(lastMonth[0]), LocalDateTimeUtils.getTimestamp(lastMonth[1]))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse lastMonthResponse = electricMeterMapper.search(lastMonthWrapper);
        result.setLastMonthTotal(BigDecimal.valueOf(((ParsedSum) lastMonthResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));

        // 统计维度：当月用量
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        LambdaEsQueryWrapper<ElectricMeterDocument> thisMonthWrapper = new LambdaEsQueryWrapper<>();
        thisMonthWrapper.indexName(indexNames.toArray(new String[0]));
        thisMonthWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(thisMonth[0]), LocalDateTimeUtils.getTimestamp(thisMonth[1]))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse thisMonthResponse = electricMeterMapper.search(thisMonthWrapper);
        result.setCurrentMonthTotal(BigDecimal.valueOf(((ParsedSum) thisMonthResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));

        // 统计维度：月环比
        result.setMonthQOQ(CalUtils.calculateQOQ(result.getLastMonthTotal(), result.getCurrentMonthTotal(), 2));

        return result;
    }

    /**
     * 获取数据列表
     *
     * @param reportReqVO 请求参数
     * @return 分页数据
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportRespVO getDataList(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportRespVO result = LocationDeviceReportRespVO.of();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

        // 若是最顶层，则返回所有
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = null;
        if ("1".equals(reportReqVO.getLocationId())) {
            // 查询所以parentId等于0的
            List<LocationDO> allTopLocationList = locationService.getAllTopLocation();
            if (CollUtil.isNotEmpty(allTopLocationList)) {
                tp4 = before(
                        allTopLocationList.stream().map(LocationDO::getId)
                                .collect(Collectors.toList()), reportReqVO.getType(), methodName);
            }
        } else {
            tp4 = before(
                    reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        }

        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        final String dateHist = "date_hist";
        final String lastYearDateHist = "last_year_date_hist";
        final String sumValue = "sum_value";
        final String lastYearSumValue = "last_year_sum_value";
        final String sumCost = "sum_cost";
        final String maxTimestamp = "max_timestamp";

        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexNames.toArray(new String[0]));
        queryWrapper.in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
        queryWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()));

        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

        AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
        subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
        subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));
        subAggregations.addAggregator(AggregationBuilders.topHits(maxTimestamp)
                .sort(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)), SortOrder.DESC)
                .size(1));

        DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                .order(BucketOrder.key(true))
                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .subAggregations(subAggregations)
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())
                ));
        searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);
        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);

        LambdaEsQueryWrapper<ElectricMeterDocument> allCostQueryWrapper = new LambdaEsQueryWrapper<>();
        allCostQueryWrapper.indexName(indexNames.toArray(new String[0]));
        allCostQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(FieldUtils.val(ElectricMeterDocument::getCost));
        SearchResponse searchResponseTotal = electricMeterMapper.search(allCostQueryWrapper);
        BigDecimal allCost = BigDecimal.valueOf(((ParsedSum) searchResponseTotal.getAggregations().get("costSum")).getValue());
        log.debug("[getDataList] total 总花销: [{}]", allCost);

        LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
        allValueQueryWrapper.indexName(indexNames.toArray(new String[0]));
        allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(FieldUtils.val(ElectricMeterDocument::getValue));
        SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
        BigDecimal allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue())
                .setScale(2, RoundingMode.HALF_UP);
        log.debug("[getDataList] total 总用量: [{}]", allValue);

        ParsedDateHistogram dateHistogram = searchResponse.getAggregations().get(dateHist);
        DateTimeFormatter formatter = CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter();

        CommonResult<SpaceRespDTO> respDTOCommonResult = spaceApi.getSpaceById(reportReqVO.getLocationId());
        String locationName = Optional.ofNullable(respDTOCommonResult)
                .map(CommonResult::getData)
                .map(SpaceRespDTO::getName)
                .orElse(reportReqVO.getLocationName());

        List<LocationDeviceReportDataRespVO> list = dateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = (dh.getDocCount() == 0)
                            ? BigDecimal.ZERO
                            : Optional.of(dh.getAggregations())
                            .map(agg -> ((ParsedSum) agg.get(sumValue)))
                            .map(ParsedSum::getValue)
                            .map(BigDecimal::valueOf)
                            .orElse(BigDecimal.ZERO)
                            .setScale(2, RoundingMode.HALF_UP);
                    BigDecimal _cost = BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(sumCost)).getValue());
                    SearchHits searchHits = ((ParsedTopHits) (dh.getAggregations().get(maxTimestamp))).getHits();
                    BigDecimal _total = BigDecimal.ZERO;
                    if (ObjectUtils.isNotNull(searchHits.getTotalHits()) && searchHits.getTotalHits().value > 0) {
                        _total = BigDecimal.valueOf(
                                        Optional.ofNullable(searchHits.getAt(0))
                                                .map(SearchHit::getSourceAsMap)
                                                .map(m -> m.get(FieldUtils.val(ElectricMeterDocument::getTotal)))
                                                .map(t -> Double.parseDouble(String.valueOf(t)))
                                                .orElse(0D))
                                .setScale(2, RoundingMode.HALF_UP);
                    }
                    return LocationDeviceReportDataRespVO.of(
                            locationName,
                            _time,
//                            _total,
                            formatBigDecimal(_value),
                            formatBigDecimal(_cost),
                            CalUtils.calculateRate(_value, allValue, 2),
                            CalUtils.calculateRate(_cost, allCost, 2));
                })
                .collect(Collectors.toList());

        // 去年趋势
        LambdaEsQueryWrapper<ElectricMeterDocument> lastYearTrendQueryWrapper = new LambdaEsQueryWrapper<>();
        lastYearTrendQueryWrapper.indexName(indexNames.toArray(new String[0]));
        lastYearTrendQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime().plusYears(-1)),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime().plusYears(-1)))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);

        SearchSourceBuilder lastYearSearchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(lastYearTrendQueryWrapper);

        AggregatorFactories.Builder lastYearSubAggregations = new AggregatorFactories.Builder();
        subAggregations.addAggregator(AggregationBuilders.sum(lastYearSumValue)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));

        DateHistogramAggregationBuilder lastYearDateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(lastYearDateHist)
                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                .order(BucketOrder.key(true))
                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .subAggregations(lastYearSubAggregations)
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime().plusYears(-1)),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime().plusYears(-1))
                ));
        lastYearSearchSourceBuilder.aggregation(lastYearDateHistogramAggregationBuilder);
        lastYearTrendQueryWrapper.setSearchSourceBuilder(lastYearSearchSourceBuilder);
        SearchResponse lastYearSearchResponse = electricMeterMapper.search(lastYearTrendQueryWrapper);
        ParsedDateHistogram lastDateHistogram = lastYearSearchResponse.getAggregations().get(lastYearDateHist);

        List<ProductDeviceReportRespVO.Dimension> lastYearTrend = lastDateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = (dh.getDocCount() == 0)
                            ? BigDecimal.ZERO
                            : Optional.of(dh.getAggregations())
                            .map(agg -> ((ParsedSum) agg.get(lastYearSumValue)))
                            .map(ParsedSum::getValue)
                            .map(BigDecimal::valueOf)
                            .orElse(BigDecimal.ZERO)
                            .setScale(2, RoundingMode.HALF_UP);
                    return ProductDeviceReportRespVO.Dimension.of(_time, _value);
                })
                .collect(Collectors.toList());

        result.setList(list);
        result.setTotal(allValue);
        result.setStatisticTime(
                reportReqVO.getStartTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter())
                        .concat(" ~ ")
                        .concat(reportReqVO.getEndTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter()))
        );
        result.setLastYearTrend(lastYearTrend);
        return result;
    }

    /**
     * 获取数据列表 - 优化版本（合并ES查询）
     *
     * @param reportReqVO 请求参数
     * @return 分页数据
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportRespVO getDataListOptimized(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportRespVO result = LocationDeviceReportRespVO.of();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);

        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }

        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }

        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }

        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        // 🔥 核心优化：使用单一复合查询替代多次查询
        SearchSourceBuilder searchSourceBuilder = buildOptimizedSearchQuery(indexNames, deviceIds, reportReqVO);

        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexNames.toArray(new String[0]));
        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

        // 执行单一查询
        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);

        // 从单一响应中解析所有需要的数据
        return parseOptimizedResponse(searchResponse, reportReqVO);
    }

    /**
     * 构建优化的搜索查询 - 将4个查询合并为1个
     */
    private SearchSourceBuilder buildOptimizedSearchQuery(Set<String> indexNames, Set<String> deviceIds,
                                                          LocationDeviceReportReqVO reportReqVO) {
        SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();
        searchSourceBuilder.size(0); // 只需要聚合结果

        // 🔥 关键优化：使用global聚合包含所有子聚合，避免重复查询ES
        AggregationBuilder globalAgg = AggregationBuilders.global("all_data")
                // 当前时间段详细数据（替代原来的主查询）
                .subAggregation(buildCurrentPeriodDetailAgg(reportReqVO))
                // 当前时间段总计（替代原来的总cost和总value查询）
                .subAggregation(buildCurrentPeriodTotalAgg(reportReqVO))
                // 去年同期数据（替代原来的去年查询）
                .subAggregation(buildLastYearPeriodAgg(reportReqVO));

        searchSourceBuilder.aggregation(globalAgg);
        return searchSourceBuilder;
    }

    /**
     * 构建当前时间段详细聚合
     */
    private AggregationBuilder buildCurrentPeriodDetailAgg(LocationDeviceReportReqVO reportReqVO) {
        FilterAggregationBuilder currentFilter = AggregationBuilders.filter("current_period",
                QueryBuilders.rangeQuery(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                        .gte(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                        .lte(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())));

        DateHistogramAggregationBuilder dateHistogram = AggregationBuilders.dateHistogram("date_histogram")
                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .order(BucketOrder.key(true))
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())))
                .subAggregation(AggregationBuilders.sum("sum_value")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))))
                .subAggregation(AggregationBuilders.sum("sum_cost")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))))
                .subAggregation(AggregationBuilders.max("max_total")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTotal))));

        return currentFilter.subAggregation(dateHistogram);
    }

    /**
     * 构建当前时间段总计聚合
     */
    private AggregationBuilder buildCurrentPeriodTotalAgg(LocationDeviceReportReqVO reportReqVO) {
        return AggregationBuilders.filter("current_total",
                        QueryBuilders.rangeQuery(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                                .gte(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                .lte(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())))
                .subAggregation(AggregationBuilders.sum("total_cost")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))))
                .subAggregation(AggregationBuilders.sum("total_value")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
    }

    /**
     * 构建去年同期聚合
     */
    private AggregationBuilder buildLastYearPeriodAgg(LocationDeviceReportReqVO reportReqVO) {
        FilterAggregationBuilder lastYearFilter = AggregationBuilders.filter("last_year_period",
                QueryBuilders.rangeQuery(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                        .gte(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime().plusYears(-1)))
                        .lte(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime().plusYears(-1))));

        DateHistogramAggregationBuilder lastYearHistogram = AggregationBuilders.dateHistogram("last_year_histogram")
                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .order(BucketOrder.key(true))
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime().plusYears(-1)),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime().plusYears(-1))))
                .subAggregation(AggregationBuilders.sum("last_year_sum_value")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));

        return lastYearFilter.subAggregation(lastYearHistogram);
    }

    private LocationDeviceReportRespVO parseOptimizedResponse(SearchResponse searchResponse,
                                                              LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportRespVO result = LocationDeviceReportRespVO.of();

        // 解析全局聚合
        ParsedGlobal globalAgg = searchResponse.getAggregations().get("all_data");

        // 解析当前时间段详细数据
        ParsedFilter currentPeriod = globalAgg.getAggregations().get("current_period");
        ParsedDateHistogram dateHistogram = currentPeriod.getAggregations().get("date_histogram");

        // 解析总计数据 - 使用安全转换
        ParsedFilter currentTotalFilter = globalAgg.getAggregations().get("current_total");
        BigDecimal allCost = safeValueOf(((ParsedSum) currentTotalFilter.getAggregations().get("total_cost")).getValue());
        BigDecimal allValue = safeValueOf(((ParsedSum) currentTotalFilter.getAggregations().get("total_value")).getValue())
                .setScale(2, RoundingMode.HALF_UP);

        // 解析去年数据
        ParsedFilter lastYearPeriod = globalAgg.getAggregations().get("last_year_period");
        ParsedDateHistogram lastYearHistogram = lastYearPeriod.getAggregations().get("last_year_histogram");

        DateTimeFormatter formatter = CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter();

        // 获取位置名称
        CommonResult<SpaceRespDTO> respDTOCommonResult = spaceApi.getSpaceById(reportReqVO.getLocationId());
        String locationName = Optional.ofNullable(respDTOCommonResult)
                .map(CommonResult::getData)
                .map(SpaceRespDTO::getName)
                .orElse(reportReqVO.getLocationName());

        // 构建详细数据列表 - 使用安全转换
        List<LocationDeviceReportDataRespVO> list = dateHistogram.getBuckets().stream()
                .map(bucket -> {
                    String statisticTime = ((ZonedDateTime) bucket.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);

                    // 🔥 使用安全转换方法
                    BigDecimal value = (bucket.getDocCount() == 0) ? BigDecimal.ZERO :
                            safeValueOf(((ParsedSum) bucket.getAggregations().get("sum_value")).getValue())
                                    .setScale(2, RoundingMode.HALF_UP);

                    BigDecimal cost = safeValueOf(((ParsedSum) bucket.getAggregations().get("sum_cost")).getValue());
                    BigDecimal currentTotal = safeValueOf(((ParsedMax) bucket.getAggregations().get("max_total")).getValue())
                            .setScale(2, RoundingMode.HALF_UP);

                    return LocationDeviceReportDataRespVO.of(
                            locationName,
                            statisticTime,
//                            currentTotal,
                            formatBigDecimal(value),
                            formatBigDecimal(cost),
                            CalUtils.calculateRate(value, allValue, 2),
                            CalUtils.calculateRate(cost, allCost, 2)
                    );
                })
                .collect(Collectors.toList());

        // 构建去年趋势 - 使用安全转换
        List<ProductDeviceReportRespVO.Dimension> lastYearTrend = lastYearHistogram.getBuckets().stream()
                .map(bucket -> {
                    String time = ((ZonedDateTime) bucket.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);

                    BigDecimal value = (bucket.getDocCount() == 0) ? BigDecimal.ZERO :
                            safeValueOf(((ParsedSum) bucket.getAggregations().get("last_year_sum_value")).getValue())
                                    .setScale(2, RoundingMode.HALF_UP);

                    return ProductDeviceReportRespVO.Dimension.of(time, value);
                })
                .collect(Collectors.toList());

        result.setList(list);
        result.setTotal(allValue);
        result.setStatisticTime(
                reportReqVO.getStartTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter())
                        .concat(" ~ ")
                        .concat(reportReqVO.getEndTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter()))
        );
        result.setLastYearTrend(lastYearTrend);

        log.info("优化ES查询解析完成，总用量: {}, 总成本: {}, 详细数据: {}条", allValue, allCost, list.size());
        return result;
    }

    /**
     * 安全的数值转换方法，处理Infinity和NaN等特殊值
     */
    private BigDecimal safeValueOf(double value) {
        // 检查是否为无穷大或NaN
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            log.warn("检测到无效数值: {}, 转换为0", value);
            return BigDecimal.ZERO;
        }

        try {
            return BigDecimal.valueOf(value);
        } catch (NumberFormatException e) {
            log.error("数值转换失败: {}, 使用默认值0", value, e);
            return BigDecimal.ZERO;
        }
    }


    /**
     * 区域用能分析 - 用电量
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportDimensionRespVO getElectricTotal(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportDimensionRespVO result = LocationDeviceReportDimensionRespVO.ofWithDefaultValue();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        final String valueSumKey = "valueSum";

        // 统计维度：上个相邻周期用量
        LocalDateTime previousStartTime = DateIntervalEnum.getPreviousTime(reportReqVO.getInterval(), reportReqVO.getStartTime());
        LocalDateTime previousEndTime = DateIntervalEnum.getPreviousTime(reportReqVO.getInterval(), reportReqVO.getEndTime());
        LambdaEsQueryWrapper<ElectricMeterDocument> previousWrapper = new LambdaEsQueryWrapper<>();
        previousWrapper.indexName(indexNames.toArray(new String[0]));
        previousWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(previousStartTime), LocalDateTimeUtils.getTimestamp(previousEndTime))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse previousResponse = electricMeterMapper.search(previousWrapper);

        result.setPreviousTotal(BigDecimal.valueOf(((ParsedSum) previousResponse.getAggregations().get(valueSumKey)).getValue()));

        // 统计维度：今天用量
        LambdaEsQueryWrapper<ElectricMeterDocument> currentWrapper = new LambdaEsQueryWrapper<>();
        currentWrapper.indexName(indexNames.toArray(new String[0]));
        currentWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse currentResponse = electricMeterMapper.search(currentWrapper);

        result.setTotal(BigDecimal.valueOf(((ParsedSum) currentResponse.getAggregations().get(valueSumKey)).getValue()));

        // 统计维度：环比
        result.setQoQ(CalUtils.calculateQOQ(result.getPreviousTotal(), result.getTotal(), 2));

        // 统计维度：上一年同周期用量
        LocalDateTime lastStartTime = DateIntervalEnum.getLastTime(reportReqVO.getStartTime());
        LocalDateTime lastEndTime = DateIntervalEnum.getLastTime(reportReqVO.getEndTime());
        LambdaEsQueryWrapper<ElectricMeterDocument> lastMonthWrapper = new LambdaEsQueryWrapper<>();
        lastMonthWrapper.indexName(indexNames.toArray(new String[0]));
        lastMonthWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(lastStartTime), LocalDateTimeUtils.getTimestamp(lastEndTime))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getValue);
        SearchResponse lastMonthResponse = electricMeterMapper.search(lastMonthWrapper);
        result.setLastTotal(BigDecimal.valueOf(((ParsedSum) lastMonthResponse.getAggregations().get(valueSumKey)).getValue()));

        // 统计维度：同比
        result.setYoY(CalUtils.calculateYOY(result.getLastTotal(), result.getTotal(), 2));

        return result;
    }

    /**
     * 区域用能分析 - 用电成本
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportDimensionRespVO getElectricCost(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportDimensionRespVO result = LocationDeviceReportDimensionRespVO.ofWithDefaultValue();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        final String costSumKey = "costSum";

        // 统计维度：上个相邻周期用量
        LocalDateTime previousStartTime = DateIntervalEnum.getPreviousTime(reportReqVO.getInterval(), reportReqVO.getStartTime());
        LocalDateTime previousEndTime = DateIntervalEnum.getPreviousTime(reportReqVO.getInterval(), reportReqVO.getEndTime());
        LambdaEsQueryWrapper<ElectricMeterDocument> previousWrapper = new LambdaEsQueryWrapper<>();
        previousWrapper.indexName(indexNames.toArray(new String[0]))
                .between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(previousStartTime), LocalDateTimeUtils.getTimestamp(previousEndTime))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(ElectricMeterDocument::getCost);
        SearchResponse previousResponse = electricMeterMapper.search(previousWrapper);

        result.setPreviousTotal(BigDecimal.valueOf(((ParsedSum) previousResponse.getAggregations().get(costSumKey)).getValue()));

        // 统计维度：今天用量
        LambdaEsQueryWrapper<ElectricMeterDocument> currentWrapper = new LambdaEsQueryWrapper<>();
        currentWrapper.indexName(indexNames.toArray(new String[0]));
        currentWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()));
        currentWrapper.in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
        currentWrapper.sum(ElectricMeterDocument::getCost);
        SearchResponse currentResponse = electricMeterMapper.search(currentWrapper);

        result.setTotal(BigDecimal.valueOf(((ParsedSum) currentResponse.getAggregations().get(costSumKey)).getValue()));

        // 统计维度：环比
        result.setQoQ(CalUtils.calculateQOQ(result.getPreviousTotal(), result.getTotal(), 2));

        // 统计维度：上一年同周期用量
        LocalDateTime lastStartTime = DateIntervalEnum.getLastTime(reportReqVO.getStartTime());
        LocalDateTime lastEndTime = DateIntervalEnum.getLastTime(reportReqVO.getEndTime());
        LambdaEsQueryWrapper<ElectricMeterDocument> lastMonthWrapper = new LambdaEsQueryWrapper<>();
        lastMonthWrapper.indexName(indexNames.toArray(new String[0]));
        lastMonthWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(lastStartTime), LocalDateTimeUtils.getTimestamp(lastEndTime));
        lastMonthWrapper.in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
        lastMonthWrapper.sum(ElectricMeterDocument::getCost);
        SearchResponse lastMonthResponse = electricMeterMapper.search(lastMonthWrapper);
        result.setLastTotal(BigDecimal.valueOf(((ParsedSum) lastMonthResponse.getAggregations().get(costSumKey)).getValue()));

        // 统计维度：同比
        result.setYoY(CalUtils.calculateYOY(result.getLastTotal(), result.getTotal(), 2));

        return result;
    }


    /**
     * 区域用能分析 - 用能预警
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportDimensionRespVO getElectricAlarm(LocationDeviceReportReqVO reportReqVO) {
        throw ServiceExceptionUtil.exception("当前接口尚未开发: 区域用能分析-用能预警");
    }

    /**
     * 获取能耗趋势
     *
     * @return [花费趋势，用量趋势]
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportTrendRespVO getElectricTrend(LocationDeviceReportReqVO reportReqVO) {
        LocationDeviceReportTrendRespVO result = new LocationDeviceReportTrendRespVO();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        final String dateHist = "date_hist";
        final String sumValue = "sum_value";
        final String sumCost = "sum_cost";

        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(indexNames.toArray(new String[0]));
        queryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                // device id list
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);

        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

        AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
        subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
        subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));

        DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                .order(BucketOrder.key(true))
                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .subAggregations(subAggregations)
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())
                ));
        searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);
        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
        ParsedDateHistogram lastDateHistogram = searchResponse.getAggregations().get(dateHist);
        DateTimeFormatter formatter = CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter();
        List<DimensionVO> valueList = new ArrayList<>();
        List<DimensionVO> costList = new ArrayList<>();
        lastDateHistogram.getBuckets()
                .forEach(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = (dh.getDocCount() == 0)
                            ? BigDecimal.ZERO
                            : Optional.of(dh.getAggregations())
                            .map(agg -> ((ParsedSum) agg.get(sumValue)))
                            .map(ParsedSum::getValue)
                            .map(BigDecimal::valueOf)
                            .orElse(BigDecimal.ZERO)
                            .setScale(2, RoundingMode.HALF_UP);
                    BigDecimal _cost = (dh.getDocCount() == 0) ? BigDecimal.ZERO
                            : BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(sumCost)).getValue());
                    costList.add(DimensionVO.of(_time, _cost));
                    valueList.add(DimensionVO.of(_time, _value));
                });
        result.setCostList(costList);
        result.setUsageList(valueList);
        return result;
    }

    /**
     * 区域用能分析-峰平谷占比
     *
     * @return 峰平谷数量占比
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricByUnitPrice(LocationDeviceReportReqVO reportReqVO) {
        List<DimensionVO> result = new ArrayList<>();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        List<UnitPriceDO> unitPriceDOList = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtil.isEmpty(unitPriceDOList)) {
            log.warn("能源单价为空: [{}]", EnergyUnitPriceTypeEnum.electric.getId());
            return result;
        }
        Map<String, Set<UnitPriceDO>> listMap = unitPriceDOList.stream()
                .collect(Collectors.groupingBy(UnitPriceDO::getName, Collectors.toSet()));
        if (CollectionUtil.isEmpty(listMap)) {
            log.warn("能源单价处理结果[listMap]为空: [{}]", EnergyUnitPriceTypeEnum.electric.getId());
            return result;
        }

        // dimension of aggs
        final String sumValue = "sum_value";

        Map<String, BigDecimal> resultMap = new HashMap<>();
        // 峰平谷占比

        return listMap.entrySet().stream()
                .map(es -> {
                    es.getValue().forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        searchSourceBuilder.aggregation(AggregationBuilders
                                .sum(sumValue)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                        );

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedSum parsedSum = (ParsedSum) searchResponse.getAggregations().get(sumValue);
                        BigDecimal value = Optional.of(parsedSum.getValue())
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO);
                        BigDecimal oldValue = resultMap.getOrDefault(es.getKey(), BigDecimal.ZERO);
                        resultMap.put(es.getKey(), oldValue.add(value));
                    });
                    return DimensionVO.of(es.getKey(), resultMap.get(es.getKey()));
                }).toList();
    }

    /**
     * 区域用能分析-区域能耗占比
     *
     * @return 峰平谷数量占比
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricUsageRate(LocationDeviceReportReqVO reportReqVO) {
        List<DimensionVO> resultList = Collections.emptyList();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(
                reportReqVO.getLocationId(), reportReqVO.getType());
        if (CollectionUtil.isEmpty(locationDeviceRelations)) {
            return resultList;
        }
        List<LocationDO> locationDOS = locationService.listByIds(
                convertSet(locationDeviceRelations, LocationDeviceRelationDO::getLocationId));

        Map<String, Set<String>> locationMap = locationDOS.stream()
                .collect(Collectors.groupingBy(
                        LocationDO::getName,
                        Collectors.mapping(LocationDO::getId, Collectors.toSet()))
                );
        if (CollectionUtil.isEmpty(locationMap)) {
            return resultList;
        }
        return locationMap.keySet()
                .stream()
                .map(m -> {
                    DimensionVO dimensionVO = DimensionVO.of(m, BigDecimal.ZERO);
                    Set<String> ids = locationMap.get(m);
                    if (ObjectUtil.isNull(ids)) {
                        log.debug("[{}] 当前区域ID为空: [{}]", methodName, m);
                        return dimensionVO;
                    }
                    List<LocationDeviceRelationDO> locationDeviceRelationDOList = locationDeviceRelationService.list(
                            Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                                    .in(LocationDeviceRelationDO::getLocationId, ids)
                                    .eq(LocationDeviceRelationDO::getType, reportReqVO.getType())
                    );
                    if (CollectionUtil.isEmpty(locationDeviceRelationDOList)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 设备id
                    Set<String> deviceIds = locationDeviceRelationDOList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId)
                            .collect(Collectors.toSet());
                    if (CollectionUtil.isEmpty(deviceIds)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 产品信息
                    List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
                    if (CollectionUtil.isEmpty(productInfoList)) {
                        log.debug("[{}]设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
                        return dimensionVO;
                    }
                    // 索引名称
                    Set<String> indexNames = relationOperator.getIndexNames(productInfoList, reportReqVO.getType());
                    if (CollectionUtil.isEmpty(indexNames)) {
                        log.warn("当前索引为空: [{}]", JSONObject.toJSONString(deviceIds));
                        return dimensionVO;
                    }

                    // dimension of aggs
                    final String sumValue = "valueSum";

                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = EsWrappers
                            .lambdaQuery(ElectricMeterDocument.class)
                            .indexName(indexNames.toArray(new String[0]))
                            .between(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)),
                                    LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                                    LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                            .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                            .sum(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)));
                    SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                    ParsedSum parsedSum = searchResponse.getAggregations().get(sumValue);
                    dimensionVO.setValue(new BigDecimal(parsedSum.getValueAsString()).setScale(2, RoundingMode.HALF_UP));
                    return dimensionVO;
                })
                .sorted(Comparator.comparing(DimensionVO::getValue).reversed())
                .collect(Collectors.toList());
    }


    /**
     * 区域用能分析-区域费用占比
     *
     * @return 峰平谷数量占比
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricCostRate(LocationDeviceReportReqVO reportReqVO) {
        List<DimensionVO> resultList = Collections.emptyList();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(
                reportReqVO.getLocationId(), reportReqVO.getType());
        if (CollectionUtil.isEmpty(locationDeviceRelations)) {
            return resultList;
        }
        List<LocationDO> locationDOS = locationService.listByIds(
                convertSet(locationDeviceRelations, LocationDeviceRelationDO::getLocationId));

        Map<String, Set<String>> locationMap = locationDOS.stream()
                .collect(Collectors.groupingBy(
                        LocationDO::getName,
                        Collectors.mapping(LocationDO::getId, Collectors.toSet()))
                );
        if (CollectionUtil.isEmpty(locationMap)) {
            return resultList;
        }
        return locationMap.keySet()
                .stream()
                .map(m -> {
                    DimensionVO dimensionVO = DimensionVO.of(m, BigDecimal.ZERO);
                    Set<String> ids = locationMap.get(m);
                    if (ObjectUtil.isNull(ids)) {
                        log.debug("[{}] 当前区域ID为空: [{}]", methodName, m);
                        return dimensionVO;
                    }
                    List<LocationDeviceRelationDO> locationDeviceRelationDOList = locationDeviceRelationService.list(
                            Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                                    .in(LocationDeviceRelationDO::getLocationId, ids)
                                    .eq(LocationDeviceRelationDO::getType, reportReqVO.getType())
                    );
                    if (CollectionUtil.isEmpty(locationDeviceRelationDOList)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 设备id
                    Set<String> deviceIds = locationDeviceRelationDOList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId)
                            .collect(Collectors.toSet());
                    if (CollectionUtil.isEmpty(deviceIds)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 产品信息
                    List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
                    if (CollectionUtil.isEmpty(productInfoList)) {
                        log.debug("[{}]设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
                        return dimensionVO;
                    }
                    // 索引名称
                    Set<String> indexNames = relationOperator.getIndexNames(productInfoList, reportReqVO.getType());
                    if (CollectionUtil.isEmpty(indexNames)) {
                        log.warn("当前索引为空: [{}]", JSONObject.toJSONString(deviceIds));
                        return dimensionVO;
                    }

                    // dimension of aggs
                    final String sumValue = "costSum";

                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = EsWrappers
                            .lambdaQuery(ElectricMeterDocument.class)
                            .indexName(indexNames.toArray(new String[0]))
                            .between(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)),
                                    LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                                    LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                            .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                            .sum(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost)));
                    SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                    ParsedSum parsedSum = searchResponse.getAggregations().get(sumValue);
                    dimensionVO.setValue(new BigDecimal(parsedSum.getValueAsString()).setScale(2, RoundingMode.HALF_UP));
                    return dimensionVO;
                })
                .sorted(Comparator.comparing(DimensionVO::getValue))
                .collect(Collectors.toList());
    }


    /**
     * 区域能耗排行（展示全部车间）
     *
     * @param reportReqVO 条件
     * @param timeType    总量0/峰电1/平电2/谷电3
     * @return 区域能耗排行
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricUsageRanking(LocationDeviceReportReqVO reportReqVO, Integer timeType) {
        List<DimensionVO> result = new ArrayList<>();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(
                reportReqVO.getLocationId(), reportReqVO.getType());
        if (CollectionUtil.isEmpty(locationDeviceRelations)) {
            return result;
        }
        List<LocationDO> locationDOS = locationService.listByIds(
                convertSet(locationDeviceRelations, LocationDeviceRelationDO::getLocationId));
        if (CollUtil.isEmpty(locationDOS)) {
            log.debug("[{}] 区域为空", methodName);
            return result;
        }
        Map<String, Set<String>> locationMap = locationDOS.stream()
                .collect(Collectors.groupingBy(
                        LocationDO::getName,
                        Collectors.mapping(LocationDO::getId, Collectors.toSet()))
                );
        if (CollectionUtil.isEmpty(locationMap)) {
            log.debug("[{}] 区域为空", methodName);
            return result;
        }

        // 能源单价配置
        List<UnitPriceDO> unitPriceDOList = getUnitPriceByTimeType(timeType);
        if (CollectionUtil.isEmpty(unitPriceDOList)) {
            log.warn("能源单价为空: [{}]", EnergyUnitPriceTypeEnum.electric.getId());
            return result;
        }

        // 次级空间区域 ID
        return locationMap.keySet()
                .stream()
                .map(ks -> {
                    DimensionVO dimensionVO = DimensionVO.of(ks, BigDecimal.ZERO);
                    Set<String> ids = locationMap.get(ks);
                    if (ObjectUtil.isNull(ids)) {
                        log.debug("[{}] 当前区域ID为空: [{}]", methodName, ks);
                        return dimensionVO;
                    }
                    Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                            new HashSet<>(ids),
                            reportReqVO.getType(),
                            methodName
                    );
                    List<LocationDeviceRelationDO> locationDeviceRelationDOList = tp4.getT1();
                    if (CollectionUtil.isEmpty(locationDeviceRelationDOList)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 设备id
                    Set<String> deviceIds = locationDeviceRelationDOList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId)
                            .collect(Collectors.toSet());
                    if (CollectionUtil.isEmpty(deviceIds)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 产品信息
                    List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
                    if (CollectionUtil.isEmpty(productInfoList)) {
                        log.debug("[{}]设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
                        return dimensionVO;
                    }
                    // 索引名称
                    Set<String> indexNames = relationOperator.getIndexNames(productInfoList, reportReqVO.getType());
                    if (CollectionUtil.isEmpty(indexNames)) {
                        log.warn("[{}]当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
                        return dimensionVO;
                    }

                    // dimension of aggs
                    final String sumValue = "valueSum";

                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                    queryWrapper.indexName(indexNames.toArray(new String[0]));
                    // get searchSourceBuilder
                    SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                    // bool 查询
                    BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                    // 二级 bool 查询
                    BoolQueryBuilder shouldQueryBuilder = QueryBuilders.boolQuery();
                    unitPriceDOList.forEach(unitPriceDO -> {
                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);
                        // script condition，should equals or condition
                        shouldQueryBuilder.should(scriptQueryBuilder);
                    });
                    // 组转条件 (scriptFilter1 or scriptFilter2)
                    boolQueryBuilder.must(shouldQueryBuilder);
                    // time range condition
                    boolQueryBuilder.must(
                            QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                    .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                    .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                    );
                    // device id list
                    boolQueryBuilder.must(
                            QueryBuilders.termsQuery(
                                    StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                    deviceIds
                            ));
                    // call this method will override the queryWrapper condition
                    searchSourceBuilder.query(boolQueryBuilder);

                    searchSourceBuilder.aggregation(AggregationBuilders
                            .sum(sumValue)
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                    );

                    // put searchSourceBuilder into EsWrapper
                    queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                    SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                    ParsedSum parsedSum = (ParsedSum) searchResponse.getAggregations().get(sumValue);
                    dimensionVO.setValue(new BigDecimal(parsedSum.getValueAsString()).setScale(2, RoundingMode.HALF_UP));
                    return dimensionVO;
                })
                .sorted(Comparator.comparing(DimensionVO::getDimension))
                .collect(Collectors.toList());
    }

    /**
     * 通过时间类型获取单价配置信息
     *
     * @param timeType 时间类型：总量0/峰电1/平电2/谷电3
     * @return 单价配置信息
     */
    private List<UnitPriceDO> getUnitPriceByTimeType(Integer timeType) {
        return switch (timeType) {
            // 峰电
            case 1 -> unitPriceService.getElectricPeakEffectUnitPrice();
            // 平电
            case 2 -> unitPriceService.getElectricFlatEffectUnitPrice();
            // 谷电
            case 3 -> unitPriceService.getElectricValleyEffectUnitPrice();
            // 所有
            default -> unitPriceService.getElectricEffectUnitPrice();
        };
    }

    /**
     * 区域花费排行（展示全部车间）
     *
     * @param reportReqVO 条件
     * @param timeType    总量0/峰电1/平电2/谷电3
     * @return 区域花费排行
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricCostRanking(LocationDeviceReportReqVO reportReqVO, Integer timeType) {
        List<DimensionVO> result = new ArrayList<>();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(
                reportReqVO.getLocationId(), reportReqVO.getType());
        if (CollectionUtil.isEmpty(locationDeviceRelations)) {
            return result;
        }
        List<LocationDO> locationDOS = locationService.listByIds(
                convertSet(locationDeviceRelations, LocationDeviceRelationDO::getLocationId));
        if (CollUtil.isEmpty(locationDOS)) {
            log.debug("[{}] 区域为空", methodName);
            return result;
        }
        Map<String, Set<String>> locationMap = locationDOS.stream()
                .collect(Collectors.groupingBy(
                        LocationDO::getName,
                        Collectors.mapping(LocationDO::getId, Collectors.toSet()))
                );
        if (CollectionUtil.isEmpty(locationMap)) {
            log.debug("[{}] 区域为空", methodName);
            return result;
        }

        // 能源单价配置
        List<UnitPriceDO> unitPriceDOList = getUnitPriceByTimeType(timeType);
        if (CollectionUtil.isEmpty(unitPriceDOList)) {
            log.warn("能源单价为空: [{}]", EnergyUnitPriceTypeEnum.electric.getId());
            return result;
        }

        // 次级空间区域 ID
        return locationMap.keySet()
                .stream()
                .map(ks -> {
                    DimensionVO dimensionVO = DimensionVO.of(ks, BigDecimal.ZERO);
                    Set<String> ids = locationMap.get(ks);
                    if (ObjectUtil.isNull(ids)) {
                        log.debug("[{}] 当前区域ID为空: [{}]", methodName, ks);
                        return dimensionVO;
                    }
                    Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                            new HashSet<>(ids),
                            reportReqVO.getType(),
                            methodName
                    );
                    List<LocationDeviceRelationDO> locationDeviceRelationDOList = tp4.getT1();
                    if (CollectionUtil.isEmpty(locationDeviceRelationDOList)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 设备id
                    Set<String> deviceIds = locationDeviceRelationDOList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId)
                            .collect(Collectors.toSet());
                    if (CollectionUtil.isEmpty(deviceIds)) {
                        log.debug("[{}] 当前仪表层级({})没有设备", methodName, JSONUtil.toJsonStr(reportReqVO));
                        return dimensionVO;
                    }
                    // 产品信息
                    List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
                    if (CollectionUtil.isEmpty(productInfoList)) {
                        log.debug("[{}]设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
                        return dimensionVO;
                    }
                    // 索引名称
                    Set<String> indexNames = relationOperator.getIndexNames(productInfoList, reportReqVO.getType());
                    if (CollectionUtil.isEmpty(indexNames)) {
                        log.warn("[{}]当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
                        return dimensionVO;
                    }

                    // dimension of aggs
                    final String sumCost = "costSum";

                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                    queryWrapper.indexName(indexNames.toArray(new String[0]));
                    // get searchSourceBuilder
                    SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                    // bool 查询
                    BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                    // 二级 bool 查询
                    BoolQueryBuilder shouldQueryBuilder = QueryBuilders.boolQuery();
                    unitPriceDOList.forEach(unitPriceDO -> {
                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);
                        // script condition，should equals or condition
                        shouldQueryBuilder.should(scriptQueryBuilder);
                    });
                    // 组转条件 (scriptFilter1 or scriptFilter2)
                    boolQueryBuilder.must(shouldQueryBuilder);
                    // time range condition
                    boolQueryBuilder.must(
                            QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                    .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                    .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                    );
                    // device id list
                    boolQueryBuilder.must(
                            QueryBuilders.termsQuery(
                                    StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                    deviceIds
                            ));
                    // call this method will override the queryWrapper condition
                    searchSourceBuilder.query(boolQueryBuilder);

                    searchSourceBuilder.aggregation(AggregationBuilders
                            .sum(sumCost)
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost)))
                    );

                    // put searchSourceBuilder into EsWrapper
                    queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                    SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                    ParsedSum parsedSum = (ParsedSum) searchResponse.getAggregations().get(sumCost);
                    dimensionVO.setValue(new BigDecimal(parsedSum.getValueAsString()).setScale(2, RoundingMode.HALF_UP));
                    return dimensionVO;
                })
                .sorted(Comparator.comparing(DimensionVO::getDimension))
                .collect(Collectors.toList());
    }

    /**
     * 峰平谷分析-总量（banner）
     *
     * @param reportReqVO 条件
     * @return 区域花费排行
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTotalRespVO getElectricTypeTotal(
            LocationDeviceReportElectricTypeReqVO reportReqVO) {
        LocationDeviceReportElectricTypeTotalRespVO result = LocationDeviceReportElectricTypeTotalRespVO.ofDefaultVO();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        // 获取所有峰谷平电价
        List<UnitPriceDO> electricEffectUnitPrice = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtils.isEmpty(electricEffectUnitPrice)) {
            log.warn("当前没有生效的电价");
            return result;
        }

        // 按照电价类型分组
        Map<String, Set<UnitPriceDO>> priceMap = electricEffectUnitPrice.stream()
                .collect(Collectors.groupingBy(
                        UnitPriceDO::getName, Collectors.mapping(Function.identity(), Collectors.toSet())));
        priceMap.keySet()
                .forEach(k -> {
                    final String sumValue = "valueSum";
                    final String sumCost = "costSum";
                    Set<UnitPriceDO> unitPriceDOS = priceMap.get(k);
                    AtomicReference<BigDecimal> valueTotal = new AtomicReference<>(BigDecimal.ZERO);
                    AtomicReference<BigDecimal> costTotal = new AtomicReference<>(BigDecimal.ZERO);
                    unitPriceDOS.forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);""";
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        searchSourceBuilder.aggregation(AggregationBuilders
                                .sum(sumValue)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                        );
                        searchSourceBuilder.aggregation(AggregationBuilders
                                .sum(sumCost)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost)))
                        );

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedSum parsedSumValue = (ParsedSum) searchResponse.getAggregations().get(sumValue);
                        BigDecimal value = Optional.of(parsedSumValue.getValue())
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO);
                        valueTotal.getAndAccumulate(value, BigDecimal::add);
                        ParsedSum parsedSumCost = (ParsedSum) searchResponse.getAggregations().get(sumCost);
                        BigDecimal cost = Optional.of(parsedSumCost.getValue())
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO);
                        costTotal.getAndAccumulate(cost, BigDecimal::add);
                    });
                    result.compareAndSet(k, () -> LocationDeviceReportElectricTypeTotalRespVO
                            .ElectricTypeTotalVO.of(valueTotal.get(), costTotal.get()));
                });
        // 计算总值
        result.calculateTotal();
        return result;
    }


    /**
     * 峰平谷分析-能耗占比
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricTypeByUsageRate(LocationDeviceReportElectricTypeReqVO reportReqVO) {
        List<DimensionVO> resultList = new ArrayList<>();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return resultList;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return resultList;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return resultList;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return resultList;
        }

        // 获取所有峰谷平电价
        List<UnitPriceDO> electricEffectUnitPrice = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtils.isEmpty(electricEffectUnitPrice)) {
            log.warn("当前没有生效的电价");
            return resultList;
        }

        // 按照电价类型分组
        Map<String, Set<UnitPriceDO>> priceMap = electricEffectUnitPrice.stream()
                .collect(Collectors.groupingBy(
                        UnitPriceDO::getName, Collectors.mapping(Function.identity(), Collectors.toSet())));
        return priceMap.keySet()
                .stream()
                .map(k -> {
                    final String sumValue = "valueSum";
                    Set<UnitPriceDO> unitPriceDOS = priceMap.get(k);
                    AtomicReference<BigDecimal> valueTotal = new AtomicReference<>(BigDecimal.ZERO);
                    unitPriceDOS.forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        searchSourceBuilder.aggregation(AggregationBuilders
                                .sum(sumValue)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                        );

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedSum parsedSumValue = (ParsedSum) searchResponse.getAggregations().get(sumValue);
                        BigDecimal value = Optional.of(parsedSumValue.getValue())
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO);
                        valueTotal.getAndAccumulate(value, BigDecimal::add);
                    });
                    return DimensionVO.of(k, valueTotal.get());
                })
                .collect(Collectors.toList());
    }


    /**
     * 峰平谷分析-费用占比
     */
    @SuppressWarnings("Duplicates")
    public List<DimensionVO> getElectricTypeByCostRate(LocationDeviceReportElectricTypeReqVO reportReqVO) {
        List<DimensionVO> resultList = new ArrayList<>();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return resultList;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return resultList;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return resultList;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return resultList;
        }

        // 获取所有峰谷平电价
        List<UnitPriceDO> electricEffectUnitPrice = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtils.isEmpty(electricEffectUnitPrice)) {
            log.warn("当前没有生效的电价");
            return resultList;
        }

        // 按照电价类型分组
        Map<String, Set<UnitPriceDO>> priceMap = electricEffectUnitPrice.stream()
                .collect(Collectors.groupingBy(
                        UnitPriceDO::getName, Collectors.mapping(Function.identity(), Collectors.toSet())));
        return priceMap.keySet()
                .stream()
                .map(k -> {
                    final String sumCost = "costSum";
                    Set<UnitPriceDO> unitPriceDOS = priceMap.get(k);
                    AtomicReference<BigDecimal> costTotal = new AtomicReference<>(BigDecimal.ZERO);
                    unitPriceDOS.forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        searchSourceBuilder.aggregation(AggregationBuilders
                                .sum(sumCost)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost)))
                        );

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedSum parsedSumValue = (ParsedSum) searchResponse.getAggregations().get(sumCost);
                        BigDecimal value = Optional.of(parsedSumValue.getValue())
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO);
                        costTotal.getAndAccumulate(value, BigDecimal::add);
                    });
                    return DimensionVO.of(k, costTotal.get());
                })
                .collect(Collectors.toList());
    }

    /**
     * 峰平谷分析-能耗趋势
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTrendRespVO getElectricTypeByUsageTrend(LocationDeviceReportElectricTypeReqVO reportReqVO) {
        LocationDeviceReportElectricTypeTrendRespVO result = LocationDeviceReportElectricTypeTrendRespVO.ofDefaultVO();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        // 获取所有峰谷平电价
        List<UnitPriceDO> electricEffectUnitPrice = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtils.isEmpty(electricEffectUnitPrice)) {
            log.warn("当前没有生效的电价");
            return result;
        }

        // 按照电价类型分组
        Map<String, Set<UnitPriceDO>> priceMap = electricEffectUnitPrice.stream()
                .collect(Collectors.groupingBy(
                        UnitPriceDO::getName, Collectors.mapping(Function.identity(), Collectors.toSet())));
        priceMap.keySet()
                .forEach(k -> {
                    final String sumValue = "valueSum";
                    final String dateHist = "dateHist";
                    // 日期统计维度 map
                    Map<String, BigDecimal> dateHistMap = new LinkedHashMap<>();
                    Set<UnitPriceDO> unitPriceDOS = priceMap.get(k);
                    unitPriceDOS.forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // queryWrapper.in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        // 日期统计
                        DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                                .order(BucketOrder.key(true))
                                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                                .timeZone(ZoneId.of("Asia/Shanghai"))
                                .subAggregation(
                                        AggregationBuilders
                                                .sum(sumValue)
                                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                                )
                                .extendedBounds(new LongBounds(
                                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())
                                ));
                        searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedDateHistogram dateHistogram = (ParsedDateHistogram) searchResponse.getAggregations().get(dateHist);
                        // 桶计算
                        dateHistogram.getBuckets()
                                .forEach(bucket -> addBigDecimal(dateHistMap,
                                        ((ZonedDateTime) bucket.getKey())
                                                .withZoneSameInstant(ZoneId.of("UTC+8"))
                                                .toLocalDateTime()
                                                .format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter()),
                                        Optional.ofNullable((ParsedSum) bucket.getAggregations().get(sumValue))
                                                .map(ParsedSum::getValue)
                                                .map(BigDecimal::valueOf)
                                                .orElse(BigDecimal.ZERO)));
                    });
                    // 填充对应数值
                    result.compareAndSet(k, () -> dateHistMap.keySet()
                            .stream()
                            .map(_k -> DimensionVO.of(_k, dateHistMap.getOrDefault(_k, BigDecimal.ZERO)))
                            .collect(Collectors.toList()));
                });
        return result;
    }

    /**
     * 对现有的 map 进行累加和
     *
     * @param map 已知 map
     * @param key key
     * @param val 待相加的值
     */
    private void addBigDecimal(Map<String, BigDecimal> map, String key, BigDecimal val) {
        if (null == val) {
            map.putIfAbsent(key, BigDecimal.ZERO);
        } else {
            map.merge(key, val, BigDecimal::add);
        }
    }

    /**
     * 峰平谷分析-费用趋势
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTrendRespVO getElectricTypeByCostTrend(LocationDeviceReportElectricTypeReqVO reportReqVO) {
        LocationDeviceReportElectricTypeTrendRespVO result = LocationDeviceReportElectricTypeTrendRespVO.ofDefaultVO();

        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> tp4 = before(
                reportReqVO.getLocationId(), reportReqVO.getType(), methodName);
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = tp4.getT1();
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}] 当前区域层级[{}]没有类型[{}]设备", methodName, reportReqVO.getLocationId(), reportReqVO.getType());
            return result;
        }
        // 获取设备 id
        Set<String> deviceIds = tp4.getT2();
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}] 设备列表转换失败: [{}]", methodName, deviceIds);
            return result;
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = tp4.getT3();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}] 设备产品信息不存在: [{}]", methodName, JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        // 索引名称
        Set<String> indexNames = tp4.getT4();
        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}] 当前索引为空: [{}]", methodName, JSONObject.toJSONString(deviceIds));
            return result;
        }

        // 获取所有峰谷平电价
        List<UnitPriceDO> electricEffectUnitPrice = unitPriceService.getElectricEffectUnitPrice();
        if (CollectionUtils.isEmpty(electricEffectUnitPrice)) {
            log.warn("当前没有生效的电价");
            return result;
        }

        // 按照电价类型分组
        Map<String, Set<UnitPriceDO>> priceMap = electricEffectUnitPrice.stream()
                .collect(Collectors.groupingBy(
                        UnitPriceDO::getName, Collectors.mapping(Function.identity(), Collectors.toSet())));
        priceMap.keySet()
                .forEach(k -> {
                    final String sumCost = "costSum";
                    final String dateHist = "dateHist";
                    // 日期统计维度 map
                    Map<String, BigDecimal> dateHistMap = new LinkedHashMap<>();
                    // final String sumCost = "costSum";
                    Set<UnitPriceDO> unitPriceDOS = priceMap.get(k);
                    // AtomicReference<BigDecimal> valueTotal = new AtomicReference<>(BigDecimal.ZERO);
                    // AtomicReference<BigDecimal> costTotal = new AtomicReference<>(BigDecimal.ZERO);
                    unitPriceDOS.forEach(unitPriceDO -> {
                        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
                        queryWrapper.indexName(indexNames.toArray(new String[0]));
                        // get searchSourceBuilder
                        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

                        // filter condition
                        String filterScript = """
                                def timestamp = doc['timestamp'].value.millis;
                                def zdt = java.time.ZonedDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), java.time.ZoneId.of('Asia/Shanghai'));
                                def time = zdt.toLocalTime();
                                def startTime = java.time.LocalTime.parse(params.startTime);
                                def endTime = java.time.LocalTime.parse(params.endTime);
                                def currentTime = java.time.LocalTime.of(time.hour, time.minute, time.second);
                                return currentTime.isAfter(startTime) && currentTime.isBefore(endTime);
                                """;
                        // param of fill into filterScript
                        Map<String, Object> params = new HashMap<>();
                        params.put("startTime", unitPriceDO.getStartDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        params.put("endTime", unitPriceDO.getEndDate().toInstant().atZone(ZoneId.of("Asia/Shanghai")).toLocalTime());
                        Script filter = new Script(ScriptType.INLINE, "painless", filterScript, params);
                        ScriptQueryBuilder scriptQueryBuilder = QueryBuilders.scriptQuery(filter);

                        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
                        // script condition
                        boolQueryBuilder.must(scriptQueryBuilder);
                        // time range condition
                        boolQueryBuilder.must(
                                QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                                        .from(LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()))
                                        .to(LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                        );
                        // device id list
                        boolQueryBuilder.must(
                                QueryBuilders.termsQuery(
                                        StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)),
                                        deviceIds
                                ));
                        // call this method will override the queryWrapper condition
                        searchSourceBuilder.query(boolQueryBuilder);

                        // 日期统计
                        DateHistogramAggregationBuilder dateHistogramAggregationBuilder = AggregationBuilders.dateHistogram(dateHist)
                                .field(FieldUtils.val(ElectricMeterDocument::getTimestamp))
                                .order(BucketOrder.key(true))
                                .calendarInterval(CalUtils.getDateHistogramInterval(reportReqVO.getInterval()))
                                .timeZone(ZoneId.of("Asia/Shanghai"))
                                .subAggregation(
                                        AggregationBuilders
                                                .sum(sumCost)
                                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                                )
                                .extendedBounds(new LongBounds(
                                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())
                                ));
                        searchSourceBuilder.aggregation(dateHistogramAggregationBuilder);

                        // put searchSourceBuilder into EsWrapper
                        queryWrapper.setSearchSourceBuilder(searchSourceBuilder);

                        SearchResponse searchResponse = electricMeterMapper.search(queryWrapper);
                        // handle , convert and return result
                        ParsedDateHistogram dateHistogram = (ParsedDateHistogram) searchResponse.getAggregations().get(dateHist);
                        // 桶计算
                        dateHistogram.getBuckets()
                                .forEach(bucket -> addBigDecimal(dateHistMap,
                                        ((ZonedDateTime) bucket.getKey())
                                                .withZoneSameInstant(ZoneId.of("UTC+8"))
                                                .toLocalDateTime()
                                                .format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter()),
                                        Optional.ofNullable((ParsedSum) bucket.getAggregations().get(sumCost))
                                                .map(ParsedSum::getValue)
                                                .map(BigDecimal::valueOf)
                                                .orElse(BigDecimal.ZERO)));
                    });
                    // 填充对应数值
                    result.compareAndSet(k, () -> dateHistMap.keySet()
                            .stream()
                            .map(_k -> DimensionVO.of(_k, dateHistMap.getOrDefault(_k, BigDecimal.ZERO)))
                            .collect(Collectors.toList()));
                });
        return result;
    }

    /**
     * 格式化 BigDecimal 格式(保留两位小数)
     *
     * @param decimal 数值
     * @return #。##
     */
    private BigDecimal formatBigDecimal(BigDecimal decimal) {
        return Optional.ofNullable(decimal)
                .map(d -> d.setScale(2, RoundingMode.HALF_UP))
                .orElse(BigDecimal.ZERO);
    }

    /**
     * 将集合转换成 set
     *
     * @param from     集合
     * @param function 键值获取
     * @param <T>      待转换集合的数据类型
     * @param <U>      转换后 set 的数据类型
     * @return set
     */
    public <T, U> Set<U> convertSet(Collection<T> from, Function<T, U> function) {
        return com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet(from, function);
    }

    /**
     * @see this#before(Long id, Integer type, String logPrefix)
     */
    public Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> before(
            @Valid @NotNull String locationId, Integer type) {
        return before(locationId, type, null);
    }

    /**
     * 准备前置条件
     *
     * @param locationId 区域id
     * @param methodName 方法名(日志打印)
     * @param type       能源类型
     * @return 当前区域与设备的关系，关联的设备ID，产品信息，es索引名称
     */
    public Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> before(
            @Valid @NotNull String locationId, Integer type, String methodName) {
        String logPrefix = Optional.ofNullable(methodName).filter(StrUtil::isNotBlank).orElse("before");
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(locationId, type);
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}}] 当前区域层级[{}]没有设备", logPrefix, locationId);
            return Tuples.of(List.of(), Set.of(), List.of(), Set.of());
        }
        // 获取设备 id
        Set<String> deviceIds = convertSet(locationDeviceRelations, LocationDeviceRelationDO::getDeviceId);
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}}] 设备列表转换失败: [{}]", logPrefix, deviceIds);
            return Tuples.of(locationDeviceRelations, Set.of(), List.of(), Set.of());
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}}] 设备产品信息不存在: [{}]", logPrefix, JSONUtil.toJsonStr(deviceIds));
            return Tuples.of(locationDeviceRelations, deviceIds, List.of(), Set.of());
        }

        // 索引名称
        Set<String> indexNames = relationOperator.getIndexNames(productInfoList, type);

        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}}] 当前索引为空: [{}]", logPrefix, JSONObject.toJSONString(deviceIds));
            return Tuples.of(locationDeviceRelations, deviceIds, productInfoList, null);
        }

        return Tuples.of(locationDeviceRelations, deviceIds, productInfoList, indexNames);
    }

    /**
     * 准备前置条件
     *
     * @param ids 区域id
     * @param methodName 方法名(日志打印)
     * @param type       能源类型
     * @return 当前区域与设备的关系，关联的设备ID，产品信息，es索引名称
     */
    private Tuple4<List<LocationDeviceRelationDO>, Set<String>, List<DeviceProductInfoDTO>, Set<String>> before(
            @Valid @NotNull Collection<String> ids, Integer type, String methodName
    ) {
        String logPrefix = Optional.ofNullable(methodName)
                .filter(StrUtil::isNotBlank)
                .orElse(Thread.currentThread().getStackTrace()[1].getMethodName());
        // 只需要统计当前区域下的所有设备即可
        List<LocationDeviceRelationDO> locationDeviceRelations = relationOperator.getLocationDeviceRelations(ids, type);
        if (CollUtil.isEmpty(locationDeviceRelations)) {
            log.debug("[{}}] 当前区域层级[{}]没有设备", logPrefix, ids);
            return Tuples.of(List.of(), Set.of(), List.of(), Set.of());
        }
        // 获取设备 id
        Set<String> deviceIds = convertSet(locationDeviceRelations, LocationDeviceRelationDO::getDeviceId);
        if (CollUtil.isEmpty(deviceIds)) {
            log.debug("[{}}] 设备列表转换失败: [{}]", logPrefix, deviceIds);
            return Tuples.of(locationDeviceRelations, Set.of(), List.of(), Set.of());
        }
        // 获取设备产品信息
        List<DeviceProductInfoDTO> productInfoList = relationOperator.getProductInfos(deviceIds);
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.debug("[{}}] 设备产品信息不存在: [{}]", logPrefix, JSONUtil.toJsonStr(deviceIds));
            return Tuples.of(locationDeviceRelations, deviceIds, List.of(), Set.of());
        }

        // 索引名称
        Set<String> indexNames = relationOperator.getIndexNames(productInfoList, type);

        if (CollectionUtil.isEmpty(indexNames)) {
            log.debug("[{}}] 当前索引为空: [{}]", logPrefix, JSONObject.toJSONString(deviceIds));
            return Tuples.of(locationDeviceRelations, deviceIds, productInfoList, Set.of());
        }

        return Tuples.of(locationDeviceRelations, deviceIds, productInfoList, indexNames);
    }
}
