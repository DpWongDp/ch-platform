package com.sn.platform.module.energy.service.productdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryAndDeviceReqDTO;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRespDTO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportDataRespVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportReqVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportRespVO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.utils.CalUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.util.Asserts;
import org.dromara.easyes.common.utils.CollectionUtils;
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
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <h1>设备用能服务</h1>
 * 没必要写接口，冗余。本来就是单独一层。
 *
 * @author laona
 * @since 2024-05-21
 */
@Slf4j
@Service
@SuppressWarnings("Duplicates")
public class ProductDeviceRelationReportService {
    
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private ProductCategoryApi productCategoryApi;
    @Resource
    private ProductDeviceRelationService productDeviceRelationService;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    @Lazy
    private EsUtils esUtils;
    
    @SuppressWarnings("Duplicates")
    public ProductDeviceBannerRespVO getFixedBanner(ProductDeviceReportReqVO reportReqVO) {
        
        Asserts.notNull(reportReqVO, "参数不能为空");
        Asserts.notBlank(reportReqVO.getCode(), "参数[code]不能为空");
        Asserts.notNull(reportReqVO.getEnergyType(), "参数[energyType]不能为空");
        Asserts.notNull(reportReqVO.getCategoryType(), "参数[categoryType]不能为空");
        
        ProductDeviceBannerRespVO result = ProductDeviceBannerRespVO.of();
        
        // 编码
        List<ProductDeviceRespDTO> subCategoryCodeList = getSubCategoryCodeList(
                reportReqVO.getCode(), reportReqVO.getCategoryType());
        if (CollectionUtil.isEmpty(subCategoryCodeList)) {
            log.warn("当前数据子集为空: [{}]", JSONUtil.toJsonStr(reportReqVO));
            return result;
        }
        // 设备或者分类 ID
        Map<Long, Integer> productParentMap = subCategoryCodeList
                .stream()
                .collect(Collectors.toMap(ProductDeviceRespDTO::getProductOrDeviceId, ProductDeviceRespDTO::getType,
                        (oldVal, newVal) -> newVal));
        if (CollectionUtils.isEmpty(productParentMap)) {
            log.warn("当前路径下, 产品分类 or 设备分类都为空: [{}]", reportReqVO.getCode());
            return result;
        }
        // 设备用能绑定关系列表
        LambdaQueryWrapper<ProductDeviceRelationDO> wrapper = Wrappers.lambdaQuery();
        productParentMap.forEach( (k, v) -> {
            wrapper.or(con -> {
                con.eq(ProductDeviceRelationDO::getProductId, k);
                con.eq(ProductDeviceRelationDO::getType, v);
            });
        });
        List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService
                .getBaseMapper()
                .selectList(wrapper);
        if (CollectionUtil.isEmpty(productDeviceRelationDOList)) {
            log.warn("设备用能绑定关系列表为空: [{}]", JSONUtil.toJsonStr(productParentMap));
            return result;
        }
        // 所有关联的设备 ID
        Set<Long> deviceIds = productDeviceRelationDOList.stream()
                .map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(deviceIds)) {
            log.warn("所有关联的设备 ID 为空: [{}]", JSONUtil.toJsonStr(productDeviceRelationDOList));
            return result;
        }
        List<DeviceProductInfoDTO> productInfoDTOList = getDeviceProductInfo(deviceIds);
        if (CollectionUtil.isEmpty(productInfoDTOList)) {
            log.warn("设备所属产品信息为空: [{}]", JSONUtil.toJsonStr(productInfoDTOList));
            return result;
        }
        // 索引名称列表
        Set<String> indexNames = productInfoDTOList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
        // 检查 ES 是否存在当前索引
        indexNames = indexNames.stream().filter(electricMeterMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            log.warn("索引名称列表为空: [{}]", JSONUtil.toJsonStr(productDeviceRelationDOList));
            return result;
        }
        // aggs key
        final String valueSumKey = "valueSum";
        
        // 统计维度：昨天用量
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        BigDecimal yesterdayTotal = getTotal(
                LocalDateTimeUtils.getTimestamp(yesterday[0]),
                LocalDateTimeUtils.getTimestamp(yesterday[1]),
                indexNames,
                deviceIds,
                FieldUtils.val(ElectricMeterDocument::getValue),
                valueSumKey
        );
        result.setYesterdayTotal(yesterdayTotal);
        
        // 统计维度：今天用量
        LocalDateTime[] today = LocalDateTimeUtils.today();
        BigDecimal todayTotal = getTotal(
                LocalDateTimeUtils.getTimestamp(today[0]),
                LocalDateTimeUtils.getTimestamp(today[1]),
                indexNames,
                deviceIds,
                FieldUtils.val(ElectricMeterDocument::getValue),
                valueSumKey
        );
        result.setTodayTotal(todayTotal);
        
