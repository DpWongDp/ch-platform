package com.sn.platform.module.energy.service.metering;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.alibaba.nacos.common.utils.StringUtils;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.common.util.page.EnergyPageResult;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.driver.model.PropertyTemplateParamDTO;
import com.sn.platform.module.assets.api.driver.model.TemplateParamDTO;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByChargeConstants;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByChargeTrendConstants;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByElectConstants;
import com.sn.platform.module.cockpit.enums.EnergyOverviewByTypeConstants;
import com.sn.platform.module.energy.api.metering.dto.MeteringEnergyOverviewDataRespDTO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExportReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.carbondataconfiguration.CarbonDataConfigurationService;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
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

import static com.sn.platform.module.energy.enums.DataTypeConstants.*;

@Service
@Validated
@Slf4j
public class MeteringChargeStationServiceImpl implements MeteringChargeStationService {

    @Resource
    private DeviceApi deviceApi;


    @Resource
    private ElectricMeterMapper electricMeterMapper;

    @Resource
    private PropertyDocumentMapper propertyDocumentMapper;

    @Resource
    private CarbonDataConfigurationService carbonDataConfigurationService;

    @Resource
    private RedisUtil redisUtil;

    public List<Integer> data(){
        List<Integer> list=new ArrayList<>();
        list.add(DataTypeConstants.ELECTRICITY_METER);
        list.add(DataTypeConstants.WATER_METERS);
        list.add(DataTypeConstants.THE_GAS_METER);
        return list;
    }

