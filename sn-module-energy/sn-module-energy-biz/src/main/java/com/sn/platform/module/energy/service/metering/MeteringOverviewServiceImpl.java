package com.sn.platform.module.energy.service.metering;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.product.ProductApi;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.dal.mysql.metering.MeteringMapper;
import com.sn.platform.module.energy.dal.mysql.standard.StandardMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.script.Script;
import org.elasticsearch.script.ScriptType;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.Histogram;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Validated
@Slf4j
public class MeteringOverviewServiceImpl implements MeteringOverviewService {
    @Resource
    private MeteringMapper meteringMapper;

    @Resource
    private StandardMapper standardMapper;

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private ProductApi productApi;

    @Resource
    private EsUtils esUtils;

    @Resource
    private ElectricMeterMapper electricMeterMapper;

    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;

    @Resource
    private LocationDeviceRelationMapper locationDeviceRelationMapper;


    @Override
    public List<MeteringOverviewYearRespVO> meteringOverviewYear() {
        List<MeteringOverviewYearRespVO> list = new ArrayList<>();
        List<Integer> dataList = this.data();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime lastYear = now.minusYears(1);
        LocalDateTime firstDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime lastDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
        LocalDateTime firstDayOfLastYear = LocalDateTime.of(LocalDate.from(lastYear.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime lastDayOfLastYear = LocalDateTime.of(LocalDate.from(lastYear.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);

        //碳排放量统计响应对象
        MeteringOverviewYearRespVO carbonEmissionsRespVO = new MeteringOverviewYearRespVO();
        carbonEmissionsRespVO.setType(DataTypeConstants.CARBON_EMISSIONS);
        carbonEmissionsRespVO.setTotal(BigDecimal.ZERO);
        carbonEmissionsRespVO.setValue(BigDecimal.ZERO);
        carbonEmissionsRespVO.setChain(BigDecimal.ZERO);
        dataList.forEach(type -> {
            //遍历类型
            //按能源类型统计响应对象
            MeteringOverviewYearRespVO typeEnergyRespVO = new MeteringOverviewYearRespVO();
            typeEnergyRespVO.setType(type);
            typeEnergyRespVO.setChain(BigDecimal.ZERO);
            //今年
            MeteringTotalRespVO thisYearMeteringTotal = meteringOverviewTotal(MeteringTotalReqVO.builder()
                    .type(type)
                    .startTime(firstDayOfYear)
                    .endTime(lastDayOfYear).build());
            typeEnergyRespVO.setValue(thisYearMeteringTotal.getValue());
            //总数 原逻辑没有设置到total属性中
            MeteringTotalRespVO meteringTotal = meteringOverviewTotal(MeteringTotalReqVO.builder()
                    .type(type)
                    .startTime(null)
                    .endTime(null).build());
            //去年
            MeteringTotalRespVO lastYearMeteringTotal = meteringOverviewTotal(MeteringTotalReqVO.builder()
                    .type(type)
                    .startTime(firstDayOfLastYear)
                    .endTime(lastDayOfLastYear).build());
            //如果去年数据不为零，计算环比
            if (ObjectUtil.isNotEmpty(lastYearMeteringTotal) &&
                    ObjectUtil.isNotEmpty(lastYearMeteringTotal.getValue()) &&
                    lastYearMeteringTotal.getValue().compareTo(BigDecimal.ZERO) != 0){
                typeEnergyRespVO.setChain(
                        NumberUtil.sub(typeEnergyRespVO.getValue(),lastYearMeteringTotal.getValue())
                                .divide(lastYearMeteringTotal.getValue(),RoundingMode.HALF_UP)
                                .multiply(new BigDecimal(100))
                                .setScale(2,RoundingMode.HALF_UP)
                );
            }
            list.add(typeEnergyRespVO);
            //处理碳排
            //获取当前类型的碳排因子
            CarbonDataConfigurationDO carbonDataConfigurationDO = carbonDataConfigurationMapper.selectOne(CarbonDataConfigurationDO::getType, type);
            BigDecimal carbonDioxide = ObjectUtil.isNotEmpty(carbonDataConfigurationDO) ?
                    NumberUtil.toBigDecimal(carbonDataConfigurationDO.getCarbonDioxide()) :
                    BigDecimal.ZERO;
            //更新本年度碳排总量
            carbonEmissionsRespVO.setValue(
                    NumberUtil.add(
                            carbonEmissionsRespVO.getValue(),
                            NumberUtil.mul(thisYearMeteringTotal.getValue(),carbonDioxide)
                                    .setScale(2,RoundingMode.HALF_UP)
                    )
            );
            //更新碳排总量
            carbonEmissionsRespVO.setTotal(
                    NumberUtil.add(
                            carbonEmissionsRespVO.getTotal(),
                            NumberUtil.mul(meteringTotal.getValue(),carbonDioxide)
                                    .setScale(2,RoundingMode.HALF_UP)
                    )
            );
            //更新去年碳排总量 临时用chain属性存放
            carbonEmissionsRespVO.setChain(
                    NumberUtil.add(
                            carbonEmissionsRespVO.getChain(),
                            NumberUtil.mul(lastYearMeteringTotal.getValue(),carbonDioxide)
                                    .setScale(2,RoundingMode.HALF_UP)
                    )
            );
        });
        //能源总费用
        MeteringOverviewYearRespVO respVO = new MeteringOverviewYearRespVO();
        respVO.setType(DataTypeConstants.ANNUAL_FEE);
        respVO.setChain(BigDecimal.ZERO);
        //今年
        MeteringTotalCostsRespVO thisYearTotalEnergyCosts = getTotalEnergyCosts(MeteringTotalCostsReqVO.builder()
                .startTime(firstDayOfYear)
                .endTime(lastDayOfYear).build()
        );
        if(ObjectUtil.isNotEmpty(thisYearTotalEnergyCosts)){
            respVO.setValue(thisYearTotalEnergyCosts.getTotalCost());
        }
        //全部
        MeteringTotalCostsRespVO totalEnergyCosts = getTotalEnergyCosts(MeteringTotalCostsReqVO.builder()
                .startTime(null)
                .endTime(null).build()
        );
        if(ObjectUtil.isNotEmpty(totalEnergyCosts)){
            respVO.setTotal(totalEnergyCosts.getTotalCost());
        }
        //去年
        MeteringTotalCostsRespVO lastYearTotalEnergyCosts = getTotalEnergyCosts(MeteringTotalCostsReqVO.builder()
                .startTime(firstDayOfLastYear)
                .endTime(lastDayOfLastYear).build()
        );
        if (ObjectUtil.isNotEmpty(lastYearTotalEnergyCosts) &&
                ObjectUtil.isNotEmpty(lastYearTotalEnergyCosts.getTotalCost()) &&
                lastYearTotalEnergyCosts.getTotalCost().compareTo(BigDecimal.ZERO) != 0){
            //计算环比
            respVO.setChain(
                    NumberUtil.sub(respVO.getValue(),lastYearTotalEnergyCosts.getTotalCost())
                            .divide(lastYearTotalEnergyCosts.getTotalCost(),RoundingMode.HALF_UP)
                            .multiply(new BigDecimal(100))
                            .setScale(2,RoundingMode.HALF_UP)
            );
        }
        list.add(respVO);
        //碳排放量
        //计算碳排放量环比 carbonEmissionsRespVO
        if (ObjectUtil.isNotEmpty(carbonEmissionsRespVO) &&
                ObjectUtil.isNotEmpty(carbonEmissionsRespVO.getChain()) &&
                carbonEmissionsRespVO.getChain().compareTo(BigDecimal.ZERO) != 0){
            carbonEmissionsRespVO.setChain(
                    NumberUtil.sub(carbonEmissionsRespVO.getValue(),carbonEmissionsRespVO.getChain())
                            .divide(carbonEmissionsRespVO.getChain(),RoundingMode.HALF_UP)
                            .multiply(new BigDecimal(100))
                            .setScale(2,RoundingMode.HALF_UP)
            );
        }
        list.add(carbonEmissionsRespVO);
        //碳减排量 实际上是没有计算的
        MeteringOverviewYearRespVO carbonReductionEmissionsRespVO = new MeteringOverviewYearRespVO();
        carbonReductionEmissionsRespVO.setType(DataTypeConstants.CARBOM_REDUCTION_EMISSIONS);
        carbonReductionEmissionsRespVO.setChain(BigDecimal.ZERO);
        carbonReductionEmissionsRespVO.setValue(BigDecimal.ZERO);
        carbonReductionEmissionsRespVO.setTotal(BigDecimal.ZERO);
        list.add(carbonReductionEmissionsRespVO);
        return list;
    }

    @Override
    public List<MeteringOverviewAnalysisRespVO> meteringOverviewAnalysis(MeteringOverviewReqVO reqVO) {
        List<MeteringOverviewAnalysisRespVO> analysisRespVOList = new ArrayList<>();
        //获取起止时间
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        if (DateTypeEnum.WEEK.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusWeeks(1).plusDays(1));
        }else if(DateTypeEnum.MONTH.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusMonths(1).plusDays(1));
        }else if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusYears(1).plusMonths(1)
                    .with(TemporalAdjusters.firstDayOfNextMonth())
            );
        }
        //遍历设备类型
        for (Integer type: reqVO.getList()) {
            //得到固定时间范围内总能耗
            MeteringOverviewAnalysisRespVO dateGroup = getEnergyConsumptionByDateGroup(MeteringDateHistogramReqVO.builder()
                    .dateType(reqVO.getDateType())
                    .startTime(startTime)
                    .endTime(endTime)
                    .type(type).build());
            //根据类型获取拆标准煤系数
            String standardCoalStr = carbonDataConfigurationMapper
                    .selectOne(CarbonDataConfigurationDO::getType, type)
                    .getStandardCoal();
            BigDecimal standardCoal = BigDecimal.ZERO;
            if (StrUtil.isNotEmpty(standardCoalStr)){
                standardCoal = NumberUtil.toBigDecimal(standardCoalStr);
            }
            //数据处理
            for (MeteringDeviceRespVO vo:dateGroup.getList()){
                vo.setValue(
                        NumberUtil.mul(vo.getValue(),standardCoal).setScale(2,RoundingMode.HALF_UP)
                );
            }
            //包装返回对象
            analysisRespVOList.add(dateGroup);
        }
        return analysisRespVOList;
    }

    @Override
    public List<MeteringOverviewByBaseRespVO> meteringOverviewAnalysisByBaseValue() {
        List<Integer> list = new ArrayList<>();
        list.add(DataTypeConstants.ELECTRICITY_METER);
        list.add(DataTypeConstants.WATER_METERS);
        list.add(DataTypeConstants.THE_GAS_METER);
        LocalDateTime now = LocalDateTime.now();
        // 获取今年第一天及最后一天
        LocalDateTime firstDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime lastDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
        List<MeteringOverviewByBaseRespVO> mapList = new ArrayList<>();
        for (Integer type : list) {
            MeteringTotalRespVO totalRespVO = meteringOverviewTotal(MeteringTotalReqVO.builder()
                    .startTime(firstDayOfYear)
                    .endTime(lastDayOfYear)
                    .type(type).build());
            BigDecimal totalEnergy = ObjectUtil.isNotEmpty(totalRespVO) ? totalRespVO.getValue() : BigDecimal.ZERO;
            MeteringOverviewByBaseRespVO meteringOverviewByBaseRespVO = MeteringOverviewByBaseRespVO.builder()
                    .type(type)
                    .unitArea(NumberUtil.div(totalEnergy, standardMapper.selectById(8).getStandardValue(),
                            2,RoundingMode.HALF_UP))
                    .perCapital(NumberUtil.div(totalEnergy, standardMapper.selectById(7).getStandardValue(),
                            2,RoundingMode.HALF_UP))
                    .standardList(
                            standardMapper.selectList(new LambdaQueryWrapper<StandardDO>()
                                    .eq(true, StandardDO::getStandardType, type))
                    ).build();
            //后面改进
            mapList.add(meteringOverviewByBaseRespVO);
        }
        return mapList;
    }

    @Override
    public List<MeteringCountRespVO> meteringOverviewSevenAnalysis(MeteringCountReqVO reqVO) {
        List<MeteringCountRespVO> resultList = new ArrayList<>();
        if (ObjectUtil.isEmpty(reqVO) || StrUtil.isEmpty(reqVO.getProductCodes())){
            return resultList;
        }
        //根据时间统计上报条数
        //根据产品code获得设备id
        List<DeviceRespDTO> deviceRespDTOList = deviceApi.getDeviceTreeList(new SpaceDevicePageReqDTO()
                .setProductCodes(reqVO.getProductCodes())).getCheckedData();
        if (CollUtil.isEmpty(deviceRespDTOList)){
            return resultList;
        }
        List<String> deviceCodeList = deviceRespDTOList.stream()
                .map(DeviceRespDTO::getDeviceCode)
                .collect(Collectors.toList());
        //根据产品code获得产品id
        List<String> productCodeList = Arrays.stream(reqVO.getProductCodes().split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        List<ProductRespDTO> productInfoList = productApi.getProductInfoListByCodeList(productCodeList).getCheckedData();
        if (CollUtil.isEmpty(productCodeList)){
            return resultList;
        }
        //拼接索引 所有类型一起查
        Set<String> indexNames = new HashSet<>(
                esUtils.indexNames(productInfoList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get));
        indexNames.addAll(esUtils.indexNames(productInfoList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get));
        indexNames.addAll(esUtils.indexNames(productInfoList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get));
        //时间处理
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        if (DateTypeEnum.WEEK.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusWeeks(1).plusDays(1));
        }else if(DateTypeEnum.MONTH.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusMonths(1).plusDays(1));
        }else if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusYears(1).plusMonths(1)
                    .with(TemporalAdjusters.firstDayOfNextMonth())
            );
        }
        //处理分桶规则
        DateHistogramInterval interval = DateHistogramInterval.DAY;
        if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            interval = DateHistogramInterval.MONTH;
        }
        //查询逻辑：根据日期类型分桶  过滤设备id 采集时间 统计上报数量
        if (CollUtil.isNotEmpty(indexNames)){
            LambdaEsQueryWrapper<ElectricMeterDocument> esQueryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .between(ElectricMeterDocument::getCollectionTime,
                            LocalDateTimeUtils.getTimestamp(startTime),
                            LocalDateTimeUtils.getTimestamp(endTime))
                    .in(ElectricMeterDocument::getDeviceCode,deviceCodeList);
            SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(esQueryWrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogramAggregationSum")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime)))
                            .calendarInterval(interval)
                            .minDocCount(0)
                            .extendedBounds(
                                    new LongBounds(
                                            LocalDateTimeUtils.getTimestamp(startTime),
                                            LocalDateTimeUtils.getTimestamp(endTime)
                                    )
                            )
            );
            esQueryWrapper.setSearchSourceBuilder(searchSourceBuilder);
            //执行查询
            try {
                SearchResponse response = electricMeterMapper.search(esQueryWrapper);
                Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
                ParsedDateHistogram dateHistogramAggregation = (ParsedDateHistogram) aggregationMap
                        .get("dateHistogramAggregationSum");
                if (ObjectUtil.isEmpty(dateHistogramAggregation)){
                    return resultList;
                }
                for (Histogram.Bucket bucket : dateHistogramAggregation.getBuckets()){
                    String dimension = bucket.getKeyAsString();
                    if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
                        dimension = dimension.substring(0,7);
                    }else{
                        dimension = dimension.substring(0,10);
                    }
                    MeteringCountRespVO meteringCountRespVO = MeteringCountRespVO.builder()
                            .name(dimension)
                            .value(BigDecimal.valueOf(bucket.getDocCount())).build();
                    resultList.add(meteringCountRespVO);
                }
            }catch (Exception e){
                log.error("根据日期类型统计能耗总体趋势(图表)统计异常,异常信息为：{}",e.getMessage());
                throw exception("根据日期类型统计能耗总体趋势(图表)统计失败！");
            }
        }
        return resultList;
    }

    @Override
    public MeteringCarbonAnalysisRespVO meteringOverviewCarbonAnalysis(String dateType) {
        //传入时间类型
        MeteringCarbonAnalysisRespVO meteringVO = new MeteringCarbonAnalysisRespVO();
        //累计碳减排量
        meteringVO.setReductionTotal(new BigDecimal(0));
        //等效植树
        meteringVO.setTreeTotal(new BigDecimal(14));
        List<Integer> typeList = this.data();
        BigDecimal carbonTotal = BigDecimal.ZERO;
        for (Integer type: typeList){
            MeteringTotalRespVO totalRespVO = meteringOverviewTotal(MeteringTotalReqVO.builder()
                    .type(type)
                    .startTime(null)
                    .endTime(null).build());
            //获取碳排因子
            CarbonDataConfigurationDO carbonDataConfigurationDO = carbonDataConfigurationMapper
                    .selectOne(CarbonDataConfigurationDO::getType, type);
            BigDecimal carbonDioxide = BigDecimal.ZERO;
            if (ObjectUtil.isEmpty(carbonDataConfigurationDO) &&
                    StrUtil.isNotEmpty(carbonDataConfigurationDO.getCarbonDioxide())){
                carbonDioxide = NumberUtil.toBigDecimal(carbonDataConfigurationDO.getCarbonDioxide());
            }
            //计算碳排量
            carbonTotal = NumberUtil.add(
                    carbonTotal,
                    NumberUtil.mul(totalRespVO.getValue(),carbonDioxide)
                            .setScale(2,RoundingMode.HALF_UP)
            );
        }
        meteringVO.setCarbonTotal(carbonTotal);
        //分时间查询碳排放量
        //获取起止时间
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        if (DateTypeEnum.WEEK.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusWeeks(1).plusDays(1));
        }else if(DateTypeEnum.MONTH.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusMonths(1).plusDays(1));
        }else if (DateTypeEnum.YEAR.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusYears(1).plusMonths(1)
                    .with(TemporalAdjusters.firstDayOfNextMonth())
            );
        }
        //遍历设备类型
        List<MeteringDeviceRespVO> carbonList = null;
        for (Integer type: typeList) {
            //得到固定时间范围内总能耗
            MeteringOverviewAnalysisRespVO dateGroup = getEnergyConsumptionByDateGroup(MeteringDateHistogramReqVO.builder()
                    .dateType(dateType)
                    .startTime(startTime)
                    .endTime(endTime)
                    .type(type).build());
            //根据类型获取拆标准煤系数
            CarbonDataConfigurationDO carbonDataConfigurationDO = carbonDataConfigurationMapper
                    .selectOne(CarbonDataConfigurationDO::getType, type);
            if (ObjectUtil.isEmpty(carbonDataConfigurationDO)){
                continue;
            }
            BigDecimal carbonDioxide = BigDecimal.ZERO;
            String carbonDioxideStr = carbonDataConfigurationDO.getCarbonDioxide();
            if (StrUtil.isNotEmpty(carbonDioxideStr)){
                carbonDioxide = NumberUtil.toBigDecimal(carbonDioxideStr);
            }
            //数据处理
            for (MeteringDeviceRespVO vo:dateGroup.getList()){
                vo.setValue(
                        NumberUtil.mul(vo.getValue(),carbonDioxide).setScale(2,RoundingMode.HALF_UP)
                );
            }
            if (CollUtil.isEmpty(carbonList)){
                carbonList = dateGroup.getList();
            }else{
                for (MeteringDeviceRespVO result: carbonList) {
                    for (MeteringDeviceRespVO temp: dateGroup.getList()) {
                        if (StrUtil.equals(result.getDimension(),temp.getDimension())){
                            result.setValue(NumberUtil.add(result.getValue(),temp.getValue()));
                        }
                    }
                }
            }
        }
        //carbonList是碳排量结果
        meteringVO.setCarbonList(carbonList);
        List<MeteringDeviceRespVO> reductionList = null;
        if (CollUtil.isNotEmpty(carbonList)){
            //判空
            //包装碳减排量列表 实际上没有值 设置dimension 和 value
            reductionList = carbonList.stream()
                    .map(vo -> MeteringDeviceRespVO.builder()
                            .dimension(vo.getDimension())
                            .value(BigDecimal.ZERO).build()
                    )
                    .collect(Collectors.toList());
        }
        meteringVO.setReductionList(reductionList);
        return meteringVO;
    }

    @Override
    public MeteringEnergyGenerationRespVO meteringOverviewEnergyGeneration(String type) {
        MeteringEnergyGenerationRespVO re = new MeteringEnergyGenerationRespVO();
        List<MeteringOverviewAnalysisRespVO> results = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MeteringDeviceRespVO> resultList = null;
        List<Map<String, String>> countTimeList = null;
        int capacity;
        Date currentDate = new Date();
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            capacity = 7;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天)
            capacity = 30;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            // 近一年(近12个月)
            capacity = 12;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                    countTimeList, DateField.MONTH, countType, 1);
        }

        if (CollUtil.isEmpty(countTimeList)) {
            log.error("非法统计类型: [{}]]", JSONUtil.toJsonStr(countTimeList));
            throw new IllegalArgumentException("非法统计类型");
        }
        // 获取统计数据
        for (Map<String, String> map : countTimeList) {
            String start = map.get(DataTypeConstants.KEY_START_TIME);
            String end = map.get(DataTypeConstants.KEY_END_TIME);
            MeteringEnergyReqVO meteringEnergyReqVO = new MeteringEnergyReqVO();
            meteringEnergyReqVO.setStartStringTime(start);
            meteringEnergyReqVO.setEndStringTime(end);
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO.setDimension(start);
            //未对接清洁能源
            // MeteringDeviceRespVO maintenanceDeviceVO = meteringMapper.statisticsCarbonByDateCount(meteringEnergyReqVO);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(start).toDateStr(), null, null, null, BigDecimal.ZERO, start, end);
            }
            if (maintenanceDeviceVO.getValue() == null) {
                maintenanceDeviceVO.setValue(BigDecimal.ZERO);
            }
            // 统计维度是年的，则返回到月份即可 2023-05
            if (DateTypeEnum.YEAR.equals(countType)) {
                maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 7));
            }
            resultList.add(maintenanceDeviceVO);
        }