        // 统计维度：日环比
        result.setDayQOQ(CalUtils.calculateQOQ(result.getYesterdayTotal(), result.getTodayTotal(), 2));
        
        // 统计维度：上月用量
        LocalDateTime[] lastMonth = LocalDateTimeUtils.lastMonth();
        BigDecimal lastMonthTotal = getTotal(
                LocalDateTimeUtils.getTimestamp(lastMonth[0]),
                LocalDateTimeUtils.getTimestamp(lastMonth[1]),
                indexNames,
                deviceIds,
                FieldUtils.val(ElectricMeterDocument::getValue),
                valueSumKey
        );
        result.setLastMonthTotal(lastMonthTotal);
        
        // 统计维度：当月用量
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        BigDecimal thisMonthTotal = getTotal(
                LocalDateTimeUtils.getTimestamp(thisMonth[0]),
                LocalDateTimeUtils.getTimestamp(thisMonth[1]),
                indexNames,
                deviceIds,
                FieldUtils.val(ElectricMeterDocument::getValue),
                valueSumKey
        );
        result.setCurrentMonthTotal(thisMonthTotal);
        
        // 统计维度：月环比
        result.setMonthQOQ(CalUtils.calculateQOQ(result.getLastMonthTotal(), result.getCurrentMonthTotal(), 2));
        
