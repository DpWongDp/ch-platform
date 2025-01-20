package com.sn.platform.module.energy.service.subitemdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationAggsRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceReportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceReportRespVO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.service.subitemlevel.SubitemLevelService;
import com.sn.platform.module.energy.utils.CalUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.util.Asserts;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.AggregatorFactories;
import org.elasticsearch.search.aggregations.BucketOrder;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.aggregations.metrics.ParsedTopHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <h1>分项用能报表服务</h1>
 * 没必要写接口。
 *
 * @author laona
 * @since 2024-05-31
 */
@Slf4j
@Service
public class SubitemDeviceReportService {
    
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private SubitemLevelService levelService;
    @Resource
    private SubitemDeviceRelationService relationService;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    
    /**
     * 固定 banner
     */
    @SuppressWarnings("Duplicates")
    public SubitemDeviceBannerRespVO getFixedBanner(SubitemDeviceReportReqVO reportReqVO) {
        SubitemDeviceBannerRespVO result = SubitemDeviceBannerRespVO.of();
        // 当前分项节点数据
        SubitemLevelDO rootLevelDO = levelService.getSubitemLevel(reportReqVO.getId());
        if (ObjectUtil.isNull(rootLevelDO)) {
            log.warn("分项用能不存在: [{}]", reportReqVO.getId());
            return result;
        }
        // 隶属旗下的分项节点数据
        List<SubitemLevelDO> childrenLevelDO = levelService.getSubitemLevelListByParentId(rootLevelDO.getId());
        if (CollectionUtil.isEmpty(childrenLevelDO)) {
            log.warn("隶属旗下的分项没有节点数据: [{}]", reportReqVO.getId());
            return result;
        }
        Set<Long> subitemIds = childrenLevelDO.stream()
                .map(SubitemLevelDO::getId)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(subitemIds)) {
            log.warn("隶属旗下的分项获取 deviceI d错误");
            return result;
        }
        // 分项绑定设备信息
        List<SubitemDeviceRelationDO> subitemDeviceRelationDOList
                = relationService.getAllSubitemDeviceRelationListBySubitemIds(subitemIds, reportReqVO.getEnergyType());
        if (CollectionUtil.isEmpty(subitemDeviceRelationDOList)) {
            log.warn("没有绑定关系");
            return result;
        }
        // 绑定的所有设备
        Set<String> deviceIds = subitemDeviceRelationDOList.stream()
                .map(SubitemDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet());
        CommonResult<List<DeviceProductInfoDTO>> productInfoCommonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        List<DeviceProductInfoDTO> productInfoList = productInfoCommonResult.getData();
        if (CollectionUtil.isEmpty(productInfoList)) {
            log.warn("设备产品信息不存在: [{}]", JSONUtil.toJsonStr(deviceIds));
            return result;
        }
        
