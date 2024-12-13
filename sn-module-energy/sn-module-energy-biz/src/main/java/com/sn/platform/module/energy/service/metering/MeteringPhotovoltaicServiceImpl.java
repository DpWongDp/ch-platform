package com.sn.platform.module.energy.service.metering;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.page.EnergyPageResult;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.driver.model.TemplateParamDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByElectConstants;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByElectTrendConstants;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByTypeConstants;
import com.sn.platform.module.energy.api.metering.dto.MeteringEnergyOverviewDataRespDTO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonReduceTendencyCountVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CountDeviceTypeVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonMonthOutReduceVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.carbonletout.CarbonLetOutMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeelectricity.CarbonNeutralizeElectricityMapper;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.divisionconfig.DivisionConfigMapper;
import com.sn.platform.module.energy.dal.mysql.efficiencyconfig.EfficiencyConfigMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.enums.carbondataconfiguration.EnergyDeviceTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.CarbonTreeCompute;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import com.sn.platform.module.energy.enums.metering.EnergyTypeEnum;
import com.sn.platform.module.energy.service.carbondataconfiguration.CarbonDataConfigurationService;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceRelationService;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.sn.platform.framework.common.util.date.DateOrderUtils.betweenStringByType;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_ID_NOT_EXISTS;
import static com.sn.platform.module.energy.enums.DataTypeConstants.*;

@Service
@Validated
@Slf4j
public class MeteringPhotovoltaicServiceImpl implements MeteringPhotovoltaicService {

    private final EsUtils esUtils;
    private final RedisUtil redisUtil;
    private final DeviceApi deviceApi;
    private final UnitPriceService unitPriceService;
    private final DeviceLevelMapper deviceLevelMapper;
    private final ElectricMeterMapper electricMeterMapper;
    private final PropertyDocumentMapper propertyDocumentMapper;
    private final CarbonDataConfigurationService carbonDataConfigurationService;
    private final MeteringChargeStationService meteringChargeStationService;
    private final EfficiencyConfigMapper efficiencyConfigMapper;
    private final SpaceApi spaceApi;
    private final LocationDeviceRelationService locationDeviceRelationService;
    private final DivisionConfigMapper divisionConfigMapper;


    @Resource
    private CarbonLetOutMapper carbonLetOutMapper;

    @Resource
    private CarbonNeutralizeElectricityMapper carbonNeutralizeElectricityMapper;

    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;

    @SuppressWarnings("ALL")
    public MeteringPhotovoltaicServiceImpl(DeviceApi deviceApi, ElectricMeterMapper electricMeterMapper,
                                           PropertyDocumentMapper propertyDocumentMapper, CarbonDataConfigurationService carbonDataConfigurationService,
                                           MeteringChargeStationService meteringChargeStationService, UnitPriceService unitPriceService,
                                           @Lazy EsUtils esUtils, RedisUtil redisUtil, DeviceLevelMapper deviceLevelMapper,
                                           EfficiencyConfigMapper efficiencyConfigMapper, SpaceApi spaceApi,
                                           LocationDeviceRelationService locationDeviceRelationService, DivisionConfigMapper divisionConfigMapper){
        this.deviceApi = deviceApi;
        this.electricMeterMapper = electricMeterMapper;
        this.propertyDocumentMapper = propertyDocumentMapper;
        this.carbonDataConfigurationService = carbonDataConfigurationService;

        this.meteringChargeStationService = meteringChargeStationService;
        this.unitPriceService = unitPriceService;
        this.esUtils = esUtils;
        this.redisUtil = redisUtil;
        this.deviceLevelMapper = deviceLevelMapper;
        this.efficiencyConfigMapper = efficiencyConfigMapper;
        this.spaceApi = spaceApi;
        this.locationDeviceRelationService = locationDeviceRelationService;
        this.divisionConfigMapper = divisionConfigMapper;
    }

    public List<Integer> data(){
        List<Integer> list=new ArrayList<>();
        list.add(DataTypeConstants.ELECTRICITY_METER);
        list.add(DataTypeConstants.WATER_METERS);
        list.add(DataTypeConstants.THE_GAS_METER);
        return list;
    }

    @Override
    public List<ElectricMeterDocument> meteringOverviewByType(List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String deviceId) {
        // 查询
        //水、电、各类气汇总
        List<ElectricMeterDocument> typeElectData = new ArrayList<>();
        //查询能源原始数据
        if (productList.size() > 0) {
            for (ProductSimpleInfoDTO productSimpleInfoDTO : productList) {
                LambdaEsQueryWrapper<ElectricMeterDocument> wrapper = new LambdaEsQueryWrapper<>();
                Set<String> indexNames = Stream.of(productSimpleInfoDTO)
                        .map(pro -> String.valueOf(pro.getId()))
                        .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                        .filter(electricMeterMapper::existsIndex)
                        .collect(Collectors.toSet());
                if (CollectionUtils.isEmpty(indexNames)){
                    continue;
                }
                String indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get(String.valueOf(productSimpleInfoDTO.getId()));
                wrapper.indexName(indexName);
                if (beginThisMonth != null && endThisMonth != null) {
                    String begin = beginThisMonth.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    String end = endThisMonth.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    wrapper.between(ElectricMeterDocument::getCollectionTime, begin, end);
                }
                if (deviceId != null) {
                    wrapper.eq(ElectricMeterDocument::getDeviceId, deviceId);
                }
                wrapper.orderByDesc(ElectricMeterDocument::getTimestamp);
                List<ElectricMeterDocument> electricMeterDocuments = electricMeterMapper.selectList(wrapper);
                typeElectData.addAll(electricMeterDocuments);
            }
        }
        return  typeElectData;
    }

    @Override
    public List<MeteringEnergyOverviewDataRespDTO> getAllCarbonEmissions(LocalDateTime begin, LocalDateTime end) {
        List<MeteringEnergyOverviewDataRespDTO> list = new ArrayList<>();
        //碳排放量
        BigDecimal carbonOut = BigDecimal.ZERO;
        //碳减排放量
        BigDecimal carbonReOut = BigDecimal.ZERO;
        //折标煤
        BigDecimal coalOut = BigDecimal.ZERO;
        //等效植树
        BigDecimal treeOut = BigDecimal.ZERO;
        //标准转换计算碳排放量、碳减排放量、等效植树、折标煤
        CarbonMonthOutReduceVO vo = new CarbonMonthOutReduceVO();
        // 当前时间
        DateTime startTime = new DateTime(begin.toLocalDate());
        DateTime endTime =  new DateTime(end.toLocalDate());
        // 碳排放模块
        vo.setCarbonLetOut(carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO,BigDecimal::add));

        // 碳减排模块
        vo.setCarbonReduce(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

        // 获取折算煤和等效树因子
        CarbonDataConfigurationDO config = carbonDataConfigurationMapper.selectOne(Wrappers.<CarbonDataConfigurationDO>lambdaQuery()
                .eq(CarbonDataConfigurationDO::getType, Integer.valueOf(EnergyDeviceTypeEnum.ELECTRICITY.getValue()))
                .eq(CarbonDataConfigurationDO::getStatus, UseStateEnum.USE.ordinal()));

        // 碳折算煤模块
        vo.setCarbonReduceCoal(vo.getCarbonReduce().multiply(Optional.ofNullable(config).map(CarbonDataConfigurationDO::getStandardCoal)
                .map(Double::valueOf).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO)).setScale(2, RoundingMode.HALF_UP));