        return result;
    }
    
    @SuppressWarnings("Duplicates")
    public ProductDeviceReportRespVO getDataList(ProductDeviceReportReqVO reportReqVO) {
        
        Asserts.notNull(reportReqVO, "POST 参数不能为空");
        Asserts.notNull(reportReqVO.getCode(), "参数[code]不能为空");
        Asserts.notNull(reportReqVO.getInterval(), "参数[interval]不能为空");
        Asserts.notNull(reportReqVO.getStartTime(), "参数[startTime]不能为空");
        Asserts.notNull(reportReqVO.getEndTime(), "参数[endTime]不能为空");
        
        ProductDeviceReportRespVO result = ProductDeviceReportRespVO.of();
        
        // 编码
        List<ProductDeviceRespDTO> subCategoryCodeList = getSubCategoryCodeList(
                reportReqVO.getCode(), reportReqVO.getCategoryType());
        if (CollectionUtil.isEmpty(subCategoryCodeList)) {
            log.warn("当前数据子集为空: [{}]", JSONUtil.toJsonStr(reportReqVO));
            return result;
        }
        // 设备或者分类 ID
        Map<Long, Integer> productParentMap = subCategoryCodeList
                .stream()
                .collect(Collectors.toMap(ProductDeviceRespDTO::getProductOrDeviceId, ProductDeviceRespDTO::getType,
                        (oldVal, newVal) -> newVal));
        if (CollectionUtils.isEmpty(productParentMap)) {
            log.warn("当前路径下, 产品分类 or 设备分类都为空: [{}]", reportReqVO.getCode());
            return result;
        }
        // 设备用能绑定关系列表
        LambdaQueryWrapper<ProductDeviceRelationDO> wrapper = Wrappers.lambdaQuery();
        productParentMap.forEach( (k, v) -> {
            wrapper.or(con -> {
                con.eq(ProductDeviceRelationDO::getProductId, k);
                con.eq(ProductDeviceRelationDO::getType, v);
            });
        });
        List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService
                .getBaseMapper()
                .selectList(wrapper);
        if (CollectionUtil.isEmpty(productDeviceRelationDOList)) {
            log.warn("设备用能绑定关系列表为空: [{}]", JSONUtil.toJsonStr(productParentMap));
            return result;
        }
        // 所有关联的设备 ID
        Set<Long> deviceIds = productDeviceRelationDOList.stream()
                .map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(deviceIds)) {
            log.warn("所有关联的设备 ID 为空: [{}]", JSONUtil.toJsonStr(productDeviceRelationDOList));
            return result;
        }
        List<DeviceProductInfoDTO> productInfoDTOList = getDeviceProductInfo(deviceIds);
        if (CollectionUtil.isEmpty(productInfoDTOList)) {
            log.warn("设备所属产品信息为空: [{}]", JSONUtil.toJsonStr(productInfoDTOList));
            return result;
        }
        // 索引名称列表
        Set<String> indexNames = productInfoDTOList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
        // 检查 ES 是否存在当前索引
        indexNames = indexNames.stream().filter(electricMeterMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            log.warn("索引名称列表为空: [{}]", JSONUtil.toJsonStr(productDeviceRelationDOList));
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
        queryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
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
        log.info("total 总花销: [{}]", allCost);
        
        LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
        allValueQueryWrapper.indexName(indexNames.toArray(new String[0]));
        allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reportReqVO.getEndTime()))
                .in(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)), deviceIds)
                .sum(FieldUtils.val(ElectricMeterDocument::getValue));
        SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
        BigDecimal allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue());
        log.info("total 总用量: [{}]", allValue);
        
        ParsedDateHistogram dateHistogram = searchResponse.getAggregations().get(dateHist);
        DateTimeFormatter formatter = CalUtils.getDateIntervalEnum(reportReqVO.getInterval()).getFormatter();
        
        CommonResult<ProductCategoryRespDTO> categoryRespDTOCommonResult
                = productCategoryApi.getProductCategoryByCode(reportReqVO.getCode());
        String categoryName = Optional.ofNullable(categoryRespDTOCommonResult)
                .map(CommonResult::getCheckedData)
                .map(ProductCategoryRespDTO::getCategoryName)
                .orElse(reportReqVO.getName());
        
        List<ProductDeviceReportDataRespVO> list = dateHistogram.getBuckets().stream()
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
                                                .orElse(0D))
                                .setScale(2, RoundingMode.HALF_UP);
                    }
                    return ProductDeviceReportDataRespVO.of(
                            categoryName,
                            _time,
                            _total,
                            _value.setScale(2, RoundingMode.HALF_UP),
                            _cost.setScale(2, RoundingMode.HALF_UP),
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
        
        List<ProductDeviceReportRespVO.Dimension> lastYearTrend = lastDateHistogram.getBuckets().stream()
                .map(dh -> {
                    String _time = ((ZonedDateTime) dh.getKey())
                            .withZoneSameInstant(ZoneId.of("Asia/Shanghai"))
                            .toLocalDateTime()
                            .format(formatter);
                    BigDecimal _value = CollectionUtil.isEmpty(dh.getAggregations()) ? BigDecimal.ZERO
                            : BigDecimal.valueOf(((ParsedSum) dh.getAggregations().get(lastYearSumValue)).getValue());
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
     * 获取总数
     *
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @param indexNames 索引名称列表
     * @param deviceIds  设备 ID 列表
     * @param fieldName  字段名获取器
     * @param aggKey     聚合维度 key
     * @return 总数
     */
    private BigDecimal getTotal(Long startTime,
                                Long endTime,
                                Set<String> indexNames,
                                Set<Long> deviceIds,
                                String fieldName,
                                String aggKey) {
        LambdaEsQueryWrapper<ElectricMeterDocument> yesterdayWrapper = new LambdaEsQueryWrapper<>();
        yesterdayWrapper.indexName(indexNames.toArray(new String[0]));
        yesterdayWrapper.between(ElectricMeterDocument::getTimestamp, startTime, endTime);
        yesterdayWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        yesterdayWrapper.sum(StrUtil.toUnderlineCase(fieldName));
        SearchResponse yesterdayResponse = electricMeterMapper.search(yesterdayWrapper);
        return BigDecimal.valueOf(((ParsedSum) yesterdayResponse.getAggregations().get(aggKey)).getValue());
    }
    
    /**
     * 获取设备信息
     *
     * @param deviceIds 设备 ID 列表
     * @return 设备信息
     */
    private List<DeviceProductInfoDTO> getDeviceProductInfo(Set<Long> deviceIds) {
        CommonResult<List<DeviceProductInfoDTO>> productInfoCommonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        return productInfoCommonResult.getData();
    }
    
    /**
     * 通过产品分类 ID 获取设备 ID 列表
     *
     * @param productCategoryList 产品分类 ID
     * @return 设备 ID 列表
     */
    private Set<Long> getDeviceIdList(Set<Long> productCategoryList) {
        List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService.getBaseMapper()
                .selectList(
                        Wrappers.<ProductDeviceRelationDO>lambdaQuery()
                                .in(ProductDeviceRelationDO::getProductId, productCategoryList)
                );
        return productDeviceRelationDOList.stream()
                .map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet());
    }
    
    /**
     * 通过产品分类 code 获取其一级产品分类的 ID
     *
     * @param categoryCode 产品分类 code
     * @return 一级产品分类的 ID
     */
    public List<ProductDeviceRespDTO> getSubCategoryCodeList(String categoryCode, Integer type) {
        CommonResult<List<ProductDeviceRespDTO>> sonProductCategoryCommonResult
                = productCategoryApi.getSonProductCategory(ProductCategoryAndDeviceReqDTO.of(categoryCode, type));
        return sonProductCategoryCommonResult.getData();
    }
    
}