//        MeteringOverviewAnalysisRespVO analysisRespVO=new MeteringOverviewAnalysisRespVO();
//        analysisRespVO.setType("光伏");
        re.setPhotovoltaicList(resultList);
        re.setChargingStationList(resultList);
//        analysisRespVO.setList(resultList);
//        MeteringOverviewAnalysisRespVO analysisRespVO1=new MeteringOverviewAnalysisRespVO();
//        analysisRespVO1.setType("充电桩");
//        analysisRespVO1.setList(resultList);
//        results.add(analysisRespVO);
//        results.add(analysisRespVO1);
        //获取碳排放量
        return re;
    }

    private List<MeteringCountRespVO> ObtainStatisticalResults(List<Map<String, Object>> zero, List<MeteringCountRespVO> notZero) {
        List<MeteringCountRespVO> result = new ArrayList<>();
        if (zero.size() > 0) {
            zero.forEach(time -> {
                MeteringCountRespVO te1 = MeteringCountRespVO.builder()
                        .name(String.valueOf(time.get(DateStrUtil.START_TIME_STR)))
                        .value(BigDecimal.ZERO).build();
//                MeteringCountRespVO te1 = new MeteringCountRespVO();
//                te1.setName(String.valueOf(time.get(DateStrUtil.START_TIME_STR)));
//                te1.setValue(BigDecimal.ZERO);
                if (notZero.size() > 0) {
                    notZero.forEach(t -> {
                        if (t.getName().equals(time.get(DateStrUtil.START_TIME_STR))) {
                            te1.setValue(t.getValue());
                        }
                    });
                }
                result.add(te1);
            });
        }
        return result;
    }

    public List<Integer> data() {
        List<Integer> list = new ArrayList<>();
        list.add(DataTypeConstants.ELECTRICITY_METER);
        list.add(DataTypeConstants.WATER_METERS);
        list.add(DataTypeConstants.THE_GAS_METER);
        return list;
    }


    @Override
    public List<MeteringPlaceTopRespVO> getRankByType(Integer type) {
        //根据type查区域总能耗
        List<MeteringPlaceTopRespVO> resultList = new ArrayList<>();
        //获取区域id list
        List<Long> locationIdList = locationDeviceRelationMapper.selectLocationIdDistinct(
                new LocationDeviceRelationExportReqVO().setType(type)
        );
        if (CollUtil.isEmpty(locationIdList)){
            return resultList;
            //没有区域信息 不处理
        }
        List<MeteringLocationRespVO> locationEnergyConsumptionList = getLocationEnergyConsumption(
                MeteringLocationReqVO.builder()
                        .locationIdList(locationIdList)
                        .type(type).build()
        );
        if (CollUtil.isEmpty(locationEnergyConsumptionList)){
            //当前区域查不到能耗信息
            return resultList;
        }
        //根据能耗排序并返回前五个区域
        List<MeteringLocationRespVO> meteringEnergyRankingRespVOList = locationEnergyConsumptionList.stream()
                .sorted(Comparator.comparing(MeteringLocationRespVO::getValue).reversed())
                .limit(5)
                .collect(Collectors.toList());
        //包装返回对象
        resultList = meteringEnergyRankingRespVOList.stream()
                .map(vo -> {
                    MeteringPlaceTopRespVO respVO = new MeteringPlaceTopRespVO();
                    respVO.setLocationId(vo.getLocationId());
                    respVO.setValue(vo.getValue());
                    return respVO;
                })
                .collect(Collectors.toList());
        return resultList;
    }

    @Override
    public List<MeteringEnergyRankingRespVO> meteringOverviewEnergyRanking(String dateType) {
        //只查询【电】设备信息
        //传入日期类型
        //响应初始化
        List<MeteringEnergyRankingRespVO> resultList = new ArrayList<>();
        //日期处理
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        if (DateTypeEnum.WEEK.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusWeeks(1).plusDays(1));
        }else if(DateTypeEnum.MONTH.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusMonths(1).plusDays(1));
        }else if (DateTypeEnum.YEAR.getValue().equals(dateType)){
            startTime = LocalDateTimeUtil.beginOfDay(endTime.minusYears(1).plusMonths(1)
                    .with(TemporalAdjusters.firstDayOfNextMonth()));
        }
        //获得所有区域信息(去重)
        List<Long> locationIdList = locationDeviceRelationMapper.selectLocationIdDistinct(
                new LocationDeviceRelationExportReqVO().setType(EnergyTypeConstants.ELECT.getKey()));

        if (CollUtil.isEmpty(locationIdList)){
            //没有区域信息，不处理
            return resultList;
        }
        //遍历区域
        List<MeteringLocationRespVO> meteringLocationRespVOList = getLocationEnergyConsumption(
                MeteringLocationReqVO.builder()
                        .locationIdList(locationIdList)
                        .startTime(startTime)
                        .endTime(endTime)
                        .type(EnergyTypeConstants.ELECT.getKey()).build()
        );
        if (CollUtil.isEmpty(meteringLocationRespVOList)){
            return resultList;
        }
        resultList = meteringLocationRespVOList.stream()
                .map(vo -> {
                    MeteringEnergyRankingRespVO respVO = new MeteringEnergyRankingRespVO();
                    respVO.setName(vo.getName());
                    respVO.setValue(vo.getValue());
                    return respVO;
                })
                .collect(Collectors.toList());
        return resultList;
    }

    @Override
    public MeteringTotalRespVO meteringOverviewTotal(MeteringTotalReqVO reqVO) {

        MeteringTotalRespVO meteringTotalRespVO = new MeteringTotalRespVO()
                .setType(reqVO.getType())
                .setValue(BigDecimal.ZERO);
        //获取所有产品id
        List<ProductRespDTO> productInfoList = productApi.getAllProductInfo().getCheckedData();
        if (CollUtil.isEmpty(productInfoList)){
            log.info("当前能源类型无产品信息，能源类型(1.电,2水,3气)为：{}", reqVO.getType());
            return meteringTotalRespVO;
        }
        //根据传入类型生成index 生成后要校验是否存在 只返回存在的
        Set<String> indexNames;
        //根据传入类型组装索引
        if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
            // 电
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
            // 水
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        } else {
            // 气
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }
        //查询能耗总量
        if(null != indexNames && indexNames.size() > 0) {
            LambdaEsQueryWrapper<ElectricMeterDocument> esQueryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .sum(ElectricMeterDocument::getValue);
            if (ObjectUtil.isNotEmpty(reqVO.getStartTime()) && ObjectUtil.isNotEmpty(reqVO.getEndTime())) {
                esQueryWrapper.between(
                        ElectricMeterDocument::getCollectionTime,
                        LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()));
            }
            SearchResponse response = electricMeterMapper.search(esQueryWrapper);
            if (ObjectUtil.isEmpty(response)){
                log.info("能耗总量获取失败，当前能源类型(1.电,2水,3气)为：{}",reqVO.getType());
                return meteringTotalRespVO;
            }
            //包装返回对象
            meteringTotalRespVO.setValue(BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue()));
        }
        return meteringTotalRespVO;
    }


    @Override
    public MeteringTotalCostsRespVO getTotalEnergyCosts(MeteringTotalCostsReqVO reqVO) {
        MeteringTotalCostsRespVO meteringTotalCostsRespVO = MeteringTotalCostsRespVO.builder()
                .startTime(reqVO.getStartTime())
                .endTime(reqVO.getEndTime())
                .totalCost(BigDecimal.ZERO).build();
        List<ProductRespDTO> productInfoList = productApi.getAllProductInfo().getCheckedData();
        if (CollUtil.isEmpty(productInfoList)){
            //没有产品
            return meteringTotalCostsRespVO;
        }
        Set<String> indexNames = new HashSet<>(
                esUtils.indexNames(productInfoList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get));
        indexNames.addAll(esUtils.indexNames(productInfoList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get));
        indexNames.addAll(esUtils.indexNames(productInfoList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get));
        //构建查询条件
        if (CollUtil.isNotEmpty(indexNames)){
            LambdaEsQueryWrapper<ElectricMeterDocument> esQueryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]));
            if (ObjectUtil.isNotEmpty(reqVO.getStartTime()) && ObjectUtil.isNotEmpty(reqVO.getEndTime())) {
                esQueryWrapper.between(
                        ElectricMeterDocument::getCollectionTime,
                        LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                        LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()));
            }
            //构建聚合条件
            SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(esQueryWrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.sum("productSum")
                            .script(
                                    new Script(ScriptType.INLINE,
                                            "painless",
                                            "doc['value'].value * doc['unit_price'].value",
                                            Collections.emptyMap())
                            )
            );
            esQueryWrapper.setSearchSourceBuilder(searchSourceBuilder);
            BigDecimal totalCost;
            //执行查询
            try{
                SearchResponse search = electricMeterMapper.search(esQueryWrapper);
                totalCost = BigDecimal.valueOf(((ParsedSum) search.getAggregations().get("productSum")).getValue());
            }catch (Exception e){
                //异常处理
                log.error("能源总费用获取失败，异常信息为：{}",e.getMessage());
                throw exception("能源费用获取失败！");
            }
            meteringTotalCostsRespVO.setTotalCost(totalCost);
        }
        return meteringTotalCostsRespVO;
    }

    @Override
    public MeteringOverviewAnalysisRespVO getEnergyConsumptionByDateGroup(MeteringDateHistogramReqVO reqVO) {
        MeteringOverviewAnalysisRespVO respVO = MeteringOverviewAnalysisRespVO.builder()
                .type(reqVO.getType())
                .list(new ArrayList<>()).build();
        //获取所有的产品id
        List<ProductRespDTO> productInfoList = productApi.getAllProductInfo().getCheckedData();
        if (CollUtil.isEmpty(productInfoList)){
            //判空
            return respVO;
        }
        //根据能耗类型生成index 生成后要校验是否存在 只返回存在的
        Set<String> indexNames;
        if(EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())){
            // 电
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
            // 水
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        } else {
            // 气
            indexNames = esUtils.indexNames(productInfoList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }
        //处理分桶规则
        DateHistogramInterval interval = DateHistogramInterval.DAY;
        if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            interval = DateHistogramInterval.MONTH;
        }
        //执行查询
        if (CollUtil.isNotEmpty(indexNames)){
            //构建查询条件（索引、起始日期）
            LambdaEsQueryWrapper<ElectricMeterDocument> esQueryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .between(ElectricMeterDocument::getCollectionTime,
                            LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                            LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()));
            //构建聚合条件
            SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(esQueryWrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogramAggregation")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime)))
                            .calendarInterval(interval)
                            .minDocCount(0)
                            .extendedBounds(
                                    new LongBounds(
                                            LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                                            LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()))
                            )
                            .subAggregation(AggregationBuilders
                                    .sum("sumValue")
                                    .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getValue)))
                            )
            );
            esQueryWrapper.setSearchSourceBuilder(searchSourceBuilder);
            List<MeteringDeviceRespVO> dateHistogramRespList = new ArrayList<>();
            //执行查询
            try{
                SearchResponse response = electricMeterMapper.search(esQueryWrapper);
                Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
                ParsedDateHistogram dateHistogramAggregation = (ParsedDateHistogram) aggregationMap.get("dateHistogramAggregation");
                if (ObjectUtil.isEmpty(dateHistogramAggregation)){
                    return respVO;
                }
                for (Histogram.Bucket bucket : dateHistogramAggregation.getBuckets()){
                    //拿到每个桶的日期及结果
                    //如果维度是年 维度只想要到月
                    String dimension = bucket.getKeyAsString();
                    if (DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
                        dimension = dimension.substring(0,7);
                    }else{
                        dimension = dimension.substring(0,10);
                    }
                    MeteringDeviceRespVO meteringDeviceRespVO = MeteringDeviceRespVO.builder()
                            .dimension(dimension)
                            .value(BigDecimal.valueOf(((ParsedSum) bucket.getAggregations().get("sumValue")).getValue())).build();
                    dateHistogramRespList.add(meteringDeviceRespVO);
                }
            }catch (Exception e){
                log.error("总能耗日期直方图信息获取失败，异常信息为：{}",e.getMessage());
                throw exception("总能耗获取失败");
            }
            respVO.setList(dateHistogramRespList);
        }
        return respVO;
    }

    @Override
    public List<MeteringLocationRespVO> getLocationEnergyConsumption(MeteringLocationReqVO reqVO) {
        List<MeteringLocationRespVO> resultList = new ArrayList<>();
        // FIXME: 2024年10月31日 更换主键ID为 string，逻辑尚未修改
        // for (Long locationId : reqVO.getLocationIdList()){
        //     //初始化信息
        //     //获得区域名称
        //     DeviceRespDTO deviceRespDTO = deviceApi.getSpace(locationId).getCheckedData();
        //     if (ObjectUtil.isEmpty(deviceRespDTO)){
        //         //获取不到区域名称，当前区域不处理
        //         continue;
        //     }
        //     MeteringLocationRespVO respVO = MeteringLocationRespVO.builder()
        //             .name(deviceRespDTO.getSpaceName())
        //             .locationId(locationId)
        //             .value(BigDecimal.ZERO).build();
        //     //获取设备信息
        //     List<LocationDeviceRelationDO> deviceList = locationDeviceRelationMapper
        //             .selectList(new LocationDeviceRelationExportReqVO()
        //                     .setLocationId(locationId)
        //                     .setType(reqVO.getType())
        //             );
        //     //获取产品信息
        //     if (CollUtil.isEmpty(deviceList)){
        //         resultList.add(respVO);
        //         continue;
        //     }
        //     List<Long> deviceIdList = deviceList.stream()
        //             .map(LocationDeviceRelationDO::getDeviceId)
        //             .collect(Collectors.toList());
        //     List<DeviceProductInfoDTO> productInfoList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getCheckedData();
        //     //拼接索引
        //     if (CollUtil.isEmpty(productInfoList)){
        //         resultList.add(respVO);
        //         continue;
        //     }
        //     //需要根据类型拼接
        //     Set<String> indexNameList;
        //     if(EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())){
        //         // 电
        //         indexNameList = esUtils.indexNames(productInfoList.stream()
        //                 .map(dto -> String.valueOf(dto.getId()))
        //                 .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        //     } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
        //         // 水
        //         indexNameList = esUtils.indexNames(productInfoList.stream()
        //                 .map(dto -> String.valueOf(dto.getId()))
        //                 .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        //     } else {
        //         // 气
        //         indexNameList = esUtils.indexNames(productInfoList.stream()
        //                 .map(dto -> String.valueOf(dto.getId()))
        //                 .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        //     }
        //     //构建查询条件： 类型、设备信息、采集时间  聚合value
        //     //执行查询
        //     if (CollUtil.isNotEmpty(indexNameList)){
        //         try{
        //             LambdaEsQueryWrapper<ElectricMeterDocument> esQueryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
        //                     .indexName(indexNameList.toArray(new String[0]))
        //                     .in(ElectricMeterDocument::getDeviceId, deviceIdList)
        //                     .sum(ElectricMeterDocument::getValue);
        //             if (ObjectUtil.isNotEmpty(reqVO.getStartTime()) && ObjectUtil.isNotEmpty(reqVO.getEndTime())) {
        //                 esQueryWrapper.between(
        //                         ElectricMeterDocument::getCollectionTime,
        //                         LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
        //                         LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()));
        //             }
        //             SearchResponse response = electricMeterMapper.search(esQueryWrapper);
        //             if (ObjectUtil.isNotEmpty(response)){
        //                 //包装结果 MeteringEnergyRankingRespVO(区域名称[spaceName] 总能耗)
        //                 respVO.setValue(BigDecimal.valueOf(((ParsedSum)response.getAggregations().get("valueSum")).getValue()));
        //             }
        //         }catch (Exception e){
        //             //查询失败
        //             log.error("区域总能耗查询失败，当前区域id为：{}，异常信息为：{}",locationId,e.getMessage());
        //             throw exception("区域总能耗查询失败！");
        //         }
        //     }
        //     resultList.add(respVO);
        // }
        return resultList;
    }
}