        // 碳等效树模块
        vo.setCarbonReduceTree(vo.getCarbonReduce().divide(CarbonTreeCompute.monthTree(), 2, RoundingMode.HALF_UP));
        carbonOut = vo.getCarbonLetOut();
        carbonReOut = vo.getCarbonReduce();
        coalOut = vo.getCarbonReduceCoal();
        treeOut = vo.getCarbonReduceTree();
        //碳排放量
        MeteringEnergyOverviewDataRespDTO carbonEmissions = new MeteringEnergyOverviewDataRespDTO();
        carbonEmissions.setName(CARBON_EMISSIONS_NAME);
        carbonEmissions.setUnit("tC02e");
        carbonEmissions.setValue(String.valueOf(carbonOut));
        list.add(carbonEmissions);
        //碳减排放量
        MeteringEnergyOverviewDataRespDTO carbonReEmissions = new MeteringEnergyOverviewDataRespDTO();
        carbonReEmissions.setName(CARBON_RE_EMISSIONS_NAME);
        carbonReEmissions.setUnit("tCO2e");
        carbonReEmissions.setValue(String.valueOf(carbonReOut));
        list.add(carbonReEmissions);
        //折标煤
        MeteringEnergyOverviewDataRespDTO coal = new MeteringEnergyOverviewDataRespDTO();
        coal.setName(COAL_NAME);
        coal.setUnit("tCO2");
        coal.setValue(String.valueOf(coalOut));
        list.add(coal);
        //等效植树
        MeteringEnergyOverviewDataRespDTO tree = new MeteringEnergyOverviewDataRespDTO();
        tree.setName(TREE_NAME);
        tree.setUnit("棵");
        tree.setValue(String.valueOf(treeOut));
        list.add(tree);
        return list;
    }

    @Override
    public MeteringBaseInformationVO basicInformation() {
        List<ProductSimpleInfoDTO> productList = deviceApi.getProductListByCode(GF_JCXX).getCheckedData();
        JSONObject data = new JSONObject();
        TemplateParamDTO deviceMe = new TemplateParamDTO();
        if (CollectionUtils.isNotEmpty(productList) && StringUtils.isNotBlank(productList.get(0).getMetadata())) {
            deviceMe = JSON.parseObject(JSON.parse(productList.get(0).getMetadata()).toString(), TemplateParamDTO.class);
            data = JSONUtil.parseObj(deviceMe.getProperty().get(0).getDefaultValue());
        }
        MeteringBaseInformationVO result = new MeteringBaseInformationVO();
        result.setType(data.getStr("type"));
        result.setArea(data.getStr("area"));
        result.setGridTime(data.getStr("gridTime"));
        result.setInstalledCapacity(data.getBigDecimal("installedCapacity"));
        result.setPanels(data.getInt("panels"));
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setProductCodes(INVERTER);
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        result.setInverters(byDeviceCode.getCheckedData().size());
        return result;
    }

    @Override
    public MeteringElectStaticVO electStatic() {
        MeteringElectStaticVO result = new MeteringElectStaticVO();
        result.setToday(BigDecimal.ZERO);
        result.setTodayIncome(BigDecimal.ZERO);
        result.setThisMonth(BigDecimal.ZERO);
        result.setThisMonthIncome(BigDecimal.ZERO);
        result.setThisYear(BigDecimal.ZERO);
        result.setThisYearIncome(BigDecimal.ZERO);
        result.setTotal(BigDecimal.ZERO);
        result.setTotalIncome(BigDecimal.ZERO);
        //今日
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(INVERTER);
        allProductList = allProductListByCode.getCheckedData();
        DateTime begin = DateUtil.beginOfDay(new Date());
        DateTime end = DateUtil.endOfDay(new Date());
        List<ElectricMeterDocument> todayList = meteringOverviewByType(allProductList , begin.toLocalDateTime(), end.toLocalDateTime(), null);
        BigDecimal today = todayList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        //本月
        begin = DateUtil.beginOfMonth(new Date());
        end = DateUtil.endOfMonth(new Date());
        List<ElectricMeterDocument> thisMonthList = meteringOverviewByType( allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), null);
        BigDecimal thisMonth = thisMonthList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        //本年
        begin = DateUtil.beginOfYear(new Date());
        end = DateUtil.endOfYear(new Date());
        List<ElectricMeterDocument> thisYearList = meteringOverviewByType(allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), null);
        BigDecimal thisYear = thisYearList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        //累计
        List<ElectricMeterDocument> totalList = meteringOverviewByType(allProductList, null, null, null);
        BigDecimal total = totalList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal price = obtainPriceFee();
        result.setToday(today);
        result.setTodayIncome(today.multiply(price));
        result.setThisMonth(thisMonth);
        result.setThisMonthIncome(thisMonth.multiply(price));
        result.setThisYear(thisYear);
        result.setThisYearIncome(thisYear.multiply(price));
        result.setTotal(total);
        result.setTotalIncome(total.multiply(price));
        return result;
    }

    @Override
    public MeteringInverterStatusVO inverterStatus(String productCode) {
        MeteringInverterStatusVO result = new MeteringInverterStatusVO();
        CommonResult<DeviceStatusDTO> status = deviceApi.countDeviceStatus(productCode);
        DeviceStatusDTO statusCheckedData = status.getCheckedData();
        BeanUtil.copyProperties(statusCheckedData, result);
        return result;
    }

    @Override
    public MeteringWeatherStatusVO weatherInform() {
        MeteringWeatherStatusVO result = new MeteringWeatherStatusVO();
        CommonResult<List<LatestWeatherStation>> weatherRecord = deviceApi.getWeatherRecord();
        List<LatestWeatherStation> checkedData = weatherRecord.getCheckedData();
        if (checkedData.size() > 0) {
            BeanUtil.copyProperties(checkedData.get(0), result);
        }
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespVO electGenerateTrend(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(INVERTER);
        //发电量
        List<BigDecimal> total = new ArrayList<>();
        //自用量
        List<BigDecimal> use = new ArrayList<>();
        //售电量
        List<BigDecimal> sale = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getType());
        allProductList = allProductListByCode.getCheckedData();
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 1, null, null);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                BigDecimal electTotal = BigDecimal.ZERO;
                for (String ty : type) {
                    //汇总光伏板用电量与发电量
                    List<ElectricMeterDocument> elect = meteringOverviewByType(productMap.get(ty), startParse, endParse, null);
                    electTotal = elect.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    total.add(electTotal);
                }
                //售电
                List<PropertyDocument> saleElect = meteringUseSaleOverviewByType(true, dateType, null, allProductList, startParse, endParse, RAP);
                BigDecimal saleElectTotal = saleElect.stream().map(a->new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                sale.add(saleElectTotal);
                //自用
                BigDecimal useElectTotal = electTotal.subtract(saleElectTotal);
                use.add(useElectTotal);
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7));
                }else{
                    xData.add(start.substring(0, 10));
                }
            }
        }
        yData.put(EnergyOverviewByElectTrendConstants.TOTAL.getTitle(), total);
        yData.put(EnergyOverviewByElectTrendConstants.USE.getTitle(), use);
        yData.put(EnergyOverviewByElectTrendConstants.SALE.getTitle(), sale);
        respDTO.setChartData(yData);
        respDTO.setXData(xData);
        return respDTO;
    }

    @Override
    public MeteringCommonProportionDataRespVO equivalentElectHour(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(INVERTER);
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(INVERTER);
        allProductList = allProductListByCode.getCheckedData();
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        //发电量
        List<BigDecimal> total = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 1, null, null);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                for (String ty : type) {
                    //汇总光伏板用电量与发电量
                    List<ElectricMeterDocument> elect = meteringOverviewByType(productMap.get(ty), startParse, endParse, null);
                    BigDecimal electTotal = elect.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //逆变器功率
                    List<PropertyDocument> powerList = meteringUseSaleOverviewValueByType(null, allProductList, startParse, endParse, ELECT);
                    BigDecimal power = powerList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //等效发电时长
                    total.add(power.equals(BigDecimal.ZERO)?BigDecimal.ZERO:electTotal.divide(power ,2, RoundingMode.HALF_UP));
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7).replace("-0","-"));
                }else{
                    xData.add(start.substring(0, 10).replace("-0","-"));
                }
            }
        }
        yData.put("等效发电时长", total);
        respDTO.setChartData(yData);
        respDTO.setXData(xData);
        return respDTO;
    }

    @Override
    public MeteringCommonProportionDataRespVO powerGenerationRevenue(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(INVERTER);
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getType());
        allProductList = allProductListByCode.getCheckedData();
        //总收益
        List<BigDecimal> total = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 1, null, null);
        BigDecimal price = obtainPriceFee();
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                BigDecimal timePrice = BigDecimal.ZERO;
                //售电量
                List<PropertyDocument> saleElect = meteringUseSaleOverviewByType(false, dateType, null,allProductList, startParse, endParse, RAP);
                for (String ty : type) {
                    //总发电
                    //汇总光伏板用电量与发电量
                    List<ElectricMeterDocument> elect = meteringOverviewByType(productMap.get(ty), startParse, endParse, null);
                    BigDecimal electTotal = elect.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    timePrice = elect.size()>0?elect.get(0).getUnitPrice():BigDecimal.ZERO;

                    BigDecimal saleElectTotal = saleElect.stream().map(a->new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //自用量
                    BigDecimal useElectTotal = electTotal.subtract(saleElectTotal);
                    //售电收益
                    BigDecimal saleIncome = price.multiply(saleElectTotal);
                    //自用收益
                    BigDecimal selfIncome = timePrice.multiply(useElectTotal);
                    total.add(saleIncome.add(selfIncome));
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7).replace("-0","-"));
                }else{
                    xData.add(start.substring(0, 10).replace("-0","-"));
                }
            }
        }
        yData.put("发电收益", total);
        respDTO.setChartData(yData);
        respDTO.setXData(xData);
        return respDTO;
    }

    private void calcStandardResult(LocalDateTime firstDayOfYear, LocalDateTime lastDayOfYear, List<String> type, BigDecimal carbonOut, BigDecimal carbonReOut, BigDecimal coalOut, BigDecimal treeOut) {
        List<CarbonDataConfigurationDO> config = carbonDataConfigurationService.getCarbonDataConfigurationList(new CarbonDataConfigurationExportReqVO());
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        if (type.size()>0) {
            for (String ty : type) {
                CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
                List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
                productMap.put(ty, productList);
            }
        }
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        for (String ty : type) {
            CarbonDataConfigurationDO tyConfig;
            tyConfig = new CarbonDataConfigurationDO();
            tyConfig.setCarbonDioxide("1");
            tyConfig.setCarbonCoefficient("1");
            tyConfig.setStandardCoal("1");
            if (ty.equals(EnergyOverviewByTypeConstants.WATER_SUMMARY_PRODUCT_CODES.getType())) {
                //水
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con-> Objects.equals(con.getType(), EnergyTypeConstants.WATER.getKey())).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }else if (ty.equals(EnergyOverviewByTypeConstants.ELECT_SUMMARY_PRODUCT_CODES.getType())) {
                //电
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con-> Objects.equals(con.getType(), EnergyTypeConstants.ELECT.getKey())).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }else {
                //气
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con-> Objects.equals(con.getType(), EnergyTypeConstants.GAS.getKey())).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }
            List<ElectricMeterDocument> thisYearElectricMeterDocuments = meteringOverviewByType(productMap.get(ty), firstDayOfYear, lastDayOfYear, null);
            BigDecimal reduce = thisYearElectricMeterDocuments.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
            carbonOut = carbonOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonDioxide())));
            carbonReOut = carbonReOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonCoefficient())));
            coalOut = coalOut.add(reduce.multiply(new BigDecimal(tyConfig.getStandardCoal())));
            treeOut = treeOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonDioxide())));
        }
    }

    /**
     * 获取读数属性时间段内值（读数）
     *
     * @param dateType
     * @param deviceId
     * @param productList
     * @param beginThisMonth
     * @param endThisMonth
     * @param attr
     * @return {@link List< PropertyDocument>}
     * @author ZHH
     */
    @Override
    public List<PropertyDocument> meteringUseSaleOverviewByType(boolean thisDate, String dateType, String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr) {
        // 查询
        List<PropertyDocument> typeElectData = new ArrayList<>();
        //查询能源原始数据
        if (productList.size() > 0) {
            for (ProductSimpleInfoDTO productSimpleInfoDTO : productList) {
                //本次最后一次读数
                List<PropertyDocument> thisTimeLastRecord =  getDataLastTime(productSimpleInfoDTO, beginThisMonth, endThisMonth, deviceId, attr);
                if (attr.equals(RAP)) {
                    //上次最后一次读数
                    ChronoUnit date = ChronoUnit.HOURS;
                    if (dateType.equals(DateTypeEnum.DAY.getValue())) {
                        date = ChronoUnit.DAYS;
                    }
                    if (dateType.equals(DateTypeEnum.MONTH.getValue())) {
                        date = ChronoUnit.MONTHS;
                        if (thisDate) {
                            date = ChronoUnit.DAYS;
                        }
                    }
                    if (dateType.equals(DateTypeEnum.YEAR.getValue())) {
                        date = ChronoUnit.YEARS;
                        if (thisDate) {
                            date = ChronoUnit.MONTHS;
                        }
                    }
                    //上一次时间维度最后一条
                    List<PropertyDocument> lastTimeLastRecord =  getDataLastTime(productSimpleInfoDTO, beginThisMonth.minus(10, date), endThisMonth.minus(1, date), deviceId, attr);
                    if (thisTimeLastRecord.size() > 0) {
                        if (lastTimeLastRecord.size() > 0) {
                            BigDecimal subtract = new BigDecimal(thisTimeLastRecord.get(0).getValue()).subtract(new BigDecimal(lastTimeLastRecord.get(0).getValue()));
                            if (subtract.compareTo(BigDecimal.ZERO) <= 0) {
                                subtract = BigDecimal.ZERO;
                            }
                            thisTimeLastRecord.get(0).setValue(String.valueOf(subtract));
                        }
                    }
                }
                typeElectData.addAll(thisTimeLastRecord);
            }
        }
        return  typeElectData;
    }

    /**
     * 获取属性时间段内值(实时值)
     * @param deviceId
     * @param productList
     * @param beginThisMonth
     * @param endThisMonth
     * @param attr
     * @return {@link List< PropertyDocument>}
     * @author ZHH
     */
    @Override
    public List<PropertyDocument> meteringUseSaleOverviewValueByType(String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr) {
        // 查询
        List<PropertyDocument> typeElectData = new ArrayList<>();
        //查询能源原始数据
        if (productList.size() > 0) {
            for (ProductSimpleInfoDTO productSimpleInfoDTO : productList) {
                //本次最后一次读数
                List<PropertyDocument> thisTimeLastRecord =  getDataLastTime(productSimpleInfoDTO, beginThisMonth, endThisMonth, deviceId, attr);
                typeElectData.addAll(thisTimeLastRecord);
            }
        }
        return  typeElectData;
    }

    private List<PropertyDocument> getDataLastTime(ProductSimpleInfoDTO productSimpleInfoDTO, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String deviceId, String attr) {
        LambdaEsQueryWrapper<PropertyDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = Stream.of(productSimpleInfoDTO)
                .map(pro -> String.valueOf(pro.getId()))
                .map(PropertyDocumentMapper.getAndFormatIndexNameAlias::get)
                .filter(propertyDocumentMapper::existsIndex)
                .collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(indexNames)){
            return new ArrayList<>();
        }
        String indexName = PropertyDocumentMapper.getAndFormatIndexNameAlias.get(String.valueOf(productSimpleInfoDTO.getId()));
        wrapper.indexName(indexName);
        if (beginThisMonth != null && endThisMonth != null) {
            String begin = beginThisMonth.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String end = endThisMonth.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            wrapper.between(PropertyDocument::getCreateTime, begin, end);
        }
        wrapper.eq(PropertyDocument::getProperty, attr);
        if (deviceId != null) {
            wrapper.eq(PropertyDocument::getDeviceId, deviceId);
        }
        wrapper.orderByDesc(PropertyDocument::getTimestamp)
                .limit(1);
        return propertyDocumentMapper.selectList(wrapper);
    }

    @Override
    public EnergyPageResult<MeteringPowerStaticVO> generationStatistics(MeteringEnergyPageReqVO pageVO) {
        EnergyPageResult<MeteringPowerStaticVO> pageResult;
        List<MeteringPowerStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        result = obtainElectCountByDateType( pageVO.getDeviceCode(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        pageResult =  new EnergyPageResult<>(pageVO.getPageNo(), pageVO.getPageSize(), result);
        return pageResult;
    }

    @Override
    public EnergyPageResult<MeteringPowerBenefitStaticVO> electBenefitStatic(MeteringEnergyPageReqVO pageVO) {
        EnergyPageResult<MeteringPowerBenefitStaticVO> pageResult;
        List<MeteringPowerBenefitStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        BigDecimal price = obtainPriceFee();
        //获取汇总收益
        result = obtainFeeByDateType( countType, pageVO.getBeginTime(), pageVO.getEndTime(), price);
        pageResult =  new EnergyPageResult<>(pageVO.getPageNo(), pageVO.getPageSize(), result);
        return pageResult;
    }

    @Override
    public List<MeteringPowerStaticVO> generationStatisticsExport(MeteringEnergyPageReqVO pageVO) {
        List<MeteringPowerStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        result = obtainElectCountByDateType( pageVO.getDeviceCode(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        return result;
    }

    @Override
    public List<MeteringEquipmentMonitoringRespVO> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO) {
        List<MeteringEquipmentMonitoringRespVO> resp = new ArrayList<>();
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        if (StringUtils.isNotBlank(equipmentMonitoringVO.getDeviceName())) {
            queryRespDTO.setDeviceName(equipmentMonitoringVO.getDeviceName());
        }
        if (StringUtils.isNotBlank(equipmentMonitoringVO.getDeviceCode())) {
            queryRespDTO.setDeviceCode(equipmentMonitoringVO.getDeviceCode());
        }
        if (StringUtils.isNotBlank(equipmentMonitoringVO.getState())) {
            queryRespDTO.setState(equipmentMonitoringVO.getState());
        }
        queryRespDTO.setProductCodes(INVERTER);
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        List<DeviceRespDTO> deviceList = byDeviceCode.getCheckedData();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(INVERTER);
        List<ProductSimpleInfoDTO> productList = allProductListByCode.getCheckedData();
        BigDecimal price = obtainPriceFee();
        for (DeviceRespDTO device : deviceList) {
            MeteringEquipmentMonitoringRespVO te = new MeteringEquipmentMonitoringRespVO();
            BeanUtil.copyProperties(device, te);
            //逆变器发电量
            List<ElectricMeterDocument> electList = meteringOverviewByType(productList, null, null, String.valueOf(te.getId()));
            BigDecimal total = electList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
            te.setTotal(total);
            te.setTotalIncome(price.multiply(total));
            resp.add(te);
        }
        return resp;
    }

    @Override
    public MeteringPowerStaticVO generationStatisticsOverview(MeteringEnergyPageReqVO pageVO) {
        MeteringPowerStaticVO result = new MeteringPowerStaticVO();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MeteringPowerStaticVO>  resultTemp = obtainElectCountByDateType( pageVO.getDeviceCode(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        if (resultTemp.size() > 0) {
            result = resultTemp.stream()
                    .reduce((a, b) -> {
                        a.setPowerGeneration(a.getPowerGeneration().add(b.getPowerGeneration()));
                        a.setDuration(a.getDuration().add(b.getDuration()));
                        return a;
                    }).orElse(new MeteringPowerStaticVO());
            return result;
        }
        return result;
    }

    @Override
    public MeteringPowerBenefitStaticVO electBenefitStaticOverview(MeteringEnergyPageReqVO pageVO) {
        MeteringPowerBenefitStaticVO result = new MeteringPowerBenefitStaticVO();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        BigDecimal price = obtainPriceFee();
        List<MeteringPowerBenefitStaticVO>  resultTemp = obtainFeeByDateType(countType, pageVO.getBeginTime(), pageVO.getEndTime(), price);
        if (resultTemp.size() > 0) {
            result = resultTemp.stream()
                    .reduce((a, b) -> {
                        a.setTotal(a.getTotal().add(b.getTotal()));
                        a.setTotalIncome(a.getTotalIncome().add(b.getTotalIncome()));
                        a.setSelf(a.getSelf().add(b.getSelf()));
                        a.setSelfIncome(a.getSelfIncome().add(b.getSelfIncome()));
                        a.setSale(a.getSale().add(b.getSale()));
                        a.setSaleIncome(a.getSaleIncome().add(b.getSaleIncome()));
                        return a;
                    }).orElse(new MeteringPowerBenefitStaticVO());
            return result;
        }
        return result;
    }

    @Override
    public MeteringOverviewBaseInformationVO basicInformationOverview() {
        List<ProductSimpleInfoDTO> productList = deviceApi.getProductListByCode(GF_JCXX).getCheckedData();
        JSONObject data = new JSONObject();
        TemplateParamDTO deviceMe = new TemplateParamDTO();
        if (productList.size() > 0 && StringUtils.isNotBlank(productList.get(0).getMetadata())) {
            deviceMe = JSON.parseObject(JSON.parse(productList.get(0).getMetadata()).toString(), TemplateParamDTO.class);
            data = JSONUtil.parseObj(deviceMe.getProperty().get(0).getDefaultValue());
        }
        MeteringOverviewBaseInformationVO result = new MeteringOverviewBaseInformationVO();
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setProductCodes(INVERTER);
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        result.setGfbNumber(Integer.valueOf(data.get("panels").toString()));
        result.setNbqNumber(byDeviceCode.getCheckedData().size());
        result.setInstalledCapacity(new BigDecimal(data.get("installedCapacity").toString()));
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal electHour = BigDecimal.ZERO;
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(INVERTER);
        allProductList = allProductListByCode.getCheckedData();
        LocalDateTime begin = LocalDateTime.now().minus(30, ChronoUnit.YEARS);
        LocalDateTime end = LocalDateTime.now();
        //累计
        List<ElectricMeterDocument> totalList = meteringOverviewByType(allProductList, begin, end, null);
        total = totalList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        //累计等效发电时长
        List<DeviceRespDTO> deviceList = byDeviceCode.getCheckedData();
        for (DeviceRespDTO deviceRespDTO : deviceList) {
            List<MeteringPowerStaticVO> temp = new ArrayList<>();
            DateTypeEnum countType = DateTypeEnum.of("DATE", DateTypeEnum.YEAR.getValue());
            temp = obtainElectCountByDateType( deviceRespDTO.getDeviceCode(), countType, begin.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),  end.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            electHour = electHour.add(temp.stream().map(MeteringPowerStaticVO::getDuration).reduce(BigDecimal.ZERO, BigDecimal::add));
        }
        //总收益
        MeteringPowerBenefitStaticVO meteringPowerBenefitStaticVO = electBenefitStaticOverview(new MeteringEnergyPageReqVO().setDateType("year").setBeginTime(begin.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).setEndTime(end.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))));
        result.setTotal(total);
        result.setIncome(meteringPowerBenefitStaticVO.getTotalIncome());
        result.setElectHour(electHour);
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespVO electStaticOverview(String dateType) {
        return electGenerateTrend(dateType);
    }

    @Override
    public MeteringCommonProportionDataRespVO inverterStatusOverview(String dateType) {
        return meteringChargeStationService.chargeTrend(dateType);
    }

    @Override
    public MeteringOverviewChargeInformationVO chargeInform() {
        MeteringOverviewChargeInformationVO result = new MeteringOverviewChargeInformationVO();
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal chargeTime = BigDecimal.ZERO;
        BigDecimal chargeCapacity = BigDecimal.ZERO;
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getType());
        allProductList = allProductListByCode.getCheckedData();
        //累计
        List<PropertyDocument> totalList = meteringChargeStationService.meteringUseSaleOverviewByType(null, allProductList, null, null, CH_CAPACITY);
        chargeCapacity = totalList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电收益
        List<PropertyDocument> totalIncomeList = meteringChargeStationService.meteringUseSaleOverviewByType(null, allProductList, null, null, CH_FEE);
        income = totalIncomeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电时长
        List<PropertyDocument> chargeTimeList = meteringChargeStationService.meteringUseSaleOverviewByType(null, allProductList, null, null, CH_TIME);
        chargeTime = chargeTimeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        result.setIncome(income);
        result.setChargeTime(chargeTime);
        result.setChargeCapacity(chargeCapacity);
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setProductCodes(CHARGING_STATION_METER);
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        result.setTotal(byDeviceCode.getCheckedData().size());
        return result;
    }

    @Override
    public List<MeteringPowerBenefitStaticVO> electBenefitStaticExport(MeteringEnergyPageReqVO pageVO) {
        List<MeteringPowerBenefitStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        BigDecimal price = obtainPriceFee();
        //获取汇总收益
        result = obtainFeeByDateType( countType, pageVO.getBeginTime(), pageVO.getEndTime(), price);
        return result;
    }

    /**
     * 获取时间维度计算自用收益、售电、总收益
     *
     * @param dateType
     * @param beginTime
     * @param endTime
     * @param price
     * @return {@link List<MeteringPowerBenefitStaticVO>}
     * @author ZHH
     */
    private List<MeteringPowerBenefitStaticVO> obtainFeeByDateType(DateTypeEnum dateType, String beginTime, String endTime, BigDecimal price ){
        List<MeteringPowerBenefitStaticVO> result = new ArrayList<>();
        //产品code
        List<String> type = new ArrayList<>();
        type.add(INVERTER);
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getType());
        allProductList = allProductListByCode.getCheckedData();
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        //小时统计收益
        List<MeteringPowerBenefitStaticVO> hour = new ArrayList<>();
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType.getValue(), 3, beginTime, endTime);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                MeteringPowerBenefitStaticVO powerBenefit = new MeteringPowerBenefitStaticVO();
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                //电时价
                BigDecimal timePrice = BigDecimal.ZERO;
                //售电量
                List<PropertyDocument> saleElect = meteringUseSaleOverviewByType(false, dateType.getValue(), null,allProductList, startParse, endParse, RAP);
                for (String ty : type) {
                    //汇总光伏板用电量与发电量
                    List<ElectricMeterDocument> elect = meteringOverviewByType(productMap.get(ty), startParse, endParse, null);
                    BigDecimal electTotal = elect.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    timePrice = elect.size()>0?elect.get(0).getUnitPrice():BigDecimal.ZERO;
                    BigDecimal saleElectTotal = saleElect.stream().map(a->new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //自用量
                    BigDecimal useElectTotal = electTotal.subtract(saleElectTotal);
                    //售电收益
                    BigDecimal saleIncome = price.multiply(saleElectTotal);
                    //自用收益
                    BigDecimal selfIncome = timePrice.multiply(useElectTotal);
                    powerBenefit.setTotal(electTotal);
                    //总收益
                    powerBenefit.setTotalIncome(saleIncome.add(selfIncome));
                    powerBenefit.setSelf(useElectTotal);
                    powerBenefit.setSelfPrice(timePrice);
                    //自用收益
                    powerBenefit.setSelfIncome(selfIncome);
                    powerBenefit.setSale(saleElectTotal);
                    powerBenefit.setSalePrice(price);
                    //售电收益
                    powerBenefit.setSaleIncome(saleIncome);
                }
                powerBenefit.setTime(start);
                hour.add(powerBenefit);
            }
        }
        if (DateTypeEnum.MONTH.equals(dateType)) {
            result = getResultByDateType("yyyy-MM", hour);
        } else if (DateTypeEnum.YEAR.equals(dateType)) {
            result = getResultByDateType("yyyy", hour);
        } else if (DateTypeEnum.DAY.equals(dateType)) {
            result = getResultByDateType("yyyy-MM-dd", hour);
        } else if (DateTypeEnum.HOUR.equals(dateType)) {
            result = getResultByDateType("yyyy-MM-dd HH", hour);
        }
        return result;
    }

    private List<MeteringPowerBenefitStaticVO> getResultByDateType(String dateFormat, List<MeteringPowerBenefitStaticVO> hour) {
        List<MeteringPowerBenefitStaticVO> result = new ArrayList<>();
        Map<String, List<MeteringPowerBenefitStaticVO>> time = hour.stream().collect(Collectors.groupingBy(item -> {
            try {
                return new SimpleDateFormat(dateFormat).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getTime()));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }, Collectors.toList()));
        time.forEach((ti, hoList)->{
            MeteringPowerBenefitStaticVO temp = new MeteringPowerBenefitStaticVO();
            //总电
            BigDecimal electTotal = hoList.stream().map(MeteringPowerBenefitStaticVO::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
            //售电量
            BigDecimal saleElectTotal = hoList.stream().map(MeteringPowerBenefitStaticVO::getSale).reduce(BigDecimal.ZERO, BigDecimal::add);
            //自用量
            BigDecimal useElectTotal = hoList.stream().map(MeteringPowerBenefitStaticVO::getSelf).reduce(BigDecimal.ZERO, BigDecimal::add);
            //售电收益
            BigDecimal saleIncome = hoList.stream().map(MeteringPowerBenefitStaticVO::getSaleIncome).reduce(BigDecimal.ZERO, BigDecimal::add);
            //自用收益
            BigDecimal selfIncome = hoList.stream().map(MeteringPowerBenefitStaticVO::getSelfIncome).reduce(BigDecimal.ZERO, BigDecimal::add);
            //总收益
            BigDecimal totalIncome = hoList.stream().map(MeteringPowerBenefitStaticVO::getTotalIncome).reduce(BigDecimal.ZERO, BigDecimal::add);
            temp.setTime(ti);
            temp.setTotal(electTotal);
            //总收益
            temp.setTotalIncome(totalIncome);
            temp.setSelf(useElectTotal);
            //自用收益
            temp.setSelfIncome(selfIncome);
            temp.setSale(saleElectTotal);
            if (electTotal.compareTo(BigDecimal.ZERO) > 0) {
                temp.setSalePrice(hoList.get(0).getSalePrice());
                temp.setSelfPrice(hoList.get(0).getSelfPrice());
            }else {
                temp.setSalePrice(BigDecimal.ZERO);
                temp.setSelfPrice(BigDecimal.ZERO);
            }
            //售电收益
            temp.setSaleIncome(saleIncome);
            result.add(temp);
        });
        result.sort(Comparator.comparing(MeteringPowerBenefitStaticVO::getTime));
        return result;
    }


    /**
     * 获取时间维度计算逆变器数据统计
     *
     * @param deviceCode 变压器
     * @param dateType
     * @param beginTime
     * @param endTime
     * @return {@link List<MeteringPowerStaticVO>}
     * @author ZHH
     */
    private List<MeteringPowerStaticVO> obtainElectCountByDateType(String deviceCode, DateTypeEnum dateType, String beginTime, String endTime){
        List<MeteringPowerStaticVO> result = new ArrayList<>();
        DeviceRespDTO device = new DeviceRespDTO();
        if (StringUtils.isNotBlank(deviceCode)) {
            device = deviceApi.getByDeviceCode(new DeviceQueryRespDTO().setDeviceCode(deviceCode)).getCheckedData();
        }
        String deviceId = null;
        if (device == null) {
            return result;
        }
        deviceId = String.valueOf(device.getId());
        //产品code
        String type = INVERTER;
        CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(type);
        List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
        //小时统计收益
        List<MeteringPowerStaticVO> hour = new ArrayList<>();
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType.getValue(), 3, beginTime, endTime);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                MeteringPowerStaticVO powerBenefit = new MeteringPowerStaticVO();
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                //逆变器功率
                List<PropertyDocument> powerList = meteringUseSaleOverviewValueByType(deviceId, productList, startParse, endParse, ELECT);
                BigDecimal power = powerList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                powerBenefit.setAveragePower(power);
                //逆变器发电量
                List<ElectricMeterDocument> electList = meteringOverviewByType(productList, startParse, endParse, deviceId);
                BigDecimal total = electList.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                powerBenefit.setPowerGeneration(total);
                powerBenefit.setDeviceName(device.getDeviceName());
                powerBenefit.setTime(start);
                hour.add(powerBenefit);
            }
        }
        //计算平均功率与总电量
        if (DateTypeEnum.MONTH.equals(dateType)) {
            result = getElectResultByDateType(dateType,"yyyy-MM", hour);
        } else if (DateTypeEnum.YEAR.equals(dateType)) {
            result = getElectResultByDateType(dateType, "yyyy", hour);
        } else if (DateTypeEnum.DAY.equals(dateType)) {
            result = getElectResultByDateType(dateType, "yyyy-MM-dd", hour);
        } else if (DateTypeEnum.HOUR.equals(dateType)) {
            result = getElectResultByDateType(dateType, "yyyy-MM-dd HH", hour);
        }
        return result;
    }

    private List<MeteringPowerStaticVO> getElectResultByDateType(DateTypeEnum dateType, String dateFormat, List<MeteringPowerStaticVO> hour) {
        List<MeteringPowerStaticVO> result = new ArrayList<>();
        Map<String, List<MeteringPowerStaticVO>> time = hour.stream().collect(Collectors.groupingBy(item -> {
            try {
                return new SimpleDateFormat(dateFormat).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getTime()));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }, Collectors.toList()));
        time.forEach((ti, hoList)->{
            //计算平均功率
            long average = 1;
            MeteringPowerStaticVO temp = new MeteringPowerStaticVO();
            if (hoList.size() > 0) {
                temp.setDeviceName(hoList.get(0).getDeviceName());
            }
            //逆变器功率
            BigDecimal power = hoList.stream().map(MeteringPowerStaticVO::getAveragePower).reduce(BigDecimal.ZERO, BigDecimal::add);
            //逆变器发电量
            BigDecimal total = hoList.stream().map(MeteringPowerStaticVO::getPowerGeneration).reduce(BigDecimal.ZERO, BigDecimal::add);
            average = betweenStringByType(dateType.getValue(), ti,  dateFormat);
            //逆变器功率
            temp.setAveragePower(power);
            //逆变器发电量
            temp.setPowerGeneration(total);
            //等效发电时长
            temp.setDuration(temp.getAveragePower().setScale(0, RoundingMode.HALF_UP).equals(BigDecimal.ZERO)?BigDecimal.ZERO:total.divide(temp.getAveragePower(), 2, RoundingMode.HALF_UP));
            temp.setTime(ti);
            result.add(temp);
        });
        result.sort(Comparator.comparing(MeteringPowerStaticVO::getTime));
        return result;
    }

    private BigDecimal obtainPriceFee(){
        LocalDateTime now = LocalDateTime.now();
        UnitPriceDO unitPriceDO = unitPriceService.getBaseMapper()
                .selectOne(Wrappers.<UnitPriceDO>lambdaQuery()
//                        .le(UnitPriceDO::getStartDate, now)
                        .eq(UnitPriceDO::getName, "光伏售电电价")
//                        .gt(UnitPriceDO::getEndDate, now)
                        .eq(UnitPriceDO::getEnabled, 1)
                        .last("limit 1"));
        // 默认价格 0
        BigDecimal energyPrice = Optional.ofNullable(unitPriceDO)
                .map(UnitPriceDO::getUnitPrice)
                .map(BigDecimal::new)
                .orElse(BigDecimal.ZERO);
        return energyPrice;
    }

    @Override
    public EnergyMonthElectWaterGasVO countEnergyToMonth(Integer gasType) {
        EnergyMonthElectWaterGasVO vo = EnergyMonthElectWaterGasVO.of();

        // 当前时间
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        DateTime endTime = DateUtil.endOfMonth(new Date());
        // 当前时间 - 1个月
        DateTime monthStartTime = DateUtil.offsetMonth(startTime, -1);
        DateTime monthEndTime = DateUtil.offsetMonth(endTime, -1);
        // 当前时间 - 1年
        DateTime yearStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
        DateTime yearEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);

        // 本月用电量
        List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有电表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));

        List<DeviceProductInfoDTO> productList;
        Set<String> indexNames;

        if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(deviceList)){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();

            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            // 如果没有索引则全部赋0
            if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(indexNames)){
                SearchResponse thisMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime),
                                LocalDateTimeUtils.getTimestamp(endTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setElect(BigDecimal.valueOf(((ParsedSum) thisMonth.getAggregations().get("valueSum")).getValue()));

                SearchResponse lastMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(monthStartTime),
                                LocalDateTimeUtils.getTimestamp(monthEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setElectMonthQoq(BigDecimal.valueOf(((ParsedSum) lastMonth.getAggregations().get("valueSum")).getValue()));

                SearchResponse yearMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(yearStartTime),
                                LocalDateTimeUtils.getTimestamp(yearEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setElectYearYoy(BigDecimal.valueOf(((ParsedSum) yearMonth.getAggregations().get("valueSum")).getValue()));

                vo.setElectQoq(vo.getElectMonthQoq().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getElect().subtract(vo.getElectMonthQoq()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getElectMonthQoq(), 2, RoundingMode.HALF_UP));

                vo.setElectYoy(vo.getElectYearYoy().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getElect().subtract(vo.getElectYearYoy()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getElectYearYoy(), 2, RoundingMode.HALF_UP));
            }
        }

        // 本月用水量
        deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有水表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));

        if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(deviceList)){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();

            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            // 如果没有索引则全部赋0
            if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(indexNames)){
                SearchResponse thisMonthWater = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime.toLocalDateTime()),
                                LocalDateTimeUtils.getTimestamp(endTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setWater(BigDecimal.valueOf(((ParsedSum) thisMonthWater.getAggregations().get("valueSum")).getValue()));

                SearchResponse lastMonthWater = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(monthStartTime),
                                LocalDateTimeUtils.getTimestamp(monthEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setWaterMonthQoq(BigDecimal.valueOf(((ParsedSum) lastMonthWater.getAggregations().get("valueSum")).getValue()));

                SearchResponse yearMonthWater = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(yearStartTime),
                                LocalDateTimeUtils.getTimestamp(yearEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setWaterYearYoy(BigDecimal.valueOf(((ParsedSum) yearMonthWater.getAggregations().get("valueSum")).getValue()));

                vo.setWaterQoq(vo.getWaterMonthQoq().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getWater().subtract(vo.getWaterMonthQoq()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getWaterMonthQoq(), 2, RoundingMode.HALF_UP));

                vo.setWaterYoy(vo.getWaterYearYoy().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getWater().subtract(vo.getWaterYearYoy()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getWaterYearYoy(), 2, RoundingMode.HALF_UP));
            }
        }

        // 本月用气量
        deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有气表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
        if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(deviceList)){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(gasType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(gasType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(gasType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(gasType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else {
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }
            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);

            // 如果没有索引则全部赋0
            if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(indexNames)){
                SearchResponse thisMonthGas = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime),
                                LocalDateTimeUtils.getTimestamp(endTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setGas(BigDecimal.valueOf(((ParsedSum) thisMonthGas.getAggregations().get("valueSum")).getValue()));

                SearchResponse lastMonthGas = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(monthStartTime),
                                LocalDateTimeUtils.getTimestamp(monthEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setGasMonthQoq(BigDecimal.valueOf(((ParsedSum) lastMonthGas.getAggregations().get("valueSum")).getValue()));

                SearchResponse yearMonthGas = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(yearStartTime),
                                LocalDateTimeUtils.getTimestamp(yearEndTime))
                        .sum(ElectricMeterDocument::getValue));
                vo.setGasYearYoy(BigDecimal.valueOf(((ParsedSum) yearMonthGas.getAggregations().get("valueSum")).getValue()));

                vo.setGasQoq(vo.getGasMonthQoq().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getGas().subtract(vo.getGasMonthQoq()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getGasMonthQoq(), 2, RoundingMode.HALF_UP));

                vo.setGasYoy(vo.getGasYearYoy().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                        vo.getGas().subtract(vo.getGasYearYoy()).multiply(BigDecimal.valueOf(100))
                                .divide(vo.getGasYearYoy(), 2, RoundingMode.HALF_UP));
            }
        }
        return vo;
    }

    @Override
    public EnergyExpendAnalyzeVO countExpendAnalyze(Integer energyType) {
        EnergyExpendAnalyzeVO vo = new EnergyExpendAnalyzeVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        vo.setProjectEnergy(Optional.ofNullable(efficiencyConfigMapper.selectList(Wrappers.<EfficiencyConfigDO>lambdaQuery()
                        .eq(EfficiencyConfigDO::getType, energyType)
                        .between(EfficiencyConfigDO::getStatisticsTime, startTime, endTime))).orElse(new ArrayList<>()).stream()
                .map(EfficiencyConfigDO::getPlanTotal).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));

        List<DeviceLevelDO> deviceList = new ArrayList<>();
        if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));
        }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));
        }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
        }
        if(null == deviceList || deviceList.size() <= 0) {
            vo.setActualEnergy(BigDecimal.ZERO);
            vo.setEconomizeEnergy(vo.getProjectEnergy().subtract(vo.getActualEnergy()));
            return vo;
        }

        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
        if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
        }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
        }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType)){
            productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                    .collect(Collectors.toList());
        }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)){
            productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                    .collect(Collectors.toList());
        }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType)){
            productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                    .collect(Collectors.toList());
        }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
            productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                    .collect(Collectors.toList());
        }
        // 索引
        Set<String> indexNames = null;
        if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
            indexNames = esUtils.indexNames(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        }

        // 如果没有索引则全部赋0
        if(null != indexNames && indexNames.size() > 0){
            SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                            .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                    .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime.toLocalDateTime()),
                            LocalDateTimeUtils.getTimestamp(endTime))
                    .sum(ElectricMeterDocument::getValue));
            vo.setActualEnergy(BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue()));
        }else {
            vo.setActualEnergy(BigDecimal.ZERO);
        }

        vo.setEconomizeEnergy(vo.getProjectEnergy().subtract(vo.getActualEnergy()));
        return vo;
    }

    @Override
    public CarbonReduceTendencyCountVO countExpendTendency(ExpendTendencyReqVO reqVO) {
        CarbonReduceTendencyCountVO vo =new CarbonReduceTendencyCountVO();

        List<String> timeList = new ArrayList<>();
        List<BigDecimal> thisYearList = new ArrayList<>();
        List<BigDecimal> lastYearList = new ArrayList<>();
        if(DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            // 本年
            countExpendTendencyByYear(timeList, thisYearList, lastYearList, reqVO.getEnergyType());
        }else {
            // 本月
            countExpendTendencyByMonth(timeList, thisYearList, lastYearList, reqVO.getEnergyType());
        }
        vo.setTimeList(timeList);
        vo.setThisYearList(thisYearList);
        vo.setLastYearList(lastYearList);
        return vo;
    }

    /**
     * 统计本月的能耗趋势
     * @param timeList 时间维度
     * @param thisYearList 当月
     * @param lastYearList 上月
     * @param energyType 能源类型
     */
    private void countExpendTendencyByMonth(List<String> timeList, List<BigDecimal> thisYearList, List<BigDecimal> lastYearList,
                                           Integer energyType){
        // FIXME 目前这边需要判断的条件过多，是否有更好的方法进行优化？
        List<DeviceLevelDO> deviceList = new ArrayList<>();
        if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));
        }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));
        }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
        }
        List<DeviceProductInfoDTO> productList = new ArrayList<>();
        if(null != deviceList && deviceList.size() > 0){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            // 根据产品code区分气类型
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }
        }
        // 当前月
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        DateTime endTime = DateUtil.endOfMonth(new Date());

        // 去年本月
        DateTime lastStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
        do {
            // 索引
            Set<String> thisDayIndex = null;
            Set<String> lastDayIndex = null;
            LocalDateTime dayStartTime = DateUtil.beginOfDay(startTime).toLocalDateTime();
            LocalDateTime dayEndTime = DateUtil.endOfDay(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(dayStartTime, "d"));

            LocalDateTime lastMonthStartTime = DateUtil.beginOfDay(lastStartTime).toLocalDateTime();
            LocalDateTime lastMonthEndTime = DateUtil.endOfDay(lastStartTime).toLocalDateTime();
            // 无设备信息则直接跳过
            if(null == deviceList || deviceList.size() <= 0){
                thisYearList.add(BigDecimal.ZERO);
                lastYearList.add(BigDecimal.ZERO);
                // 加一天
                startTime = DateUtil.offsetDay(startTime, 1);
                lastStartTime = DateUtil.offsetDay(lastStartTime, 1);
                continue;
            }

            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                thisDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, dayStartTime));

                lastDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                thisDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, dayStartTime));

                lastDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                thisDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, dayStartTime));

                lastDayIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }

            // 如果没有索引则全部赋0
            if(null != thisDayIndex && thisDayIndex.size() > 0) {
                SearchResponse thisMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(thisDayIndex.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(dayStartTime),
                                LocalDateTimeUtils.getTimestamp(dayEndTime))
                        .sum(ElectricMeterDocument::getValue));
                thisYearList.add(BigDecimal.valueOf(((ParsedSum) thisMonth.getAggregations().get("valueSum")).getValue()));
            }else {
                thisYearList.add(BigDecimal.ZERO);
            }

            if(null != lastDayIndex && lastDayIndex.size() > 0) {
                SearchResponse lastMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(lastDayIndex.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(lastMonthStartTime),
                                LocalDateTimeUtils.getTimestamp(lastMonthEndTime))
                        .sum(ElectricMeterDocument::getValue));
                lastYearList.add(BigDecimal.valueOf(((ParsedSum) lastMonth.getAggregations().get("valueSum")).getValue()));
            }else {
                lastYearList.add(BigDecimal.ZERO);
            }

            // 加一天
            startTime = DateUtil.offsetDay(startTime, 1);
            lastStartTime = DateUtil.offsetDay(lastStartTime, 1);
        } while (startTime.compareTo(DateUtil.endOfDay(endTime)) <= 0);
    }

    /**
     * 统计本年的能耗趋势
     * @param timeList 时间维度
     * @param thisYearList 今年
     * @param lastYearList 去年
     * @param energyType 能源类型
     */
    private void countExpendTendencyByYear(List<String> timeList, List<BigDecimal> thisYearList, List<BigDecimal> lastYearList,
                                           Integer energyType){
        // TODO 目前这边需要判断的条件过多，是否有更好的方法进行优化？
        List<DeviceLevelDO> deviceList = new ArrayList<>();
        if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));
        }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));
        }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
        || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
            deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                    // 获取仪表层级一级所有电表
                    .eq(DeviceLevelDO::getParentId, 0L)
                    .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
        }

        List<DeviceProductInfoDTO> productList = new ArrayList<>();
        if(null != deviceList && deviceList.size() > 0){
            productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            // 根据产品code区分气类型
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }
        }
        // 今年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        // 去年
        DateTime lastStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
        do {
            // 索引
            Set<String> thisMonthIndex = null;
            Set<String> lastMonthIndex = null;
            LocalDateTime monthStartTime = DateUtil.beginOfMonth(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(monthStartTime, "M"));

            LocalDateTime lastMonthStartTime = DateUtil.beginOfMonth(lastStartTime).toLocalDateTime();
            // 无设备信息则直接跳过
            if(null == deviceList || deviceList.size() <= 0){
                thisYearList.add(BigDecimal.ZERO);
                lastYearList.add(BigDecimal.ZERO);
                // 加一个月
                startTime = DateUtil.offsetMonth(startTime, 1);
                lastStartTime = DateUtil.offsetMonth(lastStartTime, 1);
                continue;
            }

            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                thisMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, monthStartTime));

                lastMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                thisMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, monthStartTime));

                lastMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                thisMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, monthStartTime));

                lastMonthIndex = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, lastMonthStartTime));
            }

            // 如果没有索引则全部赋0
            if(null != thisMonthIndex && thisMonthIndex.size() > 0) {
                SearchResponse thisMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(thisMonthIndex.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .sum(ElectricMeterDocument::getValue));
                thisYearList.add(BigDecimal.valueOf(((ParsedSum) thisMonth.getAggregations().get("valueSum")).getValue()));
            }else {
                thisYearList.add(BigDecimal.ZERO);
            }

            if(null != lastMonthIndex && lastMonthIndex.size() > 0) {
                SearchResponse lastMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(lastMonthIndex.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .sum(ElectricMeterDocument::getValue));
                lastYearList.add(BigDecimal.valueOf(((ParsedSum) lastMonth.getAggregations().get("valueSum")).getValue()));
            }else {
                lastYearList.add(BigDecimal.ZERO);
            }

            // 加一个月
            startTime = DateUtil.offsetMonth(startTime, 1);
            lastStartTime = DateUtil.offsetMonth(lastStartTime, 1);
        } while (startTime.compareTo(DateUtil.endOfMonth(endTime)) <= 0);
    }

    @Override
    public List<CountDeviceTypeVO> countExpendSpace(ExpendTendencyReqVO reqVO) {
        Assert.notNull(reqVO.getLocationId(), () -> ServiceExceptionUtil.exception(SPACE_ID_NOT_EXISTS));
        List<CountDeviceTypeVO> result = new ArrayList<>();

        // 获取区域信息
        List<SpaceRespDTO> spaceList = spaceApi.getSpacesByParentId(reqVO.getLocationId()).getCheckedData();

        if(DateTypeEnum.YEAR.getValue().equals(reqVO.getDateType())){
            // 本年
            countExpendSpaceByYear(result, reqVO.getEnergyType(), spaceList);
        }else {
            // 本月
            countExpendSpaceByMonth(result, reqVO.getEnergyType(), spaceList);
        }
        return result;
    }

    /**
     * 统计区域能耗本月数据
     * @param result 结果
     * @param energyType 能源类型
     * @param spaceList 区域列表
     */
    public void countExpendSpaceByMonth(List<CountDeviceTypeVO> result, Integer energyType, List<SpaceRespDTO> spaceList){
        // 当前月
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        for(SpaceRespDTO space: spaceList){
            CountDeviceTypeVO vo = new CountDeviceTypeVO();
            vo.setDictValue(String.valueOf(space.getId()));
            vo.setDictLabel(space.getSpaceName());

            List<LocationDeviceRelationDO> locationDeviceRelationList =  null;
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.GAS.getValue());
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.ELECTRICITY.getValue());
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.WATER.getValue());
            }
            if(null != locationDeviceRelationList && locationDeviceRelationList.size() > 0){
                Set<String> indexNames = null;
                List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(locationDeviceRelationList.stream()
                        .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
                if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else {
                    productList = deviceApi.getProductInfoByDeviceIds(locationDeviceRelationList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
                }

                if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                        || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));

                }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));

                }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));

                }
                if(null != indexNames && indexNames.size() > 0) {
                    SearchResponse lastMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNames.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, locationDeviceRelationList.stream()
                                    .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toSet()))
                            .sum(ElectricMeterDocument::getValue));
                    vo.setRatioValue(BigDecimal.valueOf(((ParsedSum) lastMonth.getAggregations().get("valueSum")).getValue()));
                }else {
                    vo.setRatioValue(BigDecimal.ZERO);
                }
            }else {
                vo.setRatioValue(BigDecimal.ZERO);
            }

            result.add(vo);
        }
    }

    /**
     * 统计区域能耗本年数据
     * @param result 结果
     * @param energyType 能源类型
     * @param spaceList 区域列表
     */
    public void countExpendSpaceByYear(List<CountDeviceTypeVO> result, Integer energyType, List<SpaceRespDTO> spaceList){
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());
        for(SpaceRespDTO space: spaceList){
            CountDeviceTypeVO vo = new CountDeviceTypeVO();
            vo.setDictValue(String.valueOf(space.getId()));
            vo.setDictLabel(space.getSpaceName());

            List<LocationDeviceRelationDO> locationDeviceRelationList =  null;
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.GAS.getValue());
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.ELECTRICITY.getValue());
            }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                locationDeviceRelationList = locationDeviceRelationService
                        .getAllLocationDeviceRelationList(space.getId(), EnergyDeviceTypeEnum.WATER.getValue());
            }
            if(null != locationDeviceRelationList && locationDeviceRelationList.size() > 0){
                Set<String> indexNames = null;
                List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(locationDeviceRelationList.stream()
                        .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
                if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                    productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                            .collect(Collectors.toList());
                }else {
                    productList = deviceApi.getProductInfoByDeviceIds(locationDeviceRelationList.stream()
                            .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
                }

                if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(energyType)
                        || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(energyType) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);

                }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);

                }else if(EnergyTypeEnum.WATER.getValue().equals(energyType)){
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);

                }
                if(null != indexNames && indexNames.size() > 0) {
                    SearchResponse lastMonth = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNames.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, locationDeviceRelationList.stream()
                                    .map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toSet()))
                            .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime),
                                    LocalDateTimeUtils.getTimestamp(endTime))
                            .sum(ElectricMeterDocument::getValue));
                    vo.setRatioValue(BigDecimal.valueOf(((ParsedSum) lastMonth.getAggregations().get("valueSum")).getValue()));
                }else {
                    vo.setRatioValue(BigDecimal.ZERO);
                }
            }else {
                vo.setRatioValue(BigDecimal.ZERO);
            }

            result.add(vo);
        }
    }

    @Override
    public EnergyExpendAnalyzeVO countExpendEfficiency() {
        EnergyExpendAnalyzeVO vo = new EnergyExpendAnalyzeVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        vo.setProjectEnergy(Optional.ofNullable(divisionConfigMapper.selectList(Wrappers.<DivisionConfigDO>lambdaQuery()
                        .between(DivisionConfigDO::getStatisticsTime, startTime, endTime))).orElse(new ArrayList<>()).stream()
                .map(DivisionConfigDO::getDivisionValue).filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        List<DeviceLevelDO> deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                // 获取仪表层级一级所有电表
                .eq(DeviceLevelDO::getParentId, 0L)
                .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));

        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();

        Set<String> indexNames = esUtils.indexNames(productList.stream()
                .map(dto -> String.valueOf(dto.getId()))
                .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        // 如果没有索引则全部赋0
        if(null != indexNames && indexNames.size() > 0){
            SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                            .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                    .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime.toLocalDateTime()),
                            LocalDateTimeUtils.getTimestamp(endTime))
                    .sum(ElectricMeterDocument::getValue));
            vo.setActualEnergy(BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue()));
        }else {
            vo.setActualEnergy(BigDecimal.ZERO);
        }

        vo.setEconomizeEnergy(vo.getActualEnergy().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : vo.getActualEnergy().divide(vo.getProjectEnergy(), 2, RoundingMode.HALF_UP));
        return vo;
    }

    @Override
    public List<CountDeviceTypeVO> countEnergyCost(String dateType) {
        List<CountDeviceTypeVO> result = new ArrayList<>();
        if(DateTypeEnum.YEAR.getValue().equals(dateType)){
            countEnergyCostToYear(result);
        }else {
            countEnergyCostToMonth(result);
        }
        return result;
    }

    /**
     * 按年统计能源费用
     * @param result 结果
     */
    private void countEnergyCostToYear(List<CountDeviceTypeVO> result){
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        EnergyTypeEnum[] energyTypeEnums = EnergyTypeEnum.values();
        for(EnergyTypeEnum type: energyTypeEnums){
            CountDeviceTypeVO vo = new CountDeviceTypeVO();
            vo.setDictValue(String.valueOf(type.getValue()));
            vo.setDictLabel(type.getName());
            List<DeviceLevelDO> deviceList = new ArrayList<>();
            if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有电表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有电表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));
            }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有电表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
            }
            if(null == deviceList || deviceList.size() <= 0) {
                vo.setRatioValue(BigDecimal.ZERO);
                result.add(vo);
                continue;
            }
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }
            // 索引
            Set<String> indexNames = null;
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            }

            // 如果没有索引则全部赋0
            if(null != indexNames && indexNames.size() > 0){
                SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(startTime.toLocalDateTime()),
                                LocalDateTimeUtils.getTimestamp(endTime))
                        .sum(ElectricMeterDocument::getCost));
                vo.setRatioValue(BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("costSum")).getValue()));
            }else {
                vo.setRatioValue(BigDecimal.ZERO);
            }
            result.add(vo);
        }
    }

    /**
     * 按月统计能源费用
     * @param result 结果
     */
    private void countEnergyCostToMonth(List<CountDeviceTypeVO> result){
        // 本月
        DateTime startTime = DateUtil.beginOfMonth(new Date());

        EnergyTypeEnum[] energyTypeEnums = EnergyTypeEnum.values();
        for(EnergyTypeEnum type: energyTypeEnums){
            CountDeviceTypeVO vo = new CountDeviceTypeVO();
            vo.setDictValue(String.valueOf(type.getValue()));
            vo.setDictLabel(type.getName());
            List<DeviceLevelDO> deviceList = new ArrayList<>();
            if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有电表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue()));
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有水表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.WATER.getValue()));
            }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                deviceList = deviceLevelMapper.selectList(Wrappers.<DeviceLevelDO>lambdaQuery()
                        // 获取仪表层级一级所有气表
                        .eq(DeviceLevelDO::getParentId, 0L)
                        .eq(DeviceLevelDO::getType, EnergyDeviceTypeEnum.GAS.getValue()));
            }
            if(null == deviceList || deviceList.size() <= 0) {
                vo.setRatioValue(BigDecimal.ZERO);
                result.add(vo);
                continue;
            }

            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                    .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                productList = deviceApi.getProductInfoByDeviceIds(deviceList.stream()
                        .map(DeviceLevelDO::getDeviceId).collect(Collectors.toList())).getCheckedData();
            }else if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_1.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_2.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_3.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }else if(EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                productList = productList.stream().filter(p -> EnergyTypeEnum.GAS_TYPE_4.getProductCode().equals(p.getProductCode()))
                        .collect(Collectors.toList());
            }
            // 索引
            Set<String> indexNames = null;
            if(EnergyTypeEnum.GAS_TYPE_1.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_2.getValue().equals(type.getValue())
                    || EnergyTypeEnum.GAS_TYPE_3.getValue().equals(type.getValue()) || EnergyTypeEnum.GAS_TYPE_4.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()),p -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));
            }else if(EnergyTypeEnum.ELECTRICITY.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()),p -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));
            }else if(EnergyTypeEnum.WATER.getValue().equals(type.getValue())){
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()),p -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(p, startTime.toLocalDateTime()));
            }

            // 如果没有索引则全部赋0
            if(null != indexNames && indexNames.size() > 0){
                SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceCode, deviceList.stream()
                                .map(DeviceLevelDO::getDeviceCode).collect(Collectors.toSet()))
                        .sum(ElectricMeterDocument::getCost));
                vo.setRatioValue(BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("costSum")).getValue()));
            }else {
                vo.setRatioValue(BigDecimal.ZERO);
            }
            result.add(vo);
        }
    }
}
