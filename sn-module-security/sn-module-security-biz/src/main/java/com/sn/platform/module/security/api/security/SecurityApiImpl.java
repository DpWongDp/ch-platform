package com.sn.platform.module.security.api.security;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.BimPageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonProportionDataRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordBimDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordSaveReqDTO;
import com.sn.platform.module.security.api.security.dto.*;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmCountRespVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventExportReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventGroupShowVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.report.CockpitAlarmOrderFinishSituationVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.report.ReportAlarmReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordRespVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.convert.alarm.AlarmEventConvert;
import com.sn.platform.module.security.convert.weatherstation.WeatherStationConvert;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import com.sn.platform.module.security.dal.mysql.alarmrecord.AlarmRecordMapper;
import com.sn.platform.module.security.dal.mysql.weatherstation.WeatherStationMapper;
import com.sn.platform.module.security.enums.DictTypeConstants;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import com.sn.platform.module.security.enums.alarmrecord.AlarmTypeEnum;
import com.sn.platform.module.security.enums.security.DictTypeEnum;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import com.sn.platform.module.security.service.alarmorder.AlarmOrderService;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import com.sn.platform.module.security.service.alarmrecord.report.AlarmReportServiceImpl;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class SecurityApiImpl implements SecurityApi {

    @Resource
    private AlarmEventService alarmEventService;

    @Resource
    private AlarmRecordService alarmRecordService;

    @Resource
    private WeatherStationMapper weatherStationMapper;

    @Resource
    private DictDataApi dictDataApi;

    @Value("${bimAlarmCountUrl}")
    protected String bimAlarmCountUrl;

    @Value("${bimAlarmRecentCountUrl}")
    protected String bimAlarmRecentCountUrl;

    @Value("${dt.isDt:false}")
    private boolean isDt;

    @Resource
    private AlarmReportServiceImpl alarmReportService;

    @Resource
    private AlarmOrderService alarmOrderService;

    @Resource
    private AlarmRecordMapper alarmRecordMapper;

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

    @TenantIgnore
    @Override
    public CommonResult<AlarmChartRespDTO> countByLocationParentCode(BimAlarmQueryReqDTO bimAlarmQueryReqDTO) {
        AlarmChartRespDTO alarmChartRespDTO = new AlarmChartRespDTO();
        List<Map<String, Object>> map = alarmEventService.analysisAlarmOrder(bimAlarmQueryReqDTO);
        AlarmChartRespDTO.Axis xAxis = new AlarmChartRespDTO.Axis();
        List<AlarmChartRespDTO.Series> seriesList = new ArrayList<>();
        List<String> xDataList = new ArrayList<>();

        AlarmChartRespDTO.Series series = new AlarmChartRespDTO.Series();
        List<Long> dataList = new ArrayList<>();

        map.forEach(record -> {
            String spaceName = (String) record.get("spaceName");
            Object numObj = record.get("num");
            xDataList.add(spaceName);
            dataList.add(numObj != null ? ((Number) numObj).longValue() : 0L);
        });

        // 倒序排列
        dataList.sort(Collections.reverseOrder());

        series.setData(dataList);
        seriesList.add(series);
        xAxis.setData(xDataList);
        alarmChartRespDTO.setXAxis(xAxis);
        alarmChartRespDTO.setSeries(seriesList);
        return CommonResult.success(alarmChartRespDTO);
    }

    @TenantIgnore
    @Override
    public CommonResult<Map<String, Object>> countAlarmStatistics(BimAlarmQueryReqDTO bimAlarmQueryReqDTO) {
        Map<String, Object> map = alarmEventService.countAlarmStatistics(bimAlarmQueryReqDTO);
        return CommonResult.success(map);
    }

    @Override
    public CommonResult<BimPageResult<AlarmBimRecordRtspDTO>> getAlarmRecordPage(DeviceAlarmReqDTO pageReqVO) {
        AlarmRecordPageReqVO reqVO = new AlarmRecordPageReqVO();
        if (StringUtils.isNotBlank(pageReqVO.getAlarmType())){
            reqVO.setAlarmType(Integer.valueOf(pageReqVO.getAlarmType()));
        }
        if (StringUtils.isNotBlank(pageReqVO.getAlarmLevel())){
            reqVO.setAlarmLevel(Integer.valueOf(pageReqVO.getAlarmLevel()));
        }
        if (StringUtils.isNotBlank(pageReqVO.getStartTime())
                && StringUtils.isNotBlank(pageReqVO.getEndTime())){
            reqVO.setStartTime(pageReqVO.getStartTime());
            reqVO.setEndTime(pageReqVO.getEndTime());
        }
        if (StringUtils.isNotBlank(pageReqVO.getCategoryName())){
            reqVO.setCategoryName(pageReqVO.getCategoryName());
        }
        if (ObjectUtil.isNotNull(pageReqVO.getStatus())){
            reqVO.setStatus(pageReqVO.getStatus());
        }
        reqVO.setPageNo(pageReqVO.getPageNum());
        reqVO.setPageSize(pageReqVO.getPageSize());
        // 查库
        Long totalRecords = alarmRecordMapper.countRecordListForBim(reqVO);
        List<AlarmRecordBimDTO> list = alarmRecordService.getAlarmRecordPageForBim(reqVO);
        // 拆分类，组装成BIM需要的类后，返回
        List<AlarmBimRecordRtspDTO> rtspList = new ArrayList<>();
        for (AlarmRecordBimDTO recordBimDTO : list) {
            AlarmBimRecordRtspDTO rtspDTO = new AlarmBimRecordRtspDTO();
            rtspDTO.setEventCode(recordBimDTO.getId());
            rtspDTO.setAlarmName(recordBimDTO.getAlarmName());
            rtspDTO.setAlarmType(String.valueOf(recordBimDTO.getAlarmType()));
            rtspDTO.setAlarmTime(recordBimDTO.getAlarmTime());
            rtspDTO.setAlarmLevel(String.valueOf(recordBimDTO.getAlarmLevel()));
            rtspDTO.setAlarmLocation(recordBimDTO.getDeviceSpace());
            rtspDTO.setAlarmDesc(recordBimDTO.getAlarmDesc());
            rtspDTO.setDeviceName(recordBimDTO.getDeviceName());
            rtspDTO.setHandler(recordBimDTO.getHandlerName());
            rtspDTO.setHandleTime(recordBimDTO.getHandleTime());
            rtspDTO.setDeviceCode(recordBimDTO.getDeviceCode());
            rtspDTO.setSpaceId(recordBimDTO.getDeviceSpaceId());
            rtspDTO.setCategoryName(recordBimDTO.getCategoryName());
            rtspDTO.setStatus(AlarmRecordStatusEnum.getLabelByCode(recordBimDTO.getStatus()));
            rtspList.add(rtspDTO);
        }
        BimPageResult<AlarmBimRecordRtspDTO> pageResult = new BimPageResult<>();
        pageResult.setData(rtspList);
        pageResult.setPageNum(pageReqVO.getPageNum());
        pageResult.setPageSize(pageReqVO.getPageSize());
        pageResult.setRecordsTotal(totalRecords);
        return CommonResult.success(pageResult);
    }

    @TenantIgnore
    @Override
    public CommonResult<AlarmChartRespDTO> abnormalAlarmTrend(BimAlarmQueryReqDTO bimAlarmQueryReqDTO) {
        AlarmChartRespDTO alarmChartRespDTO = new AlarmChartRespDTO();
        List<Map<String, Object>> map = alarmEventService.abnormalAlarmTrend(bimAlarmQueryReqDTO);
        AlarmChartRespDTO.Axis xAxis = new AlarmChartRespDTO.Axis();
        List<AlarmChartRespDTO.Series> seriesList = new ArrayList<>();
        List<String> xDataList = new ArrayList<>();

        AlarmChartRespDTO.Series series = new AlarmChartRespDTO.Series();
        List<Long> dataList = new ArrayList<>();

        map.forEach(record -> {
            String spaceName = (String) record.get("time");
            Object numObj = record.get("num");
            xDataList.add(spaceName);
            dataList.add(numObj != null ? ((Number) numObj).longValue() : 0L);
        });

        series.setData(dataList);
        seriesList.add(series);
        xAxis.setData(xDataList);
        alarmChartRespDTO.setXAxis(xAxis);
        alarmChartRespDTO.setSeries(seriesList);
        return CommonResult.success(alarmChartRespDTO);
    }

    @Override
    public CommonResult<AlarmOrderFinishSituationRespDTO> analysisAlarmOrderCockpitByFinishSituation(
            AlarmOrderFinishSituationReqDTO reqDTO) {
        ReportAlarmReqVO reqVO = new ReportAlarmReqVO();
        reqVO.setStartTime(LocalDateTimeUtil.formatNormal(reqDTO.getStartTime()));
        reqVO.setEndTime(LocalDateTimeUtil.formatNormal(reqDTO.getEndTime()));
        CockpitAlarmOrderFinishSituationVO result = alarmReportService.analysisAlarmOrderCockpitByFinishSituationByPark(reqVO);
        AlarmOrderFinishSituationRespDTO respDTO = BeanUtil.toBean(result, AlarmOrderFinishSituationRespDTO.class);
        return success(respDTO);
    }

//    @Cacheable(
//            value = "security_alarm",
//            key = "'count_alarm_device:' + T(org.apache.commons.codec.digest.DigestUtils).md5Hex(" +
//                    "#deviceIds?.isEmpty() ? 'none' : #deviceIds.stream().sorted().collect(T(java.util.stream.Collectors).joining(',')))",
//            unless = "#result == null"
//    )
    @Override
    public CommonResult<Long> countAlarmDevice(List<String> deviceIds) {
        // 统计逻辑：未确认且非故障告警的告警记录数并按设备id去重
        long count = alarmRecordService.count(
                Wrappers.<AlarmRecordDO>query()
                        .select("DISTINCT device_id")
                        .in("alarm_type",
                                List.of(
                                        AlarmTypeEnum.security.getCode(),
                                        AlarmTypeEnum.energy.getCode(),
                                        AlarmTypeEnum.offline.getCode()
                                )
                        )
                        .eq("status", AlarmRecordStatusEnum.unconfirmed.getCode())
                        .in(CollUtil.isNotEmpty(deviceIds), "device_id", deviceIds)
        );
        return success(count);
    }

    @Override
    public CommonResult<List<String>> listAlarmDeviceId(List<String> deviceIds) {
        List<String> dataList = alarmRecordService.listObjs(
                Wrappers.<AlarmRecordDO> query()
                        .select("DISTINCT device_id")
                        .in("alarm_type",
                                List.of(
                                        AlarmTypeEnum.security.getCode(),
                                        AlarmTypeEnum.energy.getCode(),
                                        AlarmTypeEnum.offline.getCode()
                                )
                        )
                        .eq("status", AlarmRecordStatusEnum.unconfirmed.getCode())
                        .in(CollUtil.isNotEmpty(deviceIds), "device_id", deviceIds)
        );
        return success(dataList);
    }

    @Override
    public CommonResult<Long> countAlarmRecordByTime(String startTimeStr, String endTimeStr) {

        // 创建日期格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try {
            // 解析日期时间
            LocalDateTime startTime = LocalDateTime.parse(startTimeStr, formatter);
            LocalDateTime endTime = LocalDateTime.parse(endTimeStr, formatter);

            LambdaQueryWrapper<AlarmRecordDO> wrapper = new LambdaQueryWrapper<>();
            if (ObjectUtil.isAllNotEmpty(startTime, endTime)) {
                wrapper.between(AlarmRecordDO::getCreateTime, startTime, endTime);
            }
            Long count = alarmRecordMapper.selectCount(wrapper);
            return success(count);
        } catch (DateTimeParseException e) {
            // 处理日期格式错误
            return CommonResult.error(400, "日期格式错误，请使用 yyyy-MM-dd HH:mm:ss 格式");
        }
    }

    @Override
    public CommonResult<List<KeyValue<String, BigDecimal>>> alarmRecordTop5(Integer type) {
        ReportAlarmReqVO reqVO = new ReportAlarmReqVO();
        reqVO.setType(type);
        return success(alarmReportService.alarmRecordTop5(reqVO));
    }

    @Override
    public CommonResult<List<KeyValue<String, BigDecimal>>> trendAlarmRecord(AlarmTrendReqDTO reqDTO) {
        ReportAlarmReqVO reqVO = new ReportAlarmReqVO();
        reqVO.setStartTime(LocalDateTimeUtil.formatNormal(reqDTO.getStartTime()));
        reqVO.setEndTime(LocalDateTimeUtil.formatNormal(reqDTO.getEndTime()));
        reqVO.setInterval(reqDTO.getInterval());
        return success(alarmReportService.trendAlarmRecordByMonth(reqVO));
    }

    @Override
    public CommonResult<PageResult<AlarmRecordRespDTO>> getAlarmRecordPage(AlarmRecordPageReqDTO reqDTO) {
        AlarmRecordPageReqVO reqVO = com.sn.platform.framework.common.util.object.BeanUtils.toBean(reqDTO, AlarmRecordPageReqVO.class);
        PageResult<AlarmRecordDO> pageResult = alarmRecordService.getAlarmRecordPage(reqVO);
        return success(com.sn.platform.framework.common.util.object.BeanUtils.toBean(pageResult, AlarmRecordRespDTO.class));
    }

    @Override
    public CommonResult<AlarmRecordRespDTO> getAlarmRecord(String id) {
        AlarmRecordRespVO alarmRecord = alarmRecordService.getAlarmRecord(id);
        return success(BeanUtil.toBean(alarmRecord, AlarmRecordRespDTO.class));
    }

    @Override
    public CommonResult<Boolean> dealAlarmRecord(AlarmRecordSaveReqDTO alarmRecordSaveReqDTO) {
        AlarmRecordSaveReqVO alarmRecordSaveReqVO = new AlarmRecordSaveReqVO();
        BeanUtil.copyProperties(alarmRecordSaveReqDTO, alarmRecordSaveReqVO);
        alarmRecordService.updateAlarmRecord(alarmRecordSaveReqVO);
        return CommonResult.success(true);
    }

    @Override
    @TenantIgnore
    public CommonResult<List<AlarmOrderRespDTO>> getUnfinishedOrder() {
        List<AlarmOrderDO> allAlarmOrderList = alarmOrderService.getUnfinishedAlarmOrderList();
        List<AlarmOrderRespDTO> alarmOrderRespDTOS = BeanUtil.copyToList(allAlarmOrderList, AlarmOrderRespDTO.class);
        return success(alarmOrderRespDTOS);
    }
}
