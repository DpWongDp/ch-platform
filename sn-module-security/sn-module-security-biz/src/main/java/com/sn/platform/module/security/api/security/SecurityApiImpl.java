package com.sn.platform.module.security.api.security;

import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.module.assets.api.driver.hik.entranceguard.LatestTrafficRecord;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonProportionDataRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.security.api.security.dto.*;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmCountRespVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventExportReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventGroupShowVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExportReqVO;
import com.sn.platform.module.security.convert.alarm.AlarmEventConvert;
import com.sn.platform.module.security.convert.trafficrecord.TrafficRecordConvert;
import com.sn.platform.module.security.convert.weatherstation.WeatherStationConvert;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import com.sn.platform.module.security.dal.mysql.weatherstation.WeatherStationMapper;
import com.sn.platform.module.security.enums.DictTypeConstants;
import com.sn.platform.module.security.enums.security.DictTypeEnum;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
import com.sn.platform.module.security.service.carrecord.ParkingSituationService;
import com.sn.platform.module.security.service.trafficrecord.TrafficRecordService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class SecurityApiImpl implements SecurityApi {

    @Resource
    private AlarmEventService alarmEventService;

    @Resource
    private TrafficRecordService trafficRecordService;
    @Resource
    private WeatherStationMapper weatherStationMapper;

    @Resource
    private ParkingSituationService parkingSituationService;

    @Resource
    private CarRecordService carRecordService;
    @Resource
    private DictDataApi dictDataApi;

    @Value("${bimAlarmCountUrl}")
    protected String bimAlarmCountUrl;

    @Value("${bimAlarmRecentCountUrl}")
    protected String bimAlarmRecentCountUrl;

    @Value("${dt.isDt:false}")
    private boolean isDt;


    @Override
    public CommonResult<List<SecurityAlarmCountRespDTO>> analysisSecurityAlarmCount(SecurityAlarmCountQueryDTO query) {
        //生产安全
        List<AlarmCountRespVO> alarmCountRespVOS = alarmEventService.statisticsCountAlarmDate(query.getUserId(), query.getDateType(), query.getOrderType());
        //低碳工厂
        if (isDt) {
            List<AlarmCountRespVO> alarmCountRespTemp = obtainDtAlarmCountRecentYear(query.getDateType());
            if (alarmCountRespVOS.size() > 0) {
                for (AlarmCountRespVO alarmCountRespVO : alarmCountRespVOS) {
                    if (alarmCountRespVO.getName().equals("告警总数")) {
                        List<Map<String, Object>> data1 = alarmCountRespVO.getData();
                        List<Map<String, Object>> respVOData = new ArrayList<>();
                        List<AlarmCountRespVO> alarm = alarmCountRespTemp.stream().filter(a -> a.getName().equals("告警总数")).collect(Collectors.toList());
                        if (alarm.size() > 0) {
                            List<Map<String, Object>> data = alarm.get(0).getData();
                            if (data1 != null) {
                                for (Map<String, Object> stringObjectMap : data1) {
                                    List<Map<String, Object>> collect = data.stream().filter(de -> stringObjectMap.get("name").equals(de.get("name"))).collect(Collectors.toList());
                                    if (collect.size() > 0) {
                                        stringObjectMap.put("value", Integer.parseInt(stringObjectMap.get("value").toString()) + Integer.parseInt(collect.get(0).get("value").toString()));
                                    }
                                    respVOData.add(stringObjectMap);
                                }
                                alarmCountRespVO.setData(respVOData);
                            }else {
                                alarmCountRespVO.setData(data);
                            }
                        }
                    }
                }
            }
        }
        return success(AlarmEventConvert.INSTANCE.convertListCountDto(alarmCountRespVOS));
    }

    @Override
    public CommonResult<SecurityAlarmRespDTO> getAlarmEvent(Long id) {
        AlarmEventDO alarmEvent = alarmEventService.getAlarmEvent(String.valueOf(id));
        return success(AlarmEventConvert.INSTANCE.convertListCountDto(alarmEvent));
    }

    @Override
    public CommonResult<Boolean> insertRecordBatch(List<LatestTrafficRecord> insertDto) {
        if (insertDto.size() > 0) {
            List<TrafficRecordCreateReqVO> insert = TrafficRecordConvert.INSTANCE.convertDtoList(insertDto);
            trafficRecordService.createTrafficRecordBatch(insert);
        }
        return success(Boolean.TRUE);
    }

    @Override
    public CommonResult<SecurityTrafficRecordRespDTO> getTrafficRecord() {
        SecurityTrafficRecordRespDTO re = new SecurityTrafficRecordRespDTO();
        List<SecurityTrafficRecordDataRespDTO> respDTOS = new ArrayList<>();
        TrafficRecordExportReqVO exportReqVO = new TrafficRecordExportReqVO();
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = LocalDateTime.now().plusDays(-1);
        time[1] = LocalDateTime.now();
        exportReqVO.setEventTime(time);
        List<TrafficRecordDO> trafficRecordList = trafficRecordService.getTrafficRecordList(exportReqVO);
        if (trafficRecordList.size() > 0) {
            for (TrafficRecordDO trafficRecordDO : trafficRecordList) {
                SecurityTrafficRecordDataRespDTO te = new SecurityTrafficRecordDataRespDTO();
                te.setName(trafficRecordDO.getPersonName());
                te.setImgurl(trafficRecordDO.getPicUri());
                te.setType(trafficRecordDO.getInAndOutType() == 0 ? "出" : (trafficRecordDO.getInAndOutType() == 1 ? "进" : "未知"));
                te.setFrom(trafficRecordDO.getCrossPlace());
                te.setTime(trafficRecordDO.getEventTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                respDTOS.add(te);
            }
        }
        re.setData(respDTOS);
        return success(re);
    }

    @Override
    public CommonResult<SecurityAiAlarmRespDTO> getAiAlarmCount() {
        SecurityAiAlarmRespDTO respDTO = new SecurityAiAlarmRespDTO();
        SecurityAiAlarmDataRespDTO dataRespDTO = new SecurityAiAlarmDataRespDTO();
        List<Map<String, Object>> today = alarmEventService.getAiAlarmCount(LocalDateTime.now());
        List<Map<String, Object>> yes = alarmEventService.getAiAlarmCount(LocalDateTime.now().plusDays(-1));
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeConstants.ORDER_TYPE);
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        Map<String, List<BigDecimal>> y = new HashMap<>();
        if (!dictList.isSuccess()) {
            throw exception("菜单字典远程调用异常!!");
        }
        List<BigDecimal> toDayData = new ArrayList<>();
        List<BigDecimal> yesData = new ArrayList<>();
        List<String> x = new ArrayList<>();
        dictList.getData().forEach(dictDataRespDTO -> {
            if (!dictDataRespDTO.getLabel().equals("首页")) {
                BigDecimal toDayTemp = BigDecimal.ZERO;
                BigDecimal yesTemp = BigDecimal.ZERO;
                toDayTemp = getNotZeroValue(today, dictDataRespDTO, toDayTemp);
                yesTemp = getNotZeroValue(yes, dictDataRespDTO, yesTemp);
                x.add(dictDataRespDTO.getLabel());
                toDayData.add(toDayTemp);
                yesData.add(yesTemp);
            }
        });
        BigDecimal toDayTemp = BigDecimal.ZERO;
        BigDecimal yesTemp = BigDecimal.ZERO;
        List<Map<String, Object>> todayTe = obtainDtAlarmCountThisYear(LocalDateTime.of(LocalDate.from(LocalDateTime.now()), LocalTime.MIN).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),LocalDateTime.of(LocalDate.from(LocalDateTime.now()), LocalTime.MAX).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        List<Map<String, Object>> yesTe = obtainDtAlarmCountThisYear(LocalDateTime.of(LocalDate.from(LocalDateTime.now().minusDays(-1)), LocalTime.MIN).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),LocalDateTime.of(LocalDate.from(LocalDateTime.now().minusDays(-1)), LocalTime.MAX).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        for (Map<String, Object> checkedDatum : todayTe) {
            if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()) != null) {
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(-1)) {
                    toDayTemp = toDayTemp.add(new BigDecimal(checkedDatum.get("num").toString()));
                }
            }
        }
        for (Map<String, Object> checkedDatum : yesTe) {
            if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(-1)) {
                yesTemp = yesTemp.add(new BigDecimal(checkedDatum.get("num").toString()));
            }
        }
        x.add("设备告警");
        toDayData.add(toDayTemp);
        yesData.add(yesTemp);
        y.put("今日", toDayData);
        y.put("昨日", yesData);
        dataRespDTO.setData(y);
        dataRespDTO.setXData(x);
        respDTO.setData(dataRespDTO);
        return success(respDTO);
    }

    private BigDecimal getNotZeroValue(List<Map<String, Object>> yes, DictDataRespDTO dictDataRespDTO, BigDecimal temp) {
        if (yes.size() > 0) {
            for (Map<String, Object> alarmEventDO : yes) {
                if (dictDataRespDTO.getValue().equals(alarmEventDO.get(DictTypeEnum.ORDER_TYPE.getValue()).toString())) {
                    alarmEventDO.put(DictTypeEnum.ORDER_TYPE.getValue(), dictDataRespDTO.getLabel());
                    temp = new BigDecimal(alarmEventDO.get("num").toString());
                }
            }
        }
        return temp;
    }


    @Override
    public CommonResult<BigDecimal> countAlarmByToday() {
        BigDecimal count = BigDecimal.ZERO;
        List<AlarmEventGroupShowVO> countPlace = alarmEventService.countTotalByTimeSpan(null,
                DateStrUtil.beginOfToday(),
                DateStrUtil.endOfToday());
        if (countPlace.size() > 0) {
            count = countPlace.stream().map(AlarmEventGroupShowVO::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        return success(count);
    }

    @Override
    public CommonResult<MeteringCommonRankResDTO> analysisWeekTopPlace() {
        MeteringCommonRankResDTO re = new MeteringCommonRankResDTO();
        Map<Integer, Object> integerObjectMap = alarmEventService.analysisWeekTopPlace(null);
        MeteringCommonProportionDataRespDTO data = new MeteringCommonProportionDataRespDTO();
        Map<String, List<BigDecimal>> yData = new HashMap<>();
        List<String> x = new ArrayList<>();
        List<BigDecimal> y = new ArrayList<>();
        if (integerObjectMap.size() > 0) {
            integerObjectMap.forEach((k,v)->{
                AlarmEventGroupShowVO value =  (AlarmEventGroupShowVO) v;
                x.add(value.getName());
                y.add(value.getTotal());
            });
        }
        yData.put("本周告警数", y);
        data.setChartdata(yData);
        data.setXData(x);
        re.setData(data);
        return CommonResult.success(re);
    }

    @Override
    public CommonResult<Boolean> insertWeatherStation(List<LatestWeatherStation> insert) {
        if (insert.size() > 0) {
            List<WeatherStationDO> inserts = WeatherStationConvert.INSTANCE.convertList04(insert);
            weatherStationMapper.insertBatch(inserts);
        }
        return success(Boolean.TRUE);
    }

    @Override
    public CommonResult<String> updateBusiness(EventAlarmBusinessCreateDTO dto) {
        alarmEventService.sendEventBusinessMessage(dto);
        return CommonResult.success(GlobalErrorCodeConstants.SUCCESS.getMsg());
    }

    @Override
    public CommonResult<Long> countAlarmByTimeAndDeviceCode(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return CommonResult.success(alarmEventService.getAlarmByTimeAndDeviceCode(securityDeviceAlarmDTO));
    }

    @Override
    public CommonResult<List<String>> countChildTypeByDevice(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return CommonResult.success(alarmEventService.countChildTypeByDevice(securityDeviceAlarmDTO));
    }

    @Override
    public CommonResult<List<EventAlarmChildTypeRespDTO>> countMapByChildType(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return CommonResult.success(alarmEventService.countMapByChildType(securityDeviceAlarmDTO));
    }

    @Override
    public CommonResult<EventAlarmPointCountDTO> countroomAlarmStatistics(SecurityDeviceAlarmDTO securityDeviceAlarmDTO) {
        return CommonResult.success(alarmEventService.countroomAlarmStatistics(securityDeviceAlarmDTO));
    }


    @Override
    public CommonResult<List<SecurityAlarmRespDTO>> getAlarmData(BimAlarmEventQueryReqDTO dto) {
        AlarmEventExportReqVO query = new AlarmEventExportReqVO();
        BeanUtils.copyProperties(dto, query);
        List<AlarmEventDO> alarmEventList = alarmEventService.getAlarmEventList(query);
        return CommonResult.success(AlarmEventConvert.INSTANCE.convertListDto(alarmEventList));
    }

    @Override
    public CommonResult<List<Map<String, Object>>> analysisSecurityAlarmTypeCount() {
        LocalDateTime startTime = LocalDateTime.of(LocalDate.from(LocalDateTime.now().with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.now();
        List<Map<String, Object>> thisYear = alarmEventService.analysisSecurityAlarmTypeCount(startTime, endTime);
        return CommonResult.success(thisYear);
    }

    @Override
    public CommonResult<List<Map<String, Object>>> getTrafficStatisticsByTime(@RequestParam Map<String, Object> params) {
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.IN_AND_OUT_TYPE.getValue());
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        if (dictList.isSuccess()) {
            List<Map<String, Object>> result = trafficRecordService.countTrafficStatisticsByTime(params);
            return CommonResult.success(addDefaultValue(result,dictList.getData()));
        }else {
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"菜单字典远程调用异常!!");
        }
    }

    @Override
    public CommonResult<List<Map<String, Object>>> getPersonNumCountDay() {
        List<Map<String, Object>> personTrafficByDay =  trafficRecordService.getPersonTrafficByDay();
        return CommonResult.success(personTrafficByDay);
    }

    @Override
    public CommonResult<List<Map<String, Object>>> getCarTrafficStatisticsByTime(String dateType) {
        List<Map<String, Object>> resultBean = parkingSituationService.getCarTrafficByDateType(dateType);
        return CommonResult.success(resultBean);
    }

    @Override
    public CommonResult<List<Map<String, Object>>> getCarPersonNumCountDay() {
        List<Map<String, Object>> result = parkingSituationService.countCar();
        return CommonResult.success(result);
    }

    @Override
    public CommonResult<List<SecurityTrafficRecordDataRespDTO>> getCarTrafficRecord() {
        List<SecurityTrafficRecordDataRespDTO> result = new ArrayList<>();
        CarRecordPageReqVO pageModel = new CarRecordPageReqVO();
        pageModel.setPageNo(1);
        pageModel.setPageSize(30);
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = LocalDateTime.now().plusDays(-1);
        time[1] = LocalDateTime.now();
        pageModel.setCrossTime(time);
        PageResult<CarRecordDO> pageResult = carRecordService.getCarRecordPage(pageModel);
        List<CarRecordDO> list = pageResult.getList();
        if (list.size() > 0) {
            for (CarRecordDO trafficRecordDO : list) {
                SecurityTrafficRecordDataRespDTO te = new SecurityTrafficRecordDataRespDTO();
                te.setName(trafficRecordDO.getPlateNo());
                te.setImgurl(trafficRecordDO.getVehiclePicUri());
                te.setType(trafficRecordDO.getVehicleOut() == 0 ? "入" : (trafficRecordDO.getVehicleOut() == 1 ? "出" : "未知"));
                te.setFrom(trafficRecordDO.getEntranceName());
                te.setTime(trafficRecordDO.getCrossTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                result.add(te);
            }
        }
        return CommonResult.success(result);
    }

    private List<Map<String, Object>> addDefaultValue(List<Map<String, Object>> list, List<DictDataRespDTO> dictDataRespDTOS) {
        List<Map<String, Object>> re = new ArrayList<>();
        List<String> listMapKey=list.stream().map(map -> map.get("name").toString()).collect(Collectors.toList());
        List<DictDataRespDTO> zero = dictDataRespDTOS.stream().filter(sysParam -> !listMapKey.contains(sysParam.getValue())).collect(Collectors.toList());
        List<DictDataRespDTO> notZero = dictDataRespDTOS.stream().filter(sysParam -> listMapKey.contains(sysParam.getValue())).collect(Collectors.toList());
        zero.forEach(sysParam -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", sysParam.getLabel());
            map.put("value", 0);
            re.add(map);
        });
        notZero.forEach(sysParam -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", sysParam.getLabel());
            list.forEach(te->{
                if(te.get("name").toString().equals(sysParam.getValue())){
                    map.put("value",te.get("value"));
                }
            });
            re.add(map);
        });
        return re;
    }


    @Override
    public CommonResult<BigDecimal> countAlarmByTime(String startTime, String endTime) {
        BigDecimal result = BigDecimal.ZERO;
        List<Map<String, Object>> resultMap = new ArrayList<>();
        //生产安全告警
        resultMap = alarmEventService.analysisThisYearAlarm(null, startTime, endTime);
        //设备告警
        if (isDt) {
            List<Map<String, Object>> device = obtainDtAlarmCountThisYear(startTime, endTime);
            resultMap.addAll(device);
        }
        for (Map<String, Object> checkedDatum : resultMap) {
            if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()) != null) {
                result = result.add(new BigDecimal(checkedDatum.get("num").toString()));
            }
        }
        return success(result);

    }
    private List<Map<String, Object>> obtainDtAlarmCountThisYear(String time, String endTime) {
        List<Map<String, Object>> result = new ArrayList<>();
        String post = HttpRequest.get(bimAlarmCountUrl.concat("?time=").concat(time).concat("&endTime=").concat(endTime))
                .contentType(ContentType.JSON.getValue())
                .timeout(2000)
                .execute()
                .body();
        String data = JSONUtil.parseObj(post).get("data").toString();
        List<Object> dataValue = JSONArray.parseArray(data);
        for (Object object : dataValue) {
            Map <String,Object> ret = (Map<String, Object>) object;//取出list里面的值转为map
            result.add(ret);
        }
        return result;
    }

    private List<AlarmCountRespVO> obtainDtAlarmCountRecentYear(String dateType) {
        List<AlarmCountRespVO> result = new ArrayList<>();
        String post = HttpRequest.get(bimAlarmRecentCountUrl.concat("?dateType=").concat(dateType))
                .contentType(ContentType.JSON.getValue())
                .timeout(2000)
                .execute()
                .body();
        String data = JSONUtil.parseObj(post).get("data").toString();
        List<Object> dataValue = JSONArray.parseArray(data);
        for (Object object : dataValue) {
            AlarmCountRespVO ret = JsonUtils.parseObject(JsonUtils.toJsonString(object), AlarmCountRespVO.class) ;//取出list里面的值转为map
            result.add(ret);
        }
        return result;
    }

}