        // 索引名称
        Set<String> indexNames = productInfoList.stream()
                .map(pro -> String.valueOf(pro.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            log.warn("当前索引为空: [{}]", JSONObject.toJSONString(deviceIds));
            return result;
        }
        
        final String valueSumKey = "valueSum";
        
        // 统计维度：昨天用量
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexNames.toArray(new String[0]));
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(yesterday[0]), LocalDateTimeUtils.getTimestamp(yesterday[1]));
        yesterdayWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        yesterdayWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse yesterdayResponse = electricMeterMapper.search(yesterdayWrapper);
        
        result.setYesterdayTotal(BigDecimal.valueOf(((ParsedSum) yesterdayResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));
        
        // 统计维度：今天用量
        LocalDateTime[] today = LocalDateTimeUtils.today();
        LambdaEsQueryWrapper<ElectricMeterDocument> todayWrapper = new LambdaEsQueryWrapper<>();
        todayWrapper.indexName(indexNames.toArray(new String[0]));
        todayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]));
        todayWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        todayWrapper.sum(ElectricMeterDocument::getValue);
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
                LocalDateTimeUtils.getTimestamp(lastMonth[0]), LocalDateTimeUtils.getTimestamp(lastMonth[1]));
        lastMonthWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        lastMonthWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse lastMonthResponse = electricMeterMapper.search(lastMonthWrapper);
        result.setLastMonthTotal(BigDecimal.valueOf(((ParsedSum) lastMonthResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));
        
        // 统计维度：当月用量
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        LambdaEsQueryWrapper<ElectricMeterDocument> thisMonthWrapper = new LambdaEsQueryWrapper<>();
        thisMonthWrapper.indexName(indexNames.toArray(new String[0]));
        thisMonthWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(thisMonth[0]), LocalDateTimeUtils.getTimestamp(thisMonth[1]));
        thisMonthWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        thisMonthWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse thisMonthResponse = electricMeterMapper.search(thisMonthWrapper);
        result.setCurrentMonthTotal(BigDecimal.valueOf(((ParsedSum) thisMonthResponse.getAggregations().get(valueSumKey)).getValue())
                .setScale(2, RoundingMode.HALF_UP));
        
        // 统计维度：月环比
        result.setMonthQOQ(CalUtils.calculateQOQ(result.getLastMonthTotal(), result.getCurrentMonthTotal(), 2));
        
        return result;
    }
    
    /**
     * 获取统计数据列表
     */
    @SuppressWarnings("Duplicates")
    public SubitemDeviceRelationAggsRespVO getDataList(SubitemDeviceReportReqVO reportReqVO) {
        SubitemDeviceRelationAggsRespVO result = SubitemDeviceRelationAggsRespVO.of();
        
        Asserts.notNull(reportReqVO, "POST 参数不能为空");
        Asserts.notNull(reportReqVO.getId(), "参数[id]不能为空");
        Asserts.notNull(reportReqVO.getInterval(), "参数[interval]不能为空");
        Asserts.notNull(reportReqVO.getStartTime(), "参数[startTime]不能为空");
        Asserts.notNull(reportReqVO.getEndTime(), "参数[endTime]不能为空");
        
        // 隶属旗下的分项节点数据
        List<SubitemLevelDO> childrenLevelDO = levelService.getSubitemLevelListByParentId(reportReqVO.getId());
        if (CollectionUtil.isEmpty(childrenLevelDO)) {
            log.warn("隶属旗下的分项没有节点数据: [{}]", reportReqVO.getId());
            return result;
        }
        
        Set<Long> childrenLevelIds = childrenLevelDO.stream().map(SubitemLevelDO::getId).collect(Collectors.toSet());
        
        // 根节点
        SubitemLevelDO rootLevelDO = levelService.getSubitemLevel(reportReqVO.getId());
        // 分项绑定设备信息
        List<SubitemDeviceRelationDO> subitemDeviceRelationDOList
                = relationService.getAllSubitemDeviceRelationListBySubitemIds(childrenLevelIds, reportReqVO.getEnergyType());
        if (CollectionUtil.isEmpty(subitemDeviceRelationDOList)) {
            log.warn("没有绑定关系");
            return result;
        }
        // 绑定的所有设备
        Set<String> deviceIds = subitemDeviceRelationDOList.stream()
                .map(SubitemDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(deviceIds)) {
            log.warn("没有绑定设备: [{}]", reportReqVO.getId());
            return result;
        }
        // 通过 deviceId 获取产品信息
        CommonResult<List<DeviceProductInfoDTO>> productInfoByDeviceIds = deviceApi.getProductInfoByDeviceIds(deviceIds);
        List<DeviceProductInfoDTO> productInfoDTOS = productInfoByDeviceIds.getData();
        // 索引名称列表
        Set<String> indexNames = productInfoDTOS.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
        
        if (CollectionUtil.isEmpty(indexNames)) {
            log.warn("当前索引为空: [{}]", JSONObject.toJSONString(deviceIds));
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
        queryWrapper.between(
                        ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime())
                )
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds);
        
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
        log.debug("total 总花销: [{}]", allCost);
        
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
        result.setTotal(allValue);
        log.debug("total 总用量: [{}]", allValue);
        
        ParsedDateHistogram dateHistogram = searchResponse.getAggregations().get(dateHist);
        DateTimeFormatter formatter = CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter();
        
        List<SubitemDeviceReportRespVO> dataList = dateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = (dh.getDocCount() == 0) ? BigDecimal.ZERO
                            : BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(sumValue)).getValue());
                    BigDecimal _cost = BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(sumCost)).getValue());
                    SearchHits searchHits = ((ParsedTopHits) (dh.getAggregations().get(maxTimestamp))).getHits();
                    BigDecimal _total = BigDecimal.ZERO;
                    if (ObjectUtils.isNotNull(searchHits.getTotalHits()) && searchHits.getTotalHits().value > 0) {
                        _total = BigDecimal.valueOf(
                                Optional.ofNullable(searchHits.getAt(0))
                                        .map(SearchHit::getSourceAsMap)
                                        .map(m -> m.get(FieldUtils.val(ElectricMeterDocument::getTotal)))
                                        .map(t -> Double.parseDouble(String.valueOf(t)))
                                        .orElse(0D));
                    }
                    return SubitemDeviceReportRespVO.of(
                            rootLevelDO.getName(),
                            _time,
                            _total,
                            formatBigDecimal(_value),
                            formatBigDecimal(_cost),
                            CalUtils.calculateRate(_value, allValue, 2),
                            CalUtils.calculateRate(_cost, allCost, 2));
                })
                .collect(Collectors.toList());
        
        // 去年趋势
        LambdaEsQueryWrapper<ElectricMeterDocument> lastYearTrendQueryWrapper = new LambdaEsQueryWrapper<>();
        lastYearTrendQueryWrapper.indexName(indexNames.toArray(new String[0]));
        lastYearTrendQueryWrapper.between(
                        ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime().plusYears(-1)),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime().plusYears(-1))
                )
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
        
        List<SubitemDeviceRelationAggsRespVO.Dimension> lastYearTrend = lastDateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = CollectionUtil.isEmpty(dh.getAggregations()) ? BigDecimal.ZERO
                            : BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(lastYearSumValue)).getValue());
                    return SubitemDeviceRelationAggsRespVO.Dimension.of(_time, _value);
                })
                .collect(Collectors.toList());
        
        result.setStatisticTime(
                reportReqVO.getStartTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter())
                        .concat(" ~ ")
                        .concat(reportReqVO.getEndTime().format(CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter()))
        );
        result.setList(dataList);
        result.setLastYearTrend(lastYearTrend);
        return result;
    }
    
    /**
     * 格式化 BigDecimal 格式(保留两位小数)
     * @param decimal 数值
     * @return #。##
     */
    private BigDecimal formatBigDecimal(BigDecimal decimal) {
        return Optional.ofNullable(decimal)
                .map(d -> d.setScale(2, RoundingMode.HALF_UP))
                .orElse(BigDecimal.ZERO);
    }
}
