package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.cockpit.enums.*;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.convert.metering.MeteringOverviewConvert;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.metering.MeteringOverviewService;
import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import static com.sn.platform.module.energy.enums.DataTypeConstants.CARBON_EMISSIONS_NAME;
import static com.sn.platform.module.energy.enums.DataTypeConstants.CARBON_RE_EMISSIONS_NAME;

/**
 * 能耗概览API
 * @author LLD
 * @date 2024/1/12
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeteringOverviewApiImpl implements MeteringOverviewApi{
    @Resource
    private SpaceApi spaceApi;

    @Resource
    private DeviceApi deviceApi;
    @Resource
    private MeteringPhotovoltaicService meteringPhotovoltaicService;
    @Resource
    private MeteringOverviewService meteringOverviewService;

    @Override
    public CommonResult<List<MeteringOverviewAnalysisRespDTO>> meteringOverviewAnalysis(MeteringOverviewReqDTO req) {
        List<MeteringOverviewAnalysisRespVO> list = meteringOverviewService.meteringOverviewAnalysis(MeteringOverviewConvert.INSTANCE.convert(req));
        return CommonResult.success(MeteringOverviewConvert.INSTANCE.covertList(list));
    }

    @Override
    public CommonResult<MeteringCommonRankResDTO> getRankByType(Integer type) {
        MeteringCommonRankResDTO re = new MeteringCommonRankResDTO();
        MeteringCommonProportionDataRespDTO data = new MeteringCommonProportionDataRespDTO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        String titleTemp1 = EnergyTypeConstants.ofKey(type).getTitleTemp1();
        List<MeteringPlaceTopRespVO> rankByType = meteringOverviewService.getRankByType(type);
        List<String> x = new ArrayList<>();
        List<BigDecimal> y = new ArrayList<>();
        if (rankByType.size() > 0) {
            for (MeteringPlaceTopRespVO meteringPlaceTopRespVO : rankByType) {
                SpaceRespDTO checkedData = spaceApi.getSpaceById(meteringPlaceTopRespVO.getLocationId()).getCheckedData();
                x.add(checkedData.getSpaceName());
                y.add(meteringPlaceTopRespVO.getValue());
            }
        }
        yData.put(titleTemp1, y);
        data.setChartdata(yData);
        data.setXData(x);
        re.setData(data);
        return CommonResult.success(re);
    }

    @Override
    public CommonResult<MeteringEnergyOverviewRespDTO> getEnergyOverview(List<Integer> type) {
//        MeteringEnergyOverviewRespDTO re = new MeteringEnergyOverviewRespDTO();
//        List<MeteringEnergyOverviewDataRespDTO> data = new ArrayList<>();
//        re.setData(Lists.newArrayList());
//        LocalDateTime now = LocalDateTime.now();
//        LocalDateTime beginTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
//        LocalDateTime endTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
//        List<MeteringOverviewYearRespVO> meteringOverviewYearRespVOS = meteringOverviewYearByType(type, beginTime, endTime);
//        for (EnergyOverviewTypeConstants value : EnergyOverviewTypeConstants.values()) {
//            MeteringEnergyOverviewDataRespDTO yData = new MeteringEnergyOverviewDataRespDTO();
//            List<MeteringOverviewYearRespVO> collect = meteringOverviewYearRespVOS.stream().filter(a -> a.getType().equals(value.getType())).collect(Collectors.toList());
//            yData.setValue("0");
//            yData.setUnit(value.getUnit());
//            yData.setName(value.getName());
//            if (collect.size() > 0) {
//                yData.setValue(collect.get(0).getValue().toString());
//            }
//            data.add(yData);
//        }
//        re.setData(data);
        return CommonResult.success(null);
    }

    @Override
    public CommonResult<MeteringCarbonTrendRespDTO> getCarbonOverview() {
        MeteringCarbonTrendRespDTO re = new MeteringCarbonTrendRespDTO();
        MeteringCarbonTrendDataRespDTO data = new MeteringCarbonTrendDataRespDTO();
        MeteringCarbonTrendDataYRespDTO yData = new MeteringCarbonTrendDataYRespDTO();
        MeteringCarbonAnalysisRespVO meteringOverviewYearRespVOS = meteringOverviewService.meteringOverviewCarbonAnalysis("year");
        List<MeteringDeviceRespVO> tpl = meteringOverviewYearRespVOS.getCarbonList();
        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        if (tpl.size() > 0) {
            resultList = tpl;
        }
        if (resultList.size() > 0) {
            for (MeteringDeviceRespVO meteringDeviceRespVO : resultList) {
                String xTitle = meteringDeviceRespVO.getDimension().substring(2).replace("-0", "-");
                x.add(xTitle);
                y.add(meteringDeviceRespVO.getValue().toString());
            }
        }
        yData.setYData(y);
        data.setData(yData);
        data.setXData(x);
        re.setData(data);
        return CommonResult.success(re);
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisMonthEnergyOverview(String beginTime, String endTime) {
        List<MeteringEnergyOverviewDataRespDTO> data = new ArrayList<>();
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByTypeConstants.WATER_SUMMARY_PRODUCT_CODES.getType());
        type.add(EnergyOverviewByTypeConstants.ELECT_SUMMARY_PRODUCT_CODES.getType());
        type.add(EnergyOverviewByTypeConstants.CARBON_GAS_METER.getType());
        type.add(EnergyOverviewByTypeConstants.NATURAL_GAS_METER.getType());
        type.add(EnergyOverviewByTypeConstants.OXYGEN_GAS_METER.getType());
        type.add(EnergyOverviewByTypeConstants.COMPRESSED_GAS_METER.getType());
        LocalDateTime now = LocalDateTime.now();
        //计算本月用水、电、气量
        LocalDateTime beginThisMonth = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
        LocalDateTime endThisMonth = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
        List<MeteringOverviewRespVO> meterThisMonth = meteringOverviewYearByType(type, beginThisMonth, endThisMonth);
        //计算上月用水、电、气量
        LocalDateTime beginLastMonth = LocalDateTime.of(LocalDate.from(LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN).minusDays(-2).with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
        LocalDateTime endLastMonth = LocalDateTime.of(LocalDate.from(LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN).minusDays(-2).with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
        List<MeteringOverviewRespVO> meterLastMonth = meteringOverviewYearByType(type, beginLastMonth, endLastMonth);
        //构造本月数据
        for (EnergyOverviewByTypeConstants value : EnergyOverviewByTypeConstants.values()) {
            MeteringEnergyOverviewDataRespDTO yData = new MeteringEnergyOverviewDataRespDTO();
            List<MeteringOverviewRespVO> collect = meterThisMonth.stream().filter(a -> a.getType().equals(value.getType())).collect(Collectors.toList());
            yData.setValue("0");
            yData.setUnit(value.getUnit());
            yData.setName(value.getTitle());
            if (collect.size() > 0) {
                yData.setValue(collect.get(0).getValue().toString());
            }
            data.add(yData);
            MeteringEnergyOverviewDataRespDTO rate = new MeteringEnergyOverviewDataRespDTO();
            rate.setValue("0");
            rate.setUnit("%");
            rate.setName("环比上月");
            //计算环比
            calcRate(value, meterLastMonth, rate, yData);
            data.add(rate);
        }
        return CommonResult.success(data);
    }

    private List<MeteringOverviewRespVO> meteringOverviewYearByType(List<String> type, LocalDateTime beginThisMonth, LocalDateTime endThisMonth) {
        List<MeteringOverviewRespVO> respVOS = new ArrayList<>();
        // 查询
        if (type.size() > 0) {
            Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
            for (String ty : type) {
                CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
                List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
                productMap.put(ty, productList);
            }
            for (String tp : type) {
                MeteringOverviewRespVO typeTemp = new MeteringOverviewRespVO();
                List<ElectricMeterDocument> typeElectData = meteringPhotovoltaicService.meteringOverviewByType(productMap.get(tp), beginThisMonth, endThisMonth, null);
                //统计总数值
                BigDecimal reduce = typeElectData.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                typeTemp.setName(tp);
                typeTemp.setType(tp);
                typeTemp.setValue(reduce);
                respVOS.add(typeTemp);
            }
        }
        return  respVOS;
    }

    private void calcRate(EnergyOverviewByTypeConstants value, List<MeteringOverviewRespVO> meterLastMonth, MeteringEnergyOverviewDataRespDTO data, MeteringEnergyOverviewDataRespDTO yData) {
        if (meterLastMonth.size() > 0) {
            List<MeteringOverviewRespVO> collect = meterLastMonth.stream().filter(meterLast ->
                    value.getType().equals(meterLast.getType())
            ).collect(Collectors.toList());
            if (collect.size() > 0) {
                data.setValue(String.valueOf(rate(new BigDecimal(yData.getValue()), collect.get(0).getValue())));
            }
        }
    }

    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if (current.compareTo(BigDecimal.ZERO) > 0) {
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous).multiply(BigDecimal.valueOf(100)).divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisYearEnergyReduction(String beginTime, String endTime) {
        LocalDateTime now = LocalDateTime.now();
        //今年时间
        LocalDateTime firstDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime lastDayOfYear = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
        List<MeteringEnergyOverviewDataRespDTO> respDTOS = meteringPhotovoltaicService.getAllCarbonEmissions(firstDayOfYear, lastDayOfYear);
        return CommonResult.success(respDTOS);
    }


    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getGreenEnergyReductioUse(String beginTime, String endTime) {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        String dateType = DateTypeEnum.YEAR.getValue();
        //碳排放
        List<BigDecimal> tpData = new ArrayList<>();
        //碳减排放
        List<BigDecimal> tjpData = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 1, null, null);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                List<MeteringEnergyOverviewDataRespDTO> respDTOS = meteringPhotovoltaicService.getAllCarbonEmissions(startParse, endParse);
                for (MeteringEnergyOverviewDataRespDTO dto : respDTOS) {
                    if (dto.getName().equals(CARBON_EMISSIONS_NAME)) {
                        tpData.add(new BigDecimal(dto.getValue()));
                    }
                    if (dto.getName().equals(CARBON_RE_EMISSIONS_NAME)) {
                        tjpData.add(new BigDecimal(dto.getValue()));
                    }
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7));
                }else{
                    xData.add(start.substring(0, 10));
                }
            }
        }
        yData.put(EnergyOverviewByCarbonConstants.CARBON_EMISSIONS.getTitle(), tpData);
        yData.put(EnergyOverviewByCarbonConstants.CARBON_RE_EMISSIONS.getTitle(), tjpData);
        respDTO.setChartdata(yData);
        respDTO.setXData(xData);
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getThisYearEnergySaveTrend(String beginTime, String endTime) {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        MeteringCommonProportionDataRespVO year = meteringPhotovoltaicService.electGenerateTrend("year");
        Map<String, List<BigDecimal>> chartData = year.getChartData();
        Map<String, List<BigDecimal>> data = new HashMap<>();
        chartData.forEach((k,v)->{
            if(k.equals(EnergyOverviewByElectTrendConstants.USE.getTitle())){
                data.put(k, v);
            }
        } );
        respDTO.setChartdata(data);
        respDTO.setXData(year.getXData());
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getEnergyTrendByType(Integer type) {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        String dateType = DateTypeEnum.WEEK.getValue();
        //用量根据type来计算
        EnergyOverviewByTypeConstants energyOverviewByTypeConstants = EnergyOverviewByTypeConstants.ofName(type.toString());
        List<BigDecimal> useTotal = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 0, null, null);
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                if (energyOverviewByTypeConstants != null) {
                    List<MeteringOverviewRespVO> meterLastMonth = meteringOverviewYearByType(Collections.singletonList(energyOverviewByTypeConstants.getType()), startParse, endParse);
                    BigDecimal total = BigDecimal.ZERO;
                    if (meterLastMonth.size() > 0) {
                        total = meterLastMonth.get(0).getValue();
                    }
                    useTotal.add(total);
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7));
                }else{
                    xData.add(start.substring(0, 10));
                }
            }
        }
        yData.put("Data 1", useTotal);
        respDTO.setChartdata(yData);
        respDTO.setXData(xData);
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<List<Map<String,Object>>> getEnergyTopByType(Integer type) {
        List<Map<String,Object>> result = new ArrayList<>();
        EnergyOverviewByTypeConstants energyOverviewByTypeConstants = EnergyOverviewByTypeConstants.ofName(type.toString());
        //地点数据map
        Map<String, BigDecimal> resulTemp = new HashMap<>();
        if (energyOverviewByTypeConstants != null) {
            List<ProductSimpleInfoDTO> allProductList = new ArrayList<>();
            CommonResult<List<ProductSimpleInfoDTO>> allProductListByCode = deviceApi.getProductListByCode(energyOverviewByTypeConstants.getType());
            allProductList = allProductListByCode.getCheckedData();
            //获取所有设备用
            List<ElectricMeterDocument> typeElectData = meteringPhotovoltaicService.meteringOverviewByType(allProductList, null, null, null);
            if (typeElectData.size() > 0) {
                //根据设备汇总数据
                Map<String, List<ElectricMeterDocument>> collect = typeElectData.stream().collect(Collectors.groupingBy(ElectricMeterDocument::getDeviceId, Collectors.toList()));
                Map<String, BigDecimal> finalResult = resulTemp;
                collect.forEach((k, v)->{
                    CommonResult<DeviceRespDTO> deviceRsp = deviceApi.getDevice(Long.valueOf(k));;
                    DeviceRespDTO device = deviceRsp.getCheckedData();
                    BigDecimal total = finalResult.get(device.getDevicePlace());
                    //汇总设备地点数值
                    BigDecimal data = v.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    if (total == null) {
                        total = BigDecimal.ZERO;
                    }else {
                        total = total.add(data);
                    }
                    finalResult.put(device.getDevicePlace(), total);
                });
                //排序
                resulTemp = finalResult.entrySet().stream()
                        .sorted(Entry.<String, BigDecimal>comparingByValue().reversed())
                        .collect(Collectors.toMap(
                                Entry::getKey, // 保持键不变
                                Entry::getValue, // 保持值不变
                                (oldValue, newValue) -> oldValue, // 如果出现键冲突，保留旧值（这里不应该发生，只是Map接口要求提供一个合并函数）
                                LinkedHashMap::new // 使用LinkedHashMap保持插入顺序，即按值降序
                        ));
            }
        }
        if (resulTemp.size() > 0) {
            resulTemp.forEach((k,v)->{
                Map<String,Object> mapTemp = new HashMap<>();
                mapTemp.put("x", k);
                mapTemp.put("y", v);
                result.add(mapTemp);
            });
        }
        return CommonResult.success(result);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getGreenEnergyOverview(String beginTime, String endTime) {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        String dateType = DateTypeEnum.YEAR.getValue();
        //产品code
        List<String> type = new ArrayList<>();
        type.add(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getType());
        type.add(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getType());
        List<BigDecimal> cdzData = new ArrayList<>();
        List<BigDecimal> gfbData = new ArrayList<>();
        List<String> xData = new ArrayList<>();
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(dateType, 1, null, null);
        if (dateListByType.size() > 0) {
            Map<String, List<ProductSimpleInfoDTO>> productMap = new HashMap<>();
            for (String ty : type) {
                CommonResult<List<ProductSimpleInfoDTO>> productListByCode = deviceApi.getProductListByCode(ty);
                List<ProductSimpleInfoDTO> productList = productListByCode.getCheckedData();
                productMap.put(ty, productList);
            }
            for (Map<String, String> timeMap : dateListByType) {
                String start = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME);
                String end = timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME);
                LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                for (String ty : type) {
                    //汇总光伏板与与发电量
                    List<ElectricMeterDocument> elect = meteringPhotovoltaicService.meteringOverviewByType(productMap.get(ty), startParse, endParse, null);
                    BigDecimal electTotal = elect.stream().map(ElectricMeterDocument::getValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //汇总充电桩用电量
                    if (ty.equals(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getType())) {
                        gfbData.add(electTotal);
                    }
                    if (ty.equals(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getType())) {
                        cdzData.add(electTotal);
                    }
                }
                //x轴数据
                if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                    xData.add(start.substring(0, 7));
                }else{
                    xData.add(start.substring(0, 10));
                }
            }
        }
        yData.put(EnergyOverviewByElectConstants.CHARGING_STATION_METER.getTitle(), cdzData);
        yData.put(EnergyOverviewByElectConstants.PHOTOVOLTAIC_PANELS_METER.getTitle(), gfbData);
        respDTO.setChartdata(yData);
        respDTO.setXData(xData);
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getTodayPhotovoltaics(String beginTime, String endTime) {
        List<MeteringEnergyOverviewDataRespDTO> respDTOS = new ArrayList<>();
        MeteringOverviewBaseInformationVO meter = meteringPhotovoltaicService.basicInformationOverview();
        MeteringEnergyOverviewDataRespDTO gfNum = new MeteringEnergyOverviewDataRespDTO();
        gfNum.setValue(String.valueOf(meter.getGfbNumber()));
        gfNum.setUnit("个");
        gfNum.setName("光伏板");
        MeteringEnergyOverviewDataRespDTO total = new MeteringEnergyOverviewDataRespDTO();
        total.setValue(String.valueOf(meter.getTotal()));
        total.setUnit("kWh");
        total.setName("发电量");
        MeteringEnergyOverviewDataRespDTO income = new MeteringEnergyOverviewDataRespDTO();
        income.setValue(String.valueOf(meter.getTotal()));
        income.setUnit("元");
        income.setName("收益");
        MeteringEnergyOverviewDataRespDTO electHour = new MeteringEnergyOverviewDataRespDTO();
        electHour.setValue(String.valueOf(meter.getTotal()));
        electHour.setUnit("h");
        electHour.setName("发电时长");
        respDTOS.add(gfNum);
        respDTOS.add(total);
        respDTOS.add(income);
        respDTOS.add(electHour);
        return CommonResult.success(respDTOS);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getPowerGenerationAnalysis() {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        MeteringCommonProportionDataRespVO year = meteringPhotovoltaicService.electGenerateTrend("year");
        Map<String, List<BigDecimal>> chartData = year.getChartData();
        Map<String, List<BigDecimal>> data = new HashMap<>();
        chartData.forEach((k,v)->{
            if(k.equals(EnergyOverviewByElectTrendConstants.TOTAL.getTitle())){
                data.put(k, v);
            }
        } );
        respDTO.setChartdata(data);
        respDTO.setXData(year.getXData());
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getPowerGenerationDuration() {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        MeteringCommonProportionDataRespVO year = meteringPhotovoltaicService.equivalentElectHour("year");
        Map<String, List<BigDecimal>> chartData = year.getChartData();
        Map<String, List<BigDecimal>> data = new HashMap<>();
        chartData.forEach((k,v)->{
            if(k.equals("等效发电时长")){
                data.put("发电时长分析", v);
            }
        } );
        respDTO.setChartdata(data);
        respDTO.setXData(year.getXData());
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getEnvironmentalMonitoring() {
        List<MeteringEnergyOverviewDataRespDTO> respDTOS = new ArrayList<>();
        CommonResult<List<LatestWeatherStation>> weatherRecord = deviceApi.getWeatherRecord();
        List<LatestWeatherStation> checkedData = weatherRecord.getCheckedData();
        if (checkedData.size() > 0) {
            LatestWeatherStation latestWeatherStation = checkedData.get(0);
            //温度
            MeteringEnergyOverviewDataRespDTO te = new MeteringEnergyOverviewDataRespDTO();
            te.setValue(latestWeatherStation.getTemperature());
            te.setUnit(EnergyOverviewWeatherConstants.TEMPERATURE.getUnit());
            te.setName(EnergyOverviewWeatherConstants.TEMPERATURE.getTitle());
            //湿度
            MeteringEnergyOverviewDataRespDTO hu = new MeteringEnergyOverviewDataRespDTO();
            hu.setValue(latestWeatherStation.getHumidity());
            hu.setUnit(EnergyOverviewWeatherConstants.HUMIDITY.getUnit());
            hu.setName(EnergyOverviewWeatherConstants.HUMIDITY.getTitle());
            //太阳辐射
            MeteringEnergyOverviewDataRespDTO fs = new MeteringEnergyOverviewDataRespDTO();
            fs.setValue(latestWeatherStation.getSunshine());
            fs.setUnit(EnergyOverviewWeatherConstants.SOLAR_RADIATION.getUnit());
            fs.setName(EnergyOverviewWeatherConstants.SOLAR_RADIATION.getTitle());
            //日照时长
            MeteringEnergyOverviewDataRespDTO sc = new MeteringEnergyOverviewDataRespDTO();
            sc.setValue(latestWeatherStation.getSunlightHours());
            sc.setUnit(EnergyOverviewWeatherConstants.SUNLIGHT_DURATION.getUnit());
            sc.setName(EnergyOverviewWeatherConstants.SUNLIGHT_DURATION.getTitle());
            respDTOS.add(te);
            respDTOS.add(hu);
            respDTOS.add(fs);
            respDTOS.add(sc);
        }
        return CommonResult.success(respDTOS);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getElectricityAnalysis() {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        MeteringCommonProportionDataRespVO year = meteringPhotovoltaicService.electGenerateTrend("year");
        Map<String, List<BigDecimal>> chartData = year.getChartData();
        Map<String, List<BigDecimal>> data = new HashMap<>();
        chartData.forEach((k,v)->{
            if(k.equals(EnergyOverviewByElectTrendConstants.USE.getTitle()) || k.equals(EnergyOverviewByElectTrendConstants.SALE.getTitle())){
                data.put(k, v);
            }
        } );
        respDTO.setChartdata(data);
        respDTO.setXData(year.getXData());
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<MeteringCommonProportionDataRespDTO> getBenefitAnalysis() {
        MeteringCommonProportionDataRespDTO respDTO = new MeteringCommonProportionDataRespDTO();
        MeteringCommonProportionDataRespVO year = meteringPhotovoltaicService.powerGenerationRevenue("year");
        Map<String, List<BigDecimal>> chartData = year.getChartData();
        respDTO.setChartdata(chartData);
        respDTO.setXData(year.getXData());
        return CommonResult.success(respDTO);
    }

}
