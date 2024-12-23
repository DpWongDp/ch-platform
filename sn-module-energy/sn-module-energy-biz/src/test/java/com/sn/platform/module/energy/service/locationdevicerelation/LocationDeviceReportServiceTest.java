package com.sn.platform.module.energy.service.locationdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelExportReqVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationExportReqVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.devicelevel.DeviceLevelService;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.util.Asserts;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.AggregatorFactories;
import org.elasticsearch.search.aggregations.BucketOrder;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.aggregations.metrics.ParsedTopHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author laona
 * @since 2024-05-20
 */
@Slf4j
@SpringBootTest
class LocationDeviceReportServiceTest {
    
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private ProductDeviceRelationService productDeviceRelationService;
    @Resource
    private LocationDeviceRelationService locationDeviceRelationService;
    @Resource
    private DeviceLevelService deviceLevelService;
    @Resource
    private DeviceApi deviceApi;
    
    @Test
    void testAggsOnToday() {
        ProductDeviceRelationExportReqVO exportReqVO = new ProductDeviceRelationExportReqVO();
        exportReqVO.setType(1);
        exportReqVO.setId(157L);
        List<ProductDeviceRelationDO> productDeviceRelationList = productDeviceRelationService.getProductDeviceRelationList(exportReqVO);
        
        Set<String> deviceIds = productDeviceRelationList.stream().map(ProductDeviceRelationDO::getDeviceId).collect(Collectors.toSet());
        CommonResult<List<DeviceProductInfoDTO>> productInfoCommonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        List<DeviceProductInfoDTO> productInfoList = productInfoCommonResult.getCheckedData();

        LocalDateTime[] today = LocalDateTimeUtils.today();

        Set<String> indexNames = productInfoList.stream()
                .map(pro -> String.valueOf(pro.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(indexNames)){
            return;
        }
        // String indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get("1");
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexNames.toArray(new String[0]));
        // 昨天
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(today[0]),
                LocalDateTimeUtils.getTimestamp(today[1]));
        yesterdayWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        yesterdayWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse searchResponse = electricMeterMapper.search(yesterdayWrapper);
        log.info("SearchResponse = [{}]", JSONObject.toJSONString(searchResponse));
        long total = searchResponse.getHits().getTotalHits().value;
    }
    
    
    @Test
    void testAggsOnLastMonth() {
        LocationDeviceRelationExportReqVO relationExportReqVO = new LocationDeviceRelationExportReqVO();
        relationExportReqVO.setType(2);
        List<LocationDeviceRelationDO> relationList = locationDeviceRelationService.getLocationDeviceRelationList(relationExportReqVO);
        
        Set<String> deviceIds = relationList.stream()
                .map(LocationDeviceRelationDO::getDeviceId)
                .map(String::valueOf)
                .collect(Collectors.toSet());
        // CommonResult<List<DeviceProductInfoDTO>> productInfoCommonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        // List<DeviceProductInfoDTO> productInfoList = productInfoCommonResult.getCheckedData();
        //
        LocalDateTime[] currentMonth = LocalDateTimeUtils.currentMonth(LocalDateTime.now());
        String indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get("1");
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexName);
        yesterdayWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        // 今天昨天
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(currentMonth[0]),
                LocalDateTimeUtils.getTimestamp(currentMonth[1]));
        yesterdayWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse searchResponse = electricMeterMapper.search(yesterdayWrapper);
        log.info("SearchResponse = [{}]", JSONObject.toJSONString(searchResponse));
        long total = searchResponse.getHits().getTotalHits().value;
    }
    
    @Test
    void testAggOnTodayByDeviceLevel() {
        LocationDeviceBannerRespVO result = LocationDeviceBannerRespVO.of();
        
        DeviceLevelExportReqVO exportReqVO = new DeviceLevelExportReqVO();
        exportReqVO.setType(EnergyTypeConstants.ELECT.getKey());
        exportReqVO.setParentId(0L);
        Asserts.notNull(exportReqVO, "POST 参数不能为空");
        Asserts.notNull(exportReqVO.getParentId(), "参数[parentId]不能为空");
        Asserts.notNull(exportReqVO.getType(), "参数[type]不能为空");
        
        List<DeviceLevelDO> deviceLevelList = deviceLevelService.getDeviceLevelList(exportReqVO);
        if (CollectionUtil.isEmpty(deviceLevelList)) {
            log.warn("当前仪表层级({})没有设备", exportReqVO.getParentId());
            return;
        }
        
        Set<String> deviceIds = deviceLevelList.stream().map(DeviceLevelDO::getDeviceId).collect(Collectors.toSet());
        log.warn("当前设备ID : [{}]", JSONUtil.toJsonStr(deviceIds));
        CommonResult<List<DeviceProductInfoDTO>> productInfoCommonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        List<DeviceProductInfoDTO> productInfoList = productInfoCommonResult.getCheckedData();
        
        LocalDateTime[] today = LocalDateTimeUtils.today();
        
        Set<String> indexNames = productInfoList.stream()
                .map(pro -> String.valueOf(pro.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            log.warn("当前索引为空: [{}]", JSONObject.toJSONString(deviceIds));
            return;
        }
        
        log.warn("带查询的所有索引: [{}]", JSONUtil.toJsonStr(indexNames));
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexNames.toArray(new String[0]));
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]));
        yesterdayWrapper.in(ElectricMeterDocument::getDeviceId,
                deviceIds.stream().map(String::valueOf).collect(Collectors.toList()));
        yesterdayWrapper.sum(ElectricMeterDocument::getValue);
        SearchResponse searchResponse = electricMeterMapper.search(yesterdayWrapper);
        log.info("ES 查询结果: [{}]", JSONObject.toJSONString(searchResponse));
        ParsedSum parsedSum = searchResponse.getAggregations().get("valueSum");
        log.info("获取统计结果: [{}]", parsedSum.getValue());
    }
    
    @SuppressWarnings("Duplicates")
    @Test
    void test_AggsIntervalByMix() {
        
        final String aggsName = "date_hist";
        final String sumValue = "sum_value";
        final String sumCost = "sum_cost";
        final String topTotal = "top_cost";
        Set<String> indexNames = Collections.singleton(
                ElectricMeterMapper.getAndFormatIndexNameAlias.get(String.valueOf(64)));
        
        LocalDateTime[] today = LocalDateTimeUtils.today();
        LambdaEsQueryWrapper<ElectricMeterDocument> todayWrapper = new LambdaEsQueryWrapper<>();
        todayWrapper.indexName(indexNames.toArray(new String[0]));
        todayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]));
        
        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(todayWrapper);
        DateHistogramAggregationBuilder dateHis = AggregationBuilders.dateHistogram(aggsName)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                .order(BucketOrder.key(true))
                .calendarInterval(DateHistogramInterval.HOUR)
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .subAggregation(
                        AggregationBuilders.sum(sumValue)
                                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                )
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1])));
        searchSourceBuilder.aggregation(dateHis);
        todayWrapper.setSearchSourceBuilder(searchSourceBuilder);
        
        SearchResponse response = electricMeterMapper.search(todayWrapper);
        ParsedDateHistogram dateHistogram = response.getAggregations().get(aggsName);
        dateHistogram.getBuckets()
                .forEach(b -> {
                    log.info(JSONUtil.toJsonStr(b));
                    log.info(
                            "key: [{}], sum(value): [{}]",
                            ((ZonedDateTime) b.getKey())
                                    .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                                    .toLocalDateTime()
                                    // .atZone(ZoneId.of("Asia/Shanghai"))
                                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                            ((ParsedSum) b.getAggregations().get(sumValue)).getValue());
                        }
                );
    }
    
    
    @SuppressWarnings("Duplicates")
    @Test
    void test_AggsIntervalByMix2() {
        
        final String aggsName = "date_hist";
        final String sumValue = "sum_value";
        final String sumCost = "sum_cost";
        final String maxTimestamp = "max_timestamp";
        Set<String> indexNames = Collections.singleton(
                ElectricMeterMapper.getAndFormatIndexNameAlias.get(String.valueOf(64)));
        
        LocalDateTime[] today = LocalDateTimeUtils.today();
        LambdaEsQueryWrapper<ElectricMeterDocument> todayWrapper = new LambdaEsQueryWrapper<>();
        todayWrapper.indexName(indexNames.toArray(new String[0]));
        todayWrapper.between(ElectricMeterDocument::getTimestamp,
                LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]));
        
        SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(todayWrapper);
        
        AggregatorFactories.Builder subAggregations = new AggregatorFactories.Builder();
        subAggregations.addAggregator(AggregationBuilders.sum(sumValue)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue))));
        subAggregations.addAggregator(AggregationBuilders.sum(sumCost)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCost))));
        subAggregations.addAggregator(AggregationBuilders.topHits(maxTimestamp)
                        .sort(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)), SortOrder.DESC)
                        .size(1));
        DateHistogramAggregationBuilder dateHis = AggregationBuilders.dateHistogram(aggsName)
                .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getTimestamp)))
                .order(BucketOrder.key(true))
                .calendarInterval(DateHistogramInterval.HOUR)
                .timeZone(ZoneId.of("Asia/Shanghai"))
                .subAggregations(subAggregations)
                .extendedBounds(new LongBounds(
                        LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1])));
        searchSourceBuilder.aggregation(dateHis);
        todayWrapper.setSearchSourceBuilder(searchSourceBuilder);
        
        SearchResponse response = electricMeterMapper.search(todayWrapper);
        ParsedDateHistogram dateHistogram = response.getAggregations().get(aggsName);
        dateHistogram.getBuckets()
                .forEach(b -> {
                            // log.info(JSONUtil.toJsonStr(b));
                            log.info(
                                    "key: [{}], sum(value): [{}], latestTotal: [{}], sumCost: [{}]",
                                    ((ZonedDateTime) b.getKey())
                                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                                            .toLocalDateTime()
                                            // .atZone(ZoneId.of("Asia/Shanghai"))
                                            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                                    ((ParsedSum) b.getAggregations().get(sumValue)).getValue(),
                                    ((ParsedTopHits) ((ParsedDateHistogram)response.getAggregations().get(aggsName)).getBuckets()
                                            .get(0)
                                            .getAggregations()
                                            .get(maxTimestamp))
                                            .getHits()
                                            .getAt(0)
                                            .getSourceAsMap()
                                            .get(FieldUtils.val(ElectricMeterDocument::getTotal)),
                                    ((ParsedSum) b.getAggregations().get(sumCost)).getValue()
                            );
                });
        
        LambdaEsQueryWrapper<ElectricMeterDocument> allCostQueryWrapper = new LambdaEsQueryWrapper<>();
        allCostQueryWrapper.indexName(indexNames.toArray(new String[0]));
        allCostQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]))
                .sum(FieldUtils.val(ElectricMeterDocument::getCost));
        SearchResponse searchResponseTotal = electricMeterMapper.search(allCostQueryWrapper);
        BigDecimal allCost = BigDecimal.valueOf(((ParsedSum) searchResponseTotal.getAggregations().get("costSum")).getValue());
        log.info("total 总花销: [{}]", allCost);
        
        
        LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
        allValueQueryWrapper.indexName(indexNames.toArray(new String[0]));
        allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(today[0]), LocalDateTimeUtils.getTimestamp(today[1]))
                .sum(FieldUtils.val(ElectricMeterDocument::getValue));
        SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
        BigDecimal allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue());
        log.info("total 总用量: [{}]", allValue);
        
        // SearchResponse searchResponseAgg = electricMeterMapper.search(todayWrapperSumAgg);
    }
}