    @Override
    public List<ElectricMeterDocument> meteringOverviewByType(List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth) {
        // 查询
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
                List<ElectricMeterDocument> electricMeterDocuments = electricMeterMapper.selectList(wrapper);
                typeElectData.addAll(electricMeterDocuments);
            }
        }
        return  typeElectData;
    }

    @Override
    public List<MeteringEnergyOverviewDataRespDTO> getAllCarbonEmissions(LocalDateTime begin, LocalDateTime end) {
       return new ArrayList<>();
    }

    @Override
    public MeteringChargeBaseInformationVO basicInformation() {
        MeteringChargeBaseInformationVO result = new MeteringChargeBaseInformationVO();
        List<ProductSimpleInfoDTO> productList = deviceApi.getProductListByCode(CDZ_JCXX).getCheckedData();
        TemplateParamDTO deviceMe = new TemplateParamDTO();
        JSONObject veJson = new JSONObject();
        if (productList.size() > 0 && StringUtils.isNotBlank(productList.get(0).getMetadata())) {
            deviceMe = JSON.parseObject(JSON.parse(productList.get(0).getMetadata()).toString(), TemplateParamDTO.class);
            veJson = JSONUtil.parseObj(deviceMe.getProperty().get(0).getDefaultValue());
        }
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setProductCodes(CHARGING_STATION_METER);
        CommonResult<List<DeviceRespDTO>> total = deviceApi.getDeviceList(queryRespDTO);
        queryRespDTO.setProductCodes(EnergyOverviewByChargeTrendConstants.SCOOTER.getType());
        CommonResult<List<DeviceRespDTO>>  sc = deviceApi.getDeviceList(queryRespDTO);
        queryRespDTO.setProductCodes(EnergyOverviewByChargeTrendConstants.VEHICLES.getType());
        CommonResult<List<DeviceRespDTO>>  ve = deviceApi.getDeviceList(queryRespDTO);
        result.setType(String.valueOf(veJson.get("type")));
        result.setPower(Integer.valueOf(veJson.get("power").toString()));
        result.setTime(String.valueOf(veJson.get("time")));
        result.setChargeTotal(total.getCheckedData().size());
        result.setElectTotal(ve.getCheckedData().size());
        result.setVehicleTotal(sc.getCheckedData().size());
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
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getType());
        allProductList = allProductListByCode.getCheckedData();
        DateTime begin = DateUtil.beginOfDay(new Date());
        DateTime end = DateUtil.endOfDay(new Date());
        //充电量
        List<PropertyDocument> todayList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_CAPACITY);
        BigDecimal today = todayList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电收益
        List<PropertyDocument> todayIncomeList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_FEE);
        BigDecimal todayIncome = todayIncomeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //本月
        begin = DateUtil.beginOfMonth(new Date());
        end = DateUtil.endOfMonth(new Date());
        List<PropertyDocument> thisMonthList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_CAPACITY);
        BigDecimal thisMonth = thisMonthList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电收益
        List<PropertyDocument> thisMonthIncomeList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_FEE);
        BigDecimal thisMonthIncome = thisMonthIncomeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //本年
        begin = DateUtil.beginOfYear(new Date());
        end = DateUtil.endOfYear(new Date());
        List<PropertyDocument> thisYearList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_CAPACITY);
        BigDecimal thisYear = thisYearList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电收益
        List<PropertyDocument> thisYearIncomeList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_FEE);
        BigDecimal thisYearIncome = thisYearIncomeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //累计
        List<PropertyDocument> totalList = meteringUseSaleOverviewByType(null, allProductList, null, null, CH_CAPACITY);
        BigDecimal total = totalList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        //充电收益
        List<PropertyDocument> totalIncomeList = meteringUseSaleOverviewByType(null, allProductList, null, null, CH_FEE);
        BigDecimal totalIncome = totalIncomeList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
        result.setToday(today);
        result.setTodayIncome(todayIncome);
        result.setThisMonth(thisMonth);
        result.setThisMonthIncome(thisMonthIncome);
        result.setThisYear(thisYear);
        result.setThisYearIncome(thisYearIncome);
        result.setTotal(total);
        result.setTotalIncome(totalIncome);
        return result;
    }

    @Override
    public MeteringChargeStatusVO charge(String productCode) {
        MeteringChargeStatusVO result = new MeteringChargeStatusVO();
        BigDecimal onCharge = BigDecimal.ZERO;
        BigDecimal offline = BigDecimal.ZERO;
        BigDecimal fault = BigDecimal.ZERO;
        BigDecimal free = BigDecimal.ZERO;
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setProductCodes(CHARGING_STATION_METER);
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        List<DeviceRespDTO> deviceList = byDeviceCode.getCheckedData();
        //根据物模型统计状态
        if (deviceList.size() > 0) {
            for (DeviceRespDTO deviceRespDTO : deviceList) {
                //产品物模型
                TemplateParamDTO proMe = JSON.parseObject(JSON.parse(deviceRespDTO.getDeriveMetadata()).toString(), TemplateParamDTO.class);
                List<PropertyTemplateParamDTO> property = proMe.getProperty();
                for (PropertyTemplateParamDTO prd : property) {
                    if (prd.getPropertyCode().equals("ONLINE")) {
                        if (prd.getDefaultValue().equals("0")) {
                            offline = offline.add(BigDecimal.ONE);
                        }
                        if (prd.getDefaultValue().equals("3")) {
                            fault = fault.add(BigDecimal.ONE);
                        }
                        if (prd.getDefaultValue().equals("4")) {
                            free = free.add(BigDecimal.ONE);
                        }
                        if (prd.getDefaultValue().equals("5")) {
                            onCharge = onCharge.add(BigDecimal.ONE);
                        }
                    }
                }
            }
        }
        result.setOnCharge(onCharge);
        result.setOffline(offline);
        result.setFault(fault);
        result.setFree(free);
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
    public MeteringCommonProportionDataRespVO chargeTrend(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType());
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType());
        //总量
        List<BigDecimal> totals = new ArrayList<>();
        //电动车
        List<BigDecimal> vehicles = new ArrayList<>();
        //电瓶车
        List<BigDecimal> scooters = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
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
                BigDecimal vehicle = BigDecimal.ZERO;
                BigDecimal scooter = BigDecimal.ZERO;
                //总量
                BigDecimal total = BigDecimal.ZERO;
                for (String ty : type) {
                    //电动车充电量
                    if (EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType().equals(ty)) {
                        List<PropertyDocument> vehiclesList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_CAPACITY);
                        vehicle = vehiclesList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        vehicles.add(vehicle);
                    }
                    //电瓶车充电量
                    if (EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType().equals(ty)) {
                        List<PropertyDocument> scooterList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_CAPACITY);
                        scooter = scooterList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        scooters.add(scooter);
                    }
                }
                //总充电量
                total = vehicle.add(scooter);
                totals.add(total);
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7).replace("-0","-"));
                }else{
                    xData.add(start.substring(0, 10).replace("-0","-"));
                }
            }
        }
        yData.put(EnergyOverviewByChargeTrendConstants.TOTAL.getTitle(), totals);
        yData.put(EnergyOverviewByChargeTrendConstants.VEHICLES.getTitle(), vehicles);
        yData.put(EnergyOverviewByChargeTrendConstants.SCOOTER.getTitle(), scooters);
        respDTO.setChartData(yData);
        respDTO.setXData(xData);
        return respDTO;
    }

    @Override
    public MeteringCommonProportionDataRespVO chargeElectHour(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType());
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType());
        //电动车
        List<BigDecimal> vehicles = new ArrayList<>();
        //电瓶车
        List<BigDecimal> scooters = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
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
                BigDecimal vehicle = BigDecimal.ZERO;
                BigDecimal scooter = BigDecimal.ZERO;
                for (String ty : type) {
                    //电瓶车充电时长
                    if (EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType().equals(ty)) {
                        List<PropertyDocument> vehiclesList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_TIME);
                        vehicle = vehiclesList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        vehicles.add(vehicle);
                    }
                    //电瓶车充电时长
                    if (EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType().equals(ty)) {
                        List<PropertyDocument> scooterList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_TIME);
                        scooter = scooterList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        scooters.add(scooter);
                    }
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7).replace("-0","-"));
                }else{
                    xData.add(start.substring(0, 10).replace("-0","-"));
                }
            }
        }
        yData.put(EnergyOverviewByChargeTrendConstants.VEHICLES.getTitle(), vehicles);
        yData.put(EnergyOverviewByChargeTrendConstants.SCOOTER.getTitle(), scooters);
        respDTO.setChartData(yData);
        respDTO.setXData(xData);
        return respDTO;
    }

    @Override
    public MeteringCommonProportionDataRespVO powerChargeRevenue(String dateType) {
        MeteringCommonProportionDataRespVO respDTO = new MeteringCommonProportionDataRespVO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //产品code
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType());
        type.add(EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType());
        //电动车
        List<BigDecimal> vehicles = new ArrayList<>();
        //电瓶车
        List<BigDecimal> scooters = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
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
                BigDecimal vehicle = BigDecimal.ZERO;
                BigDecimal scooter = BigDecimal.ZERO;
                for (String ty : type) {
                    //电瓶车充电时长
                    if (EnergyOverviewByChargeConstants.ELECTRIC_VEHICLES.getType().equals(ty)) {
                        List<PropertyDocument> vehiclesList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_FEE);
                        vehicle = vehiclesList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        vehicles.add(vehicle);
                    }
                    //电瓶车充电时长
                    if (EnergyOverviewByChargeConstants.ELECTRIC_SCOOTER.getType().equals(ty)) {
                        List<PropertyDocument> scooterList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_FEE);
                        scooter = scooterList.stream().map(a-> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                        scooters.add(scooter);
                    }
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7).replace("-0","-"));
                }else{
                    xData.add(start.substring(0, 10).replace("-0","-"));
                }
            }
        }
        yData.put(EnergyOverviewByChargeTrendConstants.VEHICLES.getTitle(), vehicles);
        yData.put(EnergyOverviewByChargeTrendConstants.SCOOTER.getTitle(), scooters);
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
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con->con.getType() == EnergyTypeConstants.WATER.getKey()).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }else if (ty.equals(EnergyOverviewByTypeConstants.ELECT_SUMMARY_PRODUCT_CODES.getType())) {
                //电
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con->con.getType() == EnergyTypeConstants.ELECT.getKey()).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }else {
                //气
                Optional<CarbonDataConfigurationDO> first = config.stream().filter(con->con.getType() == EnergyTypeConstants.GAS.getKey()).findFirst();
                if (first.isPresent()) {
                    tyConfig = first.get();
                }
            }
            List<ElectricMeterDocument> thisYearElectricMeterDocuments = meteringOverviewByType(productMap.get(ty), firstDayOfYear, lastDayOfYear);
            BigDecimal reduce = thisYearElectricMeterDocuments.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
            carbonOut = carbonOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonDioxide())));
            carbonReOut = carbonReOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonCoefficient())));
            coalOut = coalOut.add(reduce.multiply(new BigDecimal(tyConfig.getStandardCoal())));
            treeOut = treeOut.add(reduce.multiply(new BigDecimal(tyConfig.getCarbonDioxide())));
        }
    }

    @Override
    public List<PropertyDocument> meteringUseSaleOverviewByType(String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr) {
        // 查询
        List<PropertyDocument> typeElectData = new ArrayList<>();
        //查询能源原始数据
        if (productList.size() > 0) {
            for (ProductSimpleInfoDTO productSimpleInfoDTO : productList) {
                LambdaEsQueryWrapper<PropertyDocument> wrapper = new LambdaEsQueryWrapper<>();
                Set<String> indexNames = Stream.of(productSimpleInfoDTO)
                        .map(pro -> String.valueOf(pro.getId()))
                        .map(PropertyDocumentMapper.getAndFormatIndexNameAlias::get)
                        .filter(propertyDocumentMapper::existsIndex)
                        .collect(Collectors.toSet());
                if (CollectionUtils.isEmpty(indexNames)){
                    continue;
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
                wrapper.orderByAsc(PropertyDocument::getTimestamp);
                List<PropertyDocument> electricMeterDocuments = propertyDocumentMapper.selectList(wrapper);
                typeElectData.addAll(electricMeterDocuments);
            }
        }
        return  typeElectData;
    }

    @Override
    public EnergyPageResult<MeteringChargeStaticVO> chargeStatistics(MeteringChargePageReqVO pageVO) {
        EnergyPageResult<MeteringChargeStaticVO> pageResult;
        List<MeteringChargeStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        result = obtainElectCountByDateType( pageVO.getDeviceName(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        pageResult =  new EnergyPageResult<>(pageVO.getPageNo(), pageVO.getPageSize(), result);
        return pageResult;
    }

    @Override
    public EnergyPageResult<MeteringChargeBenefitStaticVO> electBenefitStatic(MeteringChargePageReqVO pageVO) {
        EnergyPageResult<MeteringChargeBenefitStaticVO> pageResult;
        List<MeteringChargeBenefitStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //获取汇总收益
        result = obtainFeeByDateType( countType, pageVO.getBeginTime(), pageVO.getEndTime());
        pageResult =  new EnergyPageResult<>(pageVO.getPageNo(), pageVO.getPageSize(), result);
        return pageResult;
    }

    @Override
    public List<MeteringChargeStaticVO> chargeStatisticsExport(MeteringChargePageReqVO pageVO) {
        List<MeteringChargeStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        result = obtainElectCountByDateType( pageVO.getDeviceName(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        return result;
    }

    @Override
    public List<MeteringChargeMonitoringRespVO> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO) {
        List<MeteringChargeMonitoringRespVO> resp = new ArrayList<>();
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
        if (StringUtils.isNotBlank(equipmentMonitoringVO.getProductCode())) {
            queryRespDTO.setProductCodes(equipmentMonitoringVO.getProductCode());
        }
        CommonResult<List<DeviceRespDTO>> byDeviceCode = deviceApi.getDeviceList(queryRespDTO);
        List<DeviceRespDTO> deviceList = byDeviceCode.getCheckedData();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getType());
        List<ProductSimpleInfoDTO> productList = allProductListByCode.getCheckedData();
        for (DeviceRespDTO device : deviceList) {
            MeteringChargeMonitoringRespVO te = new MeteringChargeMonitoringRespVO();
            BeanUtil.copyProperties(device, te);
            //累计充电时长
            List<PropertyDocument> totalHourList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, null, null, CH_TIME);
            BigDecimal totalHour = totalHourList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
            //累计充电量
            List<PropertyDocument> chargeTotalList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, null, null, CH_CAPACITY);
            BigDecimal chargeTotal = chargeTotalList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
            //累计空闲时长
            BigDecimal fareTotal = BigDecimal.ZERO;
            chargeTotalList.sort(Comparator.comparing(PropertyDocument::getCreateTime));
            if (chargeTotalList.size() > 0) {
                long hoursBetween = ChronoUnit.MINUTES.between(chargeTotalList.get(0).getCreateTime(), LocalDateTime.now());
                if (hoursBetween < 0) {
                    fareTotal = BigDecimal.ZERO;
                }else {
                    fareTotal = new BigDecimal(hoursBetween).divide(new BigDecimal("60"),2, RoundingMode.HALF_UP);
                    if (fareTotal.remainder(new BigDecimal("23.98")).equals(new BigDecimal("0.00"))) {
                        fareTotal = fareTotal.divide(new BigDecimal("23.98")).multiply(new BigDecimal("24"));
                    }
                    fareTotal = fareTotal.subtract(totalHour);
                    if (fareTotal.compareTo(BigDecimal.ZERO) < 0) {
                        fareTotal = BigDecimal.ZERO;
                    }
                }
            }
            //累计收益
            List<PropertyDocument> totalInComeList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, null, null, CH_FEE);
            BigDecimal totalInCome = totalInComeList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
            te.setChargeTotal(chargeTotal);
            te.setTotalHour(totalHour);
            te.setFareTotal(fareTotal);
            te.setTotalInCome(totalInCome);
            resp.add(te);
        }
        return resp;
    }

    @Override
    public List<MeteringChargeTopVO> chargePastTop5(String productCode) {
        List<MeteringChargeTopVO> result = new ArrayList<>();
        //今日
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(productCode);
        allProductList = allProductListByCode.getCheckedData();
        DateTime begin = DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -29);
        DateTime end = DateUtil.endOfDay(new Date());
        //近30天充电量
        List<PropertyDocument> thirtyList = meteringUseSaleOverviewByType(null, allProductList, begin.toLocalDateTime(), end.toLocalDateTime(), CH_CAPACITY);
        Map<String, BigDecimal> deviceGroup = thirtyList.stream().collect(Collectors.groupingBy(PropertyDocument::getDeviceId, Collectors.reducing(BigDecimal.ZERO, a->new BigDecimal(a.getValue()), BigDecimal::add))).entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey, // 保持键不变
                        Map.Entry::getValue, // 保持值不变
                        (oldValue, newValue) -> oldValue, // 如果出现键冲突，保留旧值（这里不应该发生，只是Map接口要求提供一个合并函数）
                        LinkedHashMap::new // 使用LinkedHashMap保持插入顺序，即按值降序
                ));
        //解析返回值
        deviceGroup.forEach((k,v)->{
            MeteringChargeTopVO temp = new MeteringChargeTopVO();
            DeviceRespDTO device = deviceApi.getDevice(Long.valueOf(k)).getCheckedData();
            temp.setDeviceName(device.getDeviceName());
            temp.setValue(v);
            result.add(temp);
        });
        if (result.size() > 5) {
            return result.subList(0, 5);
        }
        return result;
    }

    @Override
    public MeteringChargeStaticVO chargeStatisticsOverview(MeteringChargePageReqVO pageVO) {
        MeteringChargeStaticVO result = new MeteringChargeStaticVO();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MeteringChargeStaticVO>  resultTemp = obtainElectCountByDateType( pageVO.getDeviceName(), countType, pageVO.getBeginTime(), pageVO.getEndTime());
        if (resultTemp.size() > 0) {
            result = resultTemp.stream()
                    .reduce((a, b) -> {
                        a.setChargeHour(a.getChargeHour().add(b.getChargeHour()));
                        a.setChargeIncome(a.getChargeIncome().add(b.getChargeIncome()));
                        a.setIdleTime(a.getIdleTime().add(b.getIdleTime()));
                        a.setChargeCapacity(a.getChargeCapacity().add(b.getChargeCapacity()));
                        return a;
                    }).orElse(new MeteringChargeStaticVO());
            return result;
        }
        return result;
    }

    @Override
    public MeteringChargeBenefitStaticVO electBenefitStaticOverview(MeteringChargePageReqVO pageVO) {
        MeteringChargeBenefitStaticVO result = new MeteringChargeBenefitStaticVO();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MeteringChargeBenefitStaticVO>  resultTemp = obtainFeeByDateType(countType, pageVO.getBeginTime(), pageVO.getEndTime());
        if (resultTemp.size() > 0) {
            result = resultTemp.stream()
                    .reduce((a, b) -> {
                        a.setTotal(a.getTotal().add(b.getTotal()));
                        a.setTotalHour(a.getTotalHour().add(b.getTotalHour()));
                        a.setTotalIncome(a.getTotalIncome().add(b.getTotalIncome()));
                        a.setVehicles(a.getVehicles().add(b.getVehicles()));
                        a.setVehiclesHour(a.getVehiclesHour().add(b.getVehiclesHour()));
                        a.setVehiclesIncome(a.getVehiclesIncome().add(b.getVehiclesIncome()));
                        a.setScooter(a.getScooter().add(b.getScooter()));
                        a.setScooterInCome(a.getScooterInCome().add(b.getScooterInCome()));
                        a.setScooterHour(a.getScooterHour().add(b.getScooterHour()));
                        return a;
                    }).orElse(new MeteringChargeBenefitStaticVO());
            BigDecimal scooterRate = result.getTotalIncome().equals(BigDecimal.ZERO)?BigDecimal.ZERO:result.getScooterInCome().divide(result.getTotalIncome(),2, RoundingMode.HALF_UP);
            BigDecimal vehiclesRate = BigDecimal.ONE.subtract(scooterRate);
            result.setScooterRate(scooterRate);
            result.setVehiclesRate(vehiclesRate);
            return result;
        }
        return result;
    }

    @Override
    public List<MeteringChargeFeeTopVO> electBenefitStaticTop(MeteringChargePageReqVO pageVO) {
        List<MeteringChargeFeeTopVO> result = new ArrayList<>();
        List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
        CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(CHARGING_STATION_METER);
        allProductList = allProductListByCode.getCheckedData();
        List<PropertyDocument> thirtyList = meteringUseSaleOverviewByType(null, allProductList, LocalDateTime.parse(pageVO.getBeginTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), LocalDateTime.parse(pageVO.getEndTime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), CH_FEE);
        Map<String, BigDecimal> deviceGroup = thirtyList.stream().collect(Collectors.groupingBy(PropertyDocument::getDeviceId, Collectors.reducing(BigDecimal.ZERO, a->new BigDecimal(a.getValue()), BigDecimal::add))).entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey, // 保持键不变
                        Map.Entry::getValue, // 保持值不变
                        (oldValue, newValue) -> oldValue, // 如果出现键冲突，保留旧值（这里不应该发生，只是Map接口要求提供一个合并函数）
                        LinkedHashMap::new // 使用LinkedHashMap保持插入顺序，即按值降序
                ));
        //解析返回值
        deviceGroup.forEach((k,v)->{
            MeteringChargeFeeTopVO temp = new MeteringChargeFeeTopVO();
            DeviceRespDTO device = deviceApi.getDevice(Long.valueOf(k)).getCheckedData();
            temp.setDeviceName(device.getDeviceName());
            temp.setValue(v);
            result.add(temp);
        });
        return result;
    }

    @Override
    public List<MeteringChargeBenefitStaticVO> electBenefitStaticExport(MeteringChargePageReqVO pageVO) {
        List<MeteringChargeBenefitStaticVO> result = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", pageVO.getDateType());
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        //获取汇总收益
        result = obtainFeeByDateType( countType, pageVO.getBeginTime(), pageVO.getEndTime());
        return result;
    }

    /**
     * 获取时间维度计算自用收益、售电、总收益
     *
     * @param dateType
     * @param beginTime
     * @param endTime
     * @return {@link List<MeteringChargeBenefitStaticVO>}
     * @author ZHH
     */
    private List<MeteringChargeBenefitStaticVO> obtainFeeByDateType(DateTypeEnum dateType, String beginTime, String endTime){
        List<MeteringChargeBenefitStaticVO> result = new ArrayList<>();
        //产品code
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByChargeTrendConstants.VEHICLES.getType());
        type.add(EnergyOverviewByChargeTrendConstants.SCOOTER.getType());
        Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
        for (String ty : type) {
            CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
            List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
            productMap.put(ty, productList);
        }
        //小时统计收益
        List<MeteringChargeBenefitStaticVO> hour = new ArrayList<>();
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType.getValue(), 3, beginTime, endTime);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                MeteringChargeBenefitStaticVO powerBenefit = buildData(type, startParse, endParse, productMap, start);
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

    /**
     * 构造充电桩收益统计实体
     *
     * @param
     * @param type
     * @param startParse
     * @param endParse
     * @param productMap
     * @param start
     * @return {@link MeteringChargeBenefitStaticVO}
     * @author ZHH
     */
    private MeteringChargeBenefitStaticVO buildData(List<String> type, LocalDateTime startParse, LocalDateTime endParse, Map<String, List<ProductSimpleInfoDTO>> productMap, String start) {
        MeteringChargeBenefitStaticVO powerBenefit = new MeteringChargeBenefitStaticVO();
        BigDecimal scooterRate =  BigDecimal.ZERO;
        BigDecimal vehiclesRate =  BigDecimal.ZERO;
        BigDecimal total =  BigDecimal.ZERO;
        BigDecimal totalHour =  BigDecimal.ZERO;
        BigDecimal totalIncome =  BigDecimal.ZERO;
        BigDecimal vehicles = BigDecimal.ZERO;
        BigDecimal vehiclesHour = BigDecimal.ZERO;
        BigDecimal vehiclesIncome = BigDecimal.ZERO;
        BigDecimal scooter = BigDecimal.ZERO;
        BigDecimal scooterHour = BigDecimal.ZERO;
        BigDecimal scooterInCome = BigDecimal.ZERO;
        for (String ty : type) {
            if (EnergyOverviewByChargeTrendConstants.VEHICLES.getType().equals(ty)) {
                List<PropertyDocument> vehiclesList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_CAPACITY);
                vehicles = vehiclesList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                List<PropertyDocument> vehiclesHourList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_TIME);
                vehiclesHour = vehiclesHourList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                List<PropertyDocument> chargeCapacityList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_FEE);
                vehiclesIncome = chargeCapacityList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
            }
            if (EnergyOverviewByChargeTrendConstants.SCOOTER.getType().equals(ty)) {
                List<PropertyDocument> scooterList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_CAPACITY);
                scooter = scooterList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                List<PropertyDocument> scooterHourList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_TIME);
                scooterHour = scooterHourList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                List<PropertyDocument> scooterInComeList = meteringUseSaleOverviewByType(null, productMap.get(ty), startParse, endParse, CH_FEE);
                scooterInCome = scooterInComeList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
            }

        }
        total = vehicles.add(scooter);
        totalHour = vehiclesHour.add(scooterHour);
        totalIncome = vehiclesIncome.add(scooterInCome);
        scooterRate = totalIncome.equals(BigDecimal.ZERO)?BigDecimal.ZERO:scooterInCome.divide(totalIncome,2, RoundingMode.HALF_UP);
        vehiclesRate = totalIncome.equals(BigDecimal.ZERO)?BigDecimal.ZERO:vehiclesIncome.divide(totalIncome,2, RoundingMode.HALF_UP);
        powerBenefit.setVehicles(vehicles);
        powerBenefit.setVehiclesHour(vehiclesHour);
        powerBenefit.setVehiclesIncome(vehiclesIncome);
        powerBenefit.setVehiclesRate(vehiclesRate);
        powerBenefit.setScooter(scooter);
        powerBenefit.setScooterHour(scooterHour);
        powerBenefit.setScooterInCome(scooterInCome);
        powerBenefit.setScooterRate(scooterRate);
        powerBenefit.setTotal(total);
        powerBenefit.setTotalHour(totalHour);
        powerBenefit.setTotalIncome(totalIncome);
        powerBenefit.setTime(start);
        return powerBenefit;
    }

    private List<MeteringChargeBenefitStaticVO> getResultByDateType(String dateFormat, List<MeteringChargeBenefitStaticVO> hour) {
        List<MeteringChargeBenefitStaticVO> result = new ArrayList<>();
        Map<String, List<MeteringChargeBenefitStaticVO>> time = hour.stream().collect(Collectors.groupingBy(item -> {
            try {
                return new SimpleDateFormat(dateFormat).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getTime()));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }, Collectors.toList()));
        time.forEach((ti, hoList)->{
            MeteringChargeBenefitStaticVO temp = new MeteringChargeBenefitStaticVO();
            BigDecimal scooterRate =  BigDecimal.ZERO;
            BigDecimal vehiclesRate =  BigDecimal.ZERO;
            BigDecimal total =  BigDecimal.ZERO;
            BigDecimal totalHour =  BigDecimal.ZERO;
            BigDecimal totalIncome =  BigDecimal.ZERO;
            BigDecimal vehicles =  hoList.stream().map(MeteringChargeBenefitStaticVO::getVehicles).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal vehiclesHour =  hoList.stream().map(MeteringChargeBenefitStaticVO::getVehiclesHour).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal vehiclesIncome =  hoList.stream().map(MeteringChargeBenefitStaticVO::getVehiclesIncome).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal scooter =  hoList.stream().map(MeteringChargeBenefitStaticVO::getScooter).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal scooterHour =  hoList.stream().map(MeteringChargeBenefitStaticVO::getScooterHour).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal scooterInCome =  hoList.stream().map(MeteringChargeBenefitStaticVO::getScooterInCome).reduce(BigDecimal.ZERO, BigDecimal::add);
            total = vehicles.add(scooter);
            totalHour = vehiclesHour.add(scooterHour);
            totalIncome = vehiclesIncome.add(scooterInCome);
            scooterRate = totalIncome.equals(BigDecimal.ZERO)?BigDecimal.ZERO:scooterInCome.divide(totalIncome,2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
            vehiclesRate = totalIncome.equals(BigDecimal.ZERO)?BigDecimal.ZERO:vehiclesIncome.divide(totalIncome,2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
            temp.setVehicles(vehicles);
            temp.setVehiclesHour(vehiclesHour);
            temp.setVehiclesIncome(vehiclesIncome);
            temp.setVehiclesRate(vehiclesRate);
            temp.setScooter(scooter);
            temp.setScooterHour(scooterHour);
            temp.setScooterInCome(scooterInCome);
            temp.setScooterRate(scooterRate);
            temp.setTotal(total);
            temp.setTotalHour(totalHour);
            temp.setTotalIncome(totalIncome);
            temp.setTime(ti);
            result.add(temp);
        });
        result.sort(Comparator.comparing(MeteringChargeBenefitStaticVO::getTime));
        return result;
    }


    /**
     * 获取时间维度计算逆变器数据统计
     *
     * @param deviceName 变压器
     * @param dateType
     * @param beginTime
     * @param endTime
     * @return {@link List<MeteringChargeStaticVO>}
     * @author ZHH
     */
    private List<MeteringChargeStaticVO> obtainElectCountByDateType(String deviceName, DateTypeEnum dateType, String beginTime, String endTime){
        List<MeteringChargeStaticVO> result = new ArrayList<>();
        DeviceRespDTO device = new DeviceRespDTO();
        if (StringUtils.isNotBlank(deviceName)) {
            device = deviceApi.getByDeviceCode(new DeviceQueryRespDTO().setDeviceName(deviceName)).getCheckedData();
        }
        if (device == null) {
            return result;
        }
        //产品code
        String type = CHARGING_STATION_METER;
        CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(type);
        List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
        //小时统计收益
        List<MeteringChargeStaticVO> hour = new ArrayList<>();
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType.getValue(), 3, beginTime, endTime);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                MeteringChargeStaticVO powerBenefit = new MeteringChargeStaticVO();
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                //充电时长
                List<PropertyDocument> chargeHourList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, startParse, endParse, CH_TIME);
                BigDecimal chargeHour = chargeHourList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                //充电收入
                List<PropertyDocument> chargeIncomeList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, startParse, endParse, CH_FEE);
                BigDecimal chargeIncome = chargeIncomeList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                //充电量
                List<PropertyDocument> chargeCapacityList = meteringUseSaleOverviewByType(String.valueOf(device.getId()), productList, startParse, endParse, CH_CAPACITY);
                BigDecimal chargeCapacity = chargeCapacityList.stream().map(a -> new BigDecimal(a.getValue())).reduce(BigDecimal.ZERO, BigDecimal::add);
                //空闲时长
                BigDecimal fareTotal = BigDecimal.ZERO;
                chargeHourList.sort(Comparator.comparing(PropertyDocument::getCreateTime));
                long hoursBetween = ChronoUnit.MINUTES.between(startParse, endParse);
                if (LocalDateTime.now().toLocalDate().compareTo(endParse.toLocalDate()) <= 0) {
                    hoursBetween = ChronoUnit.MINUTES.between(startParse, LocalDateTime.now());
                }
                if (hoursBetween < 0 || (startParse.compareTo(LocalDateTime.now()) > 0 && endParse.compareTo(LocalDateTime.now()) > 0)) {
                    fareTotal = BigDecimal.ZERO;
                }else {
                    fareTotal = new BigDecimal(hoursBetween).divide(new BigDecimal("60"),2, RoundingMode.HALF_UP);
                    if (fareTotal.remainder(new BigDecimal("23.98")).equals(new BigDecimal("0.00"))) {
                        fareTotal = fareTotal.divide(new BigDecimal("23.98")).multiply(new BigDecimal("24"));
                    }
                    fareTotal = fareTotal.subtract(chargeHour);
                    if (fareTotal.compareTo(BigDecimal.ZERO) < 0) {
                        fareTotal = BigDecimal.ZERO;
                    }
                }
                powerBenefit.setTime(start);
                powerBenefit.setChargeCapacity(chargeCapacity);
                powerBenefit.setDeviceName(deviceName);
                powerBenefit.setChargeIncome(chargeIncome);
                powerBenefit.setChargeHour(chargeHour);
                powerBenefit.setIdleTime(fareTotal);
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
        if (result.size() > 0) {
            DeviceRespDTO finalDevice = device;
            result.forEach(de->{de.setChargeType(finalDevice.getProductName());});
        }
        return result;
    }

    private List<MeteringChargeStaticVO> getElectResultByDateType(DateTypeEnum dateType, String dateFormat, List<MeteringChargeStaticVO> hour) {
        List<MeteringChargeStaticVO> result = new ArrayList<>();
        Map<String, List<MeteringChargeStaticVO>> time = hour.stream().collect(Collectors.groupingBy(item -> {
            try {
                return new SimpleDateFormat(dateFormat).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getTime()));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }, Collectors.toList()));
        time.forEach((ti, hoList)->{
            MeteringChargeStaticVO temp = new MeteringChargeStaticVO();
            if (hoList.size() > 0) {
                temp.setDeviceName(hoList.get(0).getDeviceName());
            }
            temp.setTime(ti);
            BigDecimal chargeCapacity = hoList.stream().map(MeteringChargeStaticVO::getChargeCapacity).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal chargeIncome = hoList.stream().map(MeteringChargeStaticVO::getChargeIncome).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal chargeHour = hoList.stream().map(MeteringChargeStaticVO::getChargeHour).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal idleTime = hoList.stream().map(MeteringChargeStaticVO::getIdleTime).reduce(BigDecimal.ZERO, BigDecimal::add);
            temp.setChargeCapacity(chargeCapacity);
            temp.setChargeIncome(chargeIncome);
            temp.setChargeHour(chargeHour);
            temp.setIdleTime(idleTime);
            result.add(temp);
        });
        result.sort(Comparator.comparing(MeteringChargeStaticVO::getTime));
        return result;
    }

}
