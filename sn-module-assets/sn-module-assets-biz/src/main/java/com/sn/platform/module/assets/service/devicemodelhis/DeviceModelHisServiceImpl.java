package com.sn.platform.module.assets.service.devicemodelhis;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.mq.rocketmq.message.DeviceMessage;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.driver.model.TemplateParamDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.*;
import com.sn.platform.module.assets.convert.devicemodelhis.DeviceModelHisConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.devicemodelhis.DeviceModelHisMapper;
import com.sn.platform.module.assets.dal.mysql.deviceruntime.DeviceRunTimeMapper;
import com.sn.platform.module.assets.enums.device.DeviceWeatherEnum;
import com.sn.platform.module.assets.enums.devicerunlogs.DeviceRunLogsEnum;
import com.sn.platform.module.assets.enums.deviceruntime.DeviceRunTimeTypeEnum;
import com.sn.platform.module.assets.service.devicerunlogs.DeviceRunLogsService;
import com.sn.platform.module.security.api.security.SecurityApi;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.metrics.ParsedAvg;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.DEVICE_MODEL_HIS_NOT_EXISTS;

/**
 * 设备历史数据关联 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
@Slf4j
public class DeviceModelHisServiceImpl implements DeviceModelHisService {

    private final DeviceModelHisMapper deviceModelHisMapper;
    private final SecurityApi securityApi;
    private final DeviceMapper deviceMapper;
    private final DeviceRunTimeMapper deviceRunTimeMapper;
    private final DeviceRunLogsService deviceRunLogsService;
    private final PropertyDocumentMapper propertyDocumentMapper;

    @SuppressWarnings("ALL")
    public DeviceModelHisServiceImpl(DeviceModelHisMapper deviceModelHisMapper, SecurityApi securityApi,
                                     DeviceMapper deviceMapper, DeviceRunTimeMapper deviceRunTimeMapper,
                                     DeviceRunLogsService deviceRunLogsService, PropertyDocumentMapper propertyDocumentMapper) {
        this.deviceModelHisMapper = deviceModelHisMapper;
        this.securityApi = securityApi;
        this.deviceMapper = deviceMapper;
        this.deviceRunTimeMapper = deviceRunTimeMapper;
        this.deviceRunLogsService = deviceRunLogsService;
        this.propertyDocumentMapper = propertyDocumentMapper;
    }

    @Override
    public Long createDeviceModelHis(DeviceModelHisCreateReqVO createReqVO) {
        // 插入
        DeviceModelHisDO deviceModelHis = DeviceModelHisConvert.INSTANCE.convert(createReqVO);
        deviceModelHisMapper.insert(deviceModelHis);
        // 返回
        return deviceModelHis.getId();
    }

    @Override
    public void updateDeviceModelHis(DeviceModelHisUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceModelHisExists(updateReqVO.getId());
        // 更新
        DeviceModelHisDO updateObj = DeviceModelHisConvert.INSTANCE.convert(updateReqVO);
        deviceModelHisMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceModelHis(Long id) {
        // 校验存在
        validateDeviceModelHisExists(id);
        // 删除
        deviceModelHisMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceModelHisDO validateDeviceModelHisExists(Long id) {
        DeviceModelHisDO result = deviceModelHisMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_MODEL_HIS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceModelHis(Set<Long> ids) {
        // 校验存在
        validateDeviceModelHisExists(ids);
        // 删除
        deviceModelHisMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceModelHisDO> validateDeviceModelHisExists(Set<Long> ids) {
        List<DeviceModelHisDO> resultList = deviceModelHisMapper
                .selectList(DeviceModelHisDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(DeviceModelHisDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    DEVICE_MODEL_HIS_NOT_EXISTS.getCode(),
                    DEVICE_MODEL_HIS_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceModelHisDO getDeviceModelHis(Long id) {
        return deviceModelHisMapper.selectById(id);
    }

    @Override
    public List<DeviceModelHisDO> getDeviceModelHisList(Collection<Long> ids) {
        return deviceModelHisMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceModelHisDO> getDeviceModelHisPage(DeviceModelHisPageReqVO pageReqVO) {
        return deviceModelHisMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeviceModelHisDO> getDeviceModelHisList(DeviceModelHisExportReqVO exportReqVO) {
        return deviceModelHisMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceModelHisDO> getAllDeviceModelHisList() {
        return deviceModelHisMapper.selectList(new DeviceModelHisExportReqVO());
    }

    @Override
    public DeviceModelHisStatisticRespVO deviceRunStatistics(String deviceCode) {
        DeviceModelHisStatisticRespVO vo = new DeviceModelHisStatisticRespVO();
        //今日开始时间
        Date startTime = DateUtil.beginOfDay(new Date());
        //今日结束时间
        Date endTime = DateUtil.endOfDay(new Date());
        //昨日开始时间
        Date yesterdayStartTime = DateUtil.offsetDay(startTime, -1);
        //昨日结束时间
        Date yesterdayEndTime = DateUtil.offsetDay(endTime, -1);

        // 今日统计在线/运行时长
        int runDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), startTime, endTime);
        BigDecimal todayRunDate = BigDecimal.valueOf(runDate);
        vo.setRunDate(Math.min(runDate, 1440));
        // 昨日统计在线/运行时长
        int runYesterDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), yesterdayStartTime, yesterdayEndTime);
        BigDecimal yesterdayRunDate = BigDecimal.valueOf(runYesterDate);
        vo.setRunYesterDate(Math.min(runYesterDate, 1440));
        // 运行时长日环比
        vo.setRunDateCompare(yesterdayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayRunDate.subtract(yesterdayRunDate)).divide(yesterdayRunDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        // 今天工作时间
        int workDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), startTime, endTime);
        BigDecimal todayWorkDate = BigDecimal.valueOf(workDate);
        vo.setWorkDate(workDate);
        // 昨天工作时间
        int yesterWorkDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), yesterdayStartTime, yesterdayEndTime);
        BigDecimal yesterdayWorkDate = BigDecimal.valueOf(yesterWorkDate);
        vo.setWorkYesterDate(yesterWorkDate);
        // 运行时长日环比
        vo.setWorkDateCompare(yesterdayWorkDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayWorkDate.subtract(yesterdayWorkDate)).divide(yesterdayWorkDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        // 今天故障时间
        int faultDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), startTime, endTime);
        BigDecimal todayFaultDate = BigDecimal.valueOf(faultDate);
        vo.setFaultDate(faultDate);
        // 昨天故障时间
        int yesterFaultDate = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), yesterdayStartTime, yesterdayEndTime);
        BigDecimal yesterdayFaultDate = BigDecimal.valueOf(yesterFaultDate);
        vo.setFaultYesterDate(yesterFaultDate);
        // 故障时长日环比
        vo.setFaultDateCompare(yesterdayFaultDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayFaultDate.subtract(yesterdayFaultDate)).divide(yesterdayFaultDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        // 今日稼动率
        vo.setUtilizationRateDate(todayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : todayWorkDate.divide(todayRunDate, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        // 昨日稼动率
        vo.setUtilizationRateYesterDate(yesterdayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : yesterdayWorkDate.divide(yesterdayRunDate, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        // 稼动率日环比
        vo.setUtilizationRateDateCompare(vo.getUtilizationRateYesterDate().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((vo.getUtilizationRateDate().subtract(vo.getUtilizationRateYesterDate())).divide(vo.getUtilizationRateYesterDate(), 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        // 今日故障率
        vo.setFailureRateDate(todayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : todayFaultDate.divide(todayRunDate, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        // 昨日故障率
        vo.setFailureRateYesterDate(yesterdayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : yesterdayFaultDate.divide(yesterdayRunDate, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        // 故障率日环比
        vo.setFailureRateDateCompare(vo.getFailureRateYesterDate().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((vo.getFailureRateDate().subtract(vo.getFailureRateYesterDate())).divide(vo.getFailureRateYesterDate(), 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));

        return vo;
    }

    @Override
    public List<DeviceRunStatusRespVO> deviceRunStatus(String deviceCode, String type) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            throw new IllegalArgumentException("非法统计类型");
        }
        Date startTime;
        Date endTime;
        Date thisDate = new Date();
        List<DeviceRunStatusRespVO> countTimeList = new ArrayList<>();
        switch (countType) {
            case WEEK:
                startTime = DateUtil.beginOfWeek(new Date());
                endTime = DateUtil.endOfWeek(new Date());
                Date weekTime = startTime;
                do {
                    // 这天的最后
                    Date endDay = DateUtil.endOfDay(weekTime);
                    DeviceRunStatusRespVO vo = new DeviceRunStatusRespVO();
                    vo.setTime(DateUtil.format(weekTime, "yyyy-MM-dd"));
                    // 未来时间置为空
                    if(thisDate.compareTo(weekTime) >= 0 && thisDate.compareTo(endDay) <= 0){
                        endDay = thisDate;
                    }else if (thisDate.compareTo(weekTime) <= 0){
                        countTimeList.add(handleFuture(vo));
                        //加一天
                        weekTime = DateUtil.offsetDay(weekTime, 1);
                        continue;
                    }

                    // 统计在线/运行时长
                    int onlineListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), weekTime, endDay);
                    vo.setOnlineTime(onlineListSize);

                    // 离线时长 = 1440 - 在线
                    vo.setOfflineTime(Math.max(((int) DateUtil.between(weekTime, endDay, DateUnit.MINUTE) - vo.getOnlineTime() + 1), 0));

                    // 统计工作时长
                    int runningListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), weekTime, endDay);
                    vo.setRunTime(runningListSize);

                    // 统计故障时长
                    int faultListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), weekTime, endDay);
                    vo.setFaultTime(faultListSize);

                    // 待机时长= 在线时长 - 工作时长
                    vo.setStandbyTime(Math.max((vo.getOnlineTime() - vo.getRunTime()), 0));

                    countTimeList.add(vo);

                    //加一天
                    weekTime = DateUtil.offsetDay(weekTime, 1);
                } while (weekTime.compareTo(endTime) <= 0);
                break;
            case MONTH:
                startTime = DateUtil.beginOfMonth(new Date());
                endTime = DateUtil.endOfMonth(new Date());
                Date monthTime = startTime;
                do {
                    // 这天的最后
                    Date endDay = DateUtil.endOfDay(monthTime);
                    DeviceRunStatusRespVO vo = new DeviceRunStatusRespVO();
                    vo.setTime(DateUtil.format(monthTime, "yyyy-MM-dd"));
                    // 未来时间置为空
                    if(thisDate.compareTo(monthTime) >= 0 && thisDate.compareTo(endDay) <= 0){
                        endDay = thisDate;
                    }else if (thisDate.compareTo(monthTime) <= 0){
                        countTimeList.add(handleFuture(vo));
                        //加一天
                        monthTime = DateUtil.offsetDay(monthTime, 1);
                        continue;
                    }

                    // 统计在线/运行时长
                    int onlineListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), monthTime, endDay);
                    vo.setOnlineTime(onlineListSize);

                    // 离线时长 = 1440 - 在线
                    vo.setOfflineTime(Math.max(((int) DateUtil.between(monthTime, endDay, DateUnit.MINUTE) - vo.getOnlineTime() + 1), 0));

                    // 统计工作时长
                    int runningListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), monthTime, endDay);
                    vo.setRunTime(runningListSize);

                    // 统计故障时长
                    int faultListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), monthTime, endDay);
                    vo.setFaultTime(faultListSize);

                    // 待机时长= 在线时长 - 工作时长
                    vo.setStandbyTime(Math.max((vo.getOnlineTime() - vo.getRunTime()), 0));

                    countTimeList.add(vo);

                    //加一天
                    monthTime = DateUtil.offsetDay(monthTime, 1);
                } while (monthTime.compareTo(endTime) <= 0);
                break;
            case YEAR:
                startTime = DateUtil.beginOfYear(new Date());
                endTime = DateUtil.endOfYear(new Date());
                Date yearTime = startTime;
                do {
                    // 这月的最后
                    Date endMonth = DateUtil.endOfMonth(yearTime);
                    DeviceRunStatusRespVO vo = new DeviceRunStatusRespVO();
                    vo.setTime(DateUtil.format(yearTime, "yyyy-MM"));
                    // 未来时间置为空
                    if(thisDate.compareTo(yearTime) >= 0 && thisDate.compareTo(endMonth) <= 0){
                        endMonth = thisDate;
                    }else if (thisDate.compareTo(yearTime) <= 0){
                        countTimeList.add(handleFuture(vo));
                        //加一个月
                        yearTime = DateUtil.offsetMonth(yearTime, 1);
                        continue;
                    }
                    // 统计在线/运行时长
                    int onlineListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), yearTime, endMonth);
                    vo.setOnlineTime(onlineListSize);

                    // 离线时长 = （1440 * 天数） - 在线
                    vo.setOfflineTime(Math.max(((int) DateUtil.between(yearTime, endMonth, DateUnit.MINUTE) - vo.getOnlineTime() + 1), 0));

                    // 统计工作时长
                    int runningListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), yearTime, endMonth);
                    vo.setRunTime(runningListSize);

                    // 统计故障时长
                    int faultListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), yearTime, endMonth);
                    vo.setFaultTime(faultListSize);

                    // 待机时长= 在线时长 - 工作时长
                    vo.setStandbyTime(Math.max((vo.getOnlineTime() - vo.getRunTime()), 0));

                    countTimeList.add(vo);

                    //加一个月
                    yearTime = DateUtil.offsetMonth(yearTime, 1);
                } while (yearTime.compareTo(endTime) <= 0);
                break;
            case DAY:
                startTime = DateUtil.beginOfDay(new Date());
                endTime = DateUtil.endOfDay(new Date());
                Date dayTime = startTime;
                do {
                    // 这个小时的最后
                    Date endHour = DateUtil.endOfHour(dayTime);
                    DeviceRunStatusRespVO vo = new DeviceRunStatusRespVO();
                    vo.setTime(DateUtil.format(dayTime, "HH:mm:ss"));
                    // 未来时间置为空
                    if(thisDate.compareTo(dayTime) >= 0 && thisDate.compareTo(endHour) <= 0){
                        endHour = thisDate;
                    }else if (thisDate.compareTo(dayTime) <= 0){
                        countTimeList.add(handleFuture(vo));
                        //加一个小时
                        dayTime = DateUtil.offsetHour(dayTime, 1);
                        continue;
                    }

                    // 统计在线/运行时长
                    int onlineListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.online.name(), dayTime, endHour);
                    vo.setOnlineTime(onlineListSize);

                    // 离线时长 = 60 - 在线
                    vo.setOfflineTime(Math.max(((int) DateUtil.between(dayTime, endHour, DateUnit.MINUTE) - vo.getOnlineTime() + 1), 0));

                    // 统计工作时长
                    int runningListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.running.name(), dayTime, endHour);
                    vo.setRunTime(runningListSize);

                    // 统计故障时长
                    int faultListSize = this.countRunStateList(deviceCode, DeviceRunTimeTypeEnum.fault.name(), dayTime, endHour);
                    vo.setFaultTime(faultListSize);

                    // 待机时长= 在线时长 - 工作时长
                    vo.setStandbyTime(Math.max((vo.getOnlineTime() - vo.getRunTime()), 0));

                    countTimeList.add(vo);

                    //加一个小时
                    dayTime = DateUtil.offsetHour(dayTime, 1);
                } while (dayTime.compareTo(endTime) <= 0);
                break;
            default:
                break;
        }
        return countTimeList;
    }

    /**
     * 处理未来时间的数据
     *
     * @param vo 待处理数据
     * @return 处理后数据
     */
    private DeviceRunStatusRespVO handleFuture(DeviceRunStatusRespVO vo) {
        vo.setOnlineTime(0);
        vo.setRunTime(0);
        vo.setFaultTime(0);
        vo.setStandbyTime(0);
        vo.setOfflineTime(0);
        return vo;
    }

    /**
     * 获取时长列表个数
     *
     * @param deviceCode 设备编号
     * @param type       统计类型
     * @param stateTime  开始时间
     * @param endTime    结束时间
     */
    @SuppressWarnings("ALL")
    private int countRunStateList(String deviceCode, String type, Date stateTime, Date endTime) {
        return deviceRunTimeMapper.selectList(new LambdaQueryWrapper<DeviceRunTimeDO>()
                        .eq(DeviceRunTimeDO::getDeviceCode, deviceCode).eq(DeviceRunTimeDO::getType, type)
                        .between(DeviceRunTimeDO::getRunTime, stateTime, endTime)
                        .groupBy(DeviceRunTimeDO::getYear, DeviceRunTimeDO::getMonth, DeviceRunTimeDO::getDay,
                                DeviceRunTimeDO::getHour, DeviceRunTimeDO::getMinute))
                .size();
    }

    @Override
    public List<DeviceModelHisDeviceRespVO> deviceRunTrend(String deviceCode, String date, String modelType) {
        List<DeviceModelHisDeviceRespVO> resultList = Lists.newArrayList();
        //日期处理
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime startTime = LocalDateTime.of(LocalDate.parse(date, dateTimeFormatter), LocalTime.MIN);
        //2.获取结束时间endTime
        LocalDateTime endTime = LocalDateTime.of(LocalDate.parse(date, dateTimeFormatter), LocalTime.MAX);
        Duration duration = Duration.between(startTime, endTime);
        int durationHours = (int) duration.toHours() + 1;
        //获取设备产品id
        DeviceDO deviceDO = deviceMapper.selectOne(DeviceDO::getDeviceCode, deviceCode);
        if (ObjectUtil.isEmpty(deviceDO)){
            //使用日期包装成一个空对象
            log.info("非法设备编码，{}",deviceCode);
            resultList = IntStream.range(0, durationHours)
                    .mapToObj(interval -> DeviceModelHisDeviceRespVO.of()
                            .setDimension(DateUtil.format(startTime.plusHours(interval),"yyyy-MM-dd HH:mm:ss")))
                    .collect(Collectors.toList());
            return resultList;
        }
        //拼装index
        String index = PropertyDocumentMapper.getAndFormatIndexNameAlias.get(deviceDO.getProductId());
        // 索引存在检测
        if (!propertyDocumentMapper.existsIndex(index)) {
            return resultList;
        }
        resultList = IntStream.range(0, durationHours)
                .mapToObj(interval -> {
                    BigDecimal value = BigDecimal.ZERO;
                    LocalDateTime firstTime = startTime.plusHours(interval);
                    LocalDateTime lastTime = firstTime.plusHours(1);
                    if (StrUtil.isNotEmpty(index)){
                        //索引不为空
                        SearchResponse search = propertyDocumentMapper.search(new LambdaEsQueryWrapper<PropertyDocument>()
                                .indexName(index)
                                .eq(PropertyDocument::getDeviceId, deviceDO.getId())
                                .eq(PropertyDocument::getProperty, modelType)
                                .between(PropertyDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(firstTime), LocalDateTimeUtils.getTimestamp(lastTime))
                                .avg(PropertyDocument::getNumberValue));
                        double possibleValue = ((ParsedAvg) search.getAggregations().get("numberValueAvg")).getValue();
                        if(Double.isFinite(possibleValue)){
                            //如果当前时间返回没有数据 则possibleValue为无穷数
                            value = BigDecimal.valueOf(possibleValue).setScale(2,RoundingMode.HALF_UP);
                        }
                    }
                    return DeviceModelHisDeviceRespVO.of()
                            .setDimension(DateUtil.format(firstTime, "yyyy-MM-dd HH:mm:ss"))
                            .setValue(value);
                })
                .collect(Collectors.toList());
        return resultList;
    }

    @Override
    public List<DeviceModelHisDeviceRespVO> deviceRunTrendByDate(String deviceCode, String startTime, String endTime, String modelType) {
        List<DeviceModelHisDeviceRespVO> resultList = new ArrayList<>();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


        LocalDateTime start = LocalDateTime.parse(startTime, dateTimeFormatter);
        //2.获取结束时间endTime
        LocalDateTime end = LocalDateTime.parse(endTime, dateTimeFormatter);
        Duration duration = Duration.between(start, end); // 获取两个时间点之间的持续时间
        int i = (int) duration.toHours();
        for (int j = 0; j < i + 1; j++) {


            LocalDateTime firstTime = start.plusHours(j);
            LocalDateTime lastTime = firstTime.plusHours(1);
            DeviceModelHisDeviceRespVO maintenanceDeviceVO = deviceModelHisMapper.statisticsDeviceByDateCount(firstTime, lastTime, deviceCode, modelType);
            maintenanceDeviceVO.setValue(maintenanceDeviceVO.getValue().setScale(2,RoundingMode.HALF_UP));
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new DeviceModelHisDeviceRespVO(DateUtil.parse(firstTime.toString()).toDateStr(), BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
            }
            resultList.add(maintenanceDeviceVO);
        }
        return resultList;
    }

    @Override
    public List<LatestWeatherStation> insertWeatherDataJob(boolean insert) {
        DeviceExportReqVO reqVO = new DeviceExportReqVO();
        reqVO.setProductCodes(DeviceWeatherEnum.SWQXZ.getValue());
        List<DeviceDO> deviceDOList = deviceMapper.selectListSql(reqVO);
        List<LatestWeatherStation> stationList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        if (deviceDOList != null && deviceDOList.size() > 0) {
            deviceDOList.stream().forEach(e -> {
                LatestWeatherStation latestWeatherStation = new LatestWeatherStation();
                latestWeatherStation.setDeviceCode(e.getDeviceCode());
                latestWeatherStation.setCreateTime(LocalDateTime.now().withSecond(0));
                TemplateParamDTO deviceMe = new TemplateParamDTO();
                if (StringUtils.isNotBlank(e.getDeriveMetadata())) {
                    deviceMe = JSON.parseObject(JSON.parse(e.getDeriveMetadata()).toString(), TemplateParamDTO.class);
                    if (deviceMe != null && deviceMe.getProperty().size() > 0) {
                        deviceMe.getProperty().stream().forEach(d -> {
                            DeviceWeatherEnum sexEnumByCode = DeviceWeatherEnum.getSexEnumByCode(d.getPropertyCode());
                            if (ObjectUtil.isNotEmpty(sexEnumByCode)) {
                                switch (sexEnumByCode) {
                                    case H:
                                        latestWeatherStation.setHumidity(d.getDefaultValue());
                                        break;
                                    case T:
                                        latestWeatherStation.setTemperature(d.getDefaultValue());
                                        break;
                                    case PM10:
                                        latestWeatherStation.setPm10(d.getDefaultValue());
                                        break;
                                    case PM25:
                                        latestWeatherStation.setPm25(d.getDefaultValue());
                                        break;
                                    case WS:
                                        latestWeatherStation.setWindSpeed(d.getDefaultValue());
                                        break;
                                    case WL:
                                        latestWeatherStation.setWindMonitor(d.getDefaultValue());
                                        break;
                                    case WD:
                                        latestWeatherStation.setWindControl(d.getDefaultValue());
                                        break;
                                    case WA:
                                        latestWeatherStation.setWindDirection(d.getDefaultValue());
                                        break;
                                    case RZ:
                                        latestWeatherStation.setSunlightHours(d.getDefaultValue());
                                        break;
                                    case GZD:
                                        latestWeatherStation.setIllumination(d.getDefaultValue());
                                        break;
                                    case UV:
                                        latestWeatherStation.setUvIntensity(d.getDefaultValue());
                                        break;
                                    case GFS:
                                        latestWeatherStation.setSunshine(d.getDefaultValue());
                                        break;
                                    case LJRF:
                                        latestWeatherStation.setRainfallTotal(d.getDefaultValue());
                                        break;
                                    case DQRF:
                                        latestWeatherStation.setRainfallCurrent(d.getDefaultValue());
                                        break;
                                    case RF:
                                        latestWeatherStation.setRainFall(d.getDefaultValue());
                                        break;
                                    case ZRRF:
                                        latestWeatherStation.setRainfallDaily(d.getDefaultValue());
                                        break;

                                    default:
                                        break;
                                }
                            }

                        });
                    }
                    stationList.add(latestWeatherStation);
                }
            });
        }
        if (insert) {
            Boolean data = securityApi.insertWeatherStation(stationList).getData();
        }
        return stationList;
    }

    @Override
    public void createModelHis(DeviceMessage message) {

        if (StringUtils.isNotBlank(message.getDeviceCode())) {
            DeviceDO deviceDO = deviceMapper.selectOne(Wrappers.<DeviceDO>lambdaQuery().eq(DeviceDO::getDeviceCode, message.getDeviceCode()));
            // 插入
            Long fileId = (long) Math.abs(UUID.randomUUID().hashCode());
            DeviceModelHisDO deviceModelHis = JSON.parseObject(message.getPayload(), DeviceModelHisDO.class);
            deviceModelHis.setEventId(message.getMessageId());
            deviceModelHis.setId(fileId);
            deviceModelHis.setDeviceName(deviceDO.getDeviceName());
            deviceModelHis.setDeviceCode(deviceDO.getDeviceCode());
            deviceModelHis.setDriveIdentify(message.getTypeCode());

            // TODO 注释后续删除，不在将历史数据落库Mysql
//            deviceModelHisMapper.insert(deviceModelHis);
            //处理设备时长日志
            String modelKey = DeviceRunLogsEnum.OFFLINE.getModelKey();
            if (modelKey.equals(deviceModelHis.getAttr())||modelKey.toLowerCase().equals(deviceModelHis.getAttr())){
                deviceRunLogsService.createDeviceRunLogs(deviceModelHis,deviceDO.getId());
            }
        }

    }

}


