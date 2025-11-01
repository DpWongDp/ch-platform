package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateIosUtils;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessCountReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessStatisticsReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTrendRespVO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessProductTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.BO.PersonnelAccessHistogramReqBO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.Histogram;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.TENANT_NOT_EXISTS;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行Service 实现类
 * @date 2024/11/7
 */
@Service
@Slf4j
public class PersonnelAccessServiceImpl implements PersonnelAccessService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Resource
    private TenantApi tenantApi;


    private static final Map<DateIntervalEnum, DateHistogramInterval> INTERVAL_TO_HISTOGRAM_MAP = new HashMap<>();
    static {
        // 初始化Map
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.HOUR, DateHistogramInterval.HOUR);
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.DAY, DateHistogramInterval.DAY);
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.WEEK, DateHistogramInterval.WEEK);
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.MONTH, DateHistogramInterval.MONTH);
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.QUARTER, DateHistogramInterval.WEEK);
        INTERVAL_TO_HISTOGRAM_MAP.put(DateIntervalEnum.YEAR, DateHistogramInterval.YEAR);
    }

    @Override
    public PageResult<PersonnelAccessRespVO> getRecordPage(PersonnelAccessPageReqVO reqVO) {
        //在es里面查人员通行记录
        PageResult<PersonnelAccessRespVO> pageResult = new PageResult<>();
        List<PersonnelAccessRespVO> personnelAccessRespList = new ArrayList<>();
        //校验空
        if (ObjectUtil.isNull(reqVO)){
            log.error("[分页查询人员通行记录]-非法入参，不处理！");
            pageResult.setList(personnelAccessRespList);
            pageResult.setTotal((long) 0);
            return pageResult;
        }
        //获取索引（使用alias）
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        Boolean exist = personnelAccessRecordMapper.existsIndex(indexName);
        if (!exist) {
            log.error("[分页查询人员通行记录]-ES异常！索引失效,[{}]", indexName);
            pageResult.setList(personnelAccessRespList);
            pageResult.setTotal((long) 0);
            return pageResult;
        }
        //非空字段校验
        EsPageInfo<PersonnelAccessRecordDocument> personnelAccessEsPageInfo;
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        wrapper.indexName(indexName);
        Optional.ofNullable(TenantContextHolder.getTenantId())
                .ifPresent(tid -> wrapper.eq(PersonnelAccessRecordDocument::getTenantId, tid));
        Optional.ofNullable(reqVO.getId())
                .filter(StrUtil::isNotBlank)
                .ifPresent(id -> wrapper.eq(PersonnelAccessRecordDocument::getLogId,id));
        Optional.ofNullable(reqVO.getPersonnelName())
                .filter(StrUtil::isNotBlank)
                .ifPresent(name -> wrapper.like(PersonnelAccessRecordDocument::getPersonnelName,name));
        Optional.ofNullable(reqVO.getPersonnelType())
                .ifPresent(personnelType -> wrapper.eq(PersonnelAccessRecordDocument::getPersonnelType,personnelType));
        Optional.ofNullable(reqVO.getOrganizationName())
                .filter(StrUtil::isNotBlank)
                .ifPresent(organization -> wrapper.like(PersonnelAccessRecordDocument::getOrganizationName,organization));
        Optional.ofNullable(reqVO.getDeviceName())
                .filter(StrUtil::isNotBlank)
                .ifPresent(deviceName -> wrapper.like(PersonnelAccessRecordDocument::getDeviceName,deviceName));
        Optional.ofNullable(reqVO.getDeviceId())
                .filter(StrUtil::isNotBlank)
                .ifPresent(deviceId -> wrapper.eq(PersonnelAccessRecordDocument::getDeviceId, deviceId));

        if (ArrayUtil.isNotEmpty(reqVO.getAccessTime())){
            LocalDateTime[] accessTime = reqVO.getAccessTime();
            if (ObjectUtil.isNotNull(accessTime[0]) && ObjectUtil.isNotNull(accessTime[1])){
                wrapper.between(
                        PersonnelAccessRecordDocument::getAccessTime,
                        LocalDateTimeUtils.getTimestamp(accessTime[0]),
                        LocalDateTimeUtils.getTimestamp(accessTime[1]));
            }
        }
        Optional.ofNullable(reqVO.getAccessLocation())
                .filter(StrUtil::isNotBlank)
                .ifPresent(location -> wrapper.like(PersonnelAccessRecordDocument::getAccessLocation,location));
        // 修改accessType查询条件部分
        Optional.ofNullable(reqVO.getAccessType())
                .ifPresent(accessType -> {
                    wrapper.and(w -> {
                        if (accessType == 1) {
                            // 查询进入：accessType=1 OR (accessType=3 AND deviceName包含"进")
                            w.eq(PersonnelAccessRecordDocument::getAccessType, 1)
                                    .or()
                                    .and(innerW -> innerW.eq(PersonnelAccessRecordDocument::getAccessType, 3)
                                            .and(deviceW -> deviceW.like(PersonnelAccessRecordDocument::getDeviceName, "进")));
                        } else if (accessType == 0) {
                            // 查询离开：accessType=0 OR (accessType=3 AND deviceName包含"出")
                            w.eq(PersonnelAccessRecordDocument::getAccessType, 0)
                                    .or()
                                    .and(innerW -> innerW.eq(PersonnelAccessRecordDocument::getAccessType, 3)
                                            .and(deviceW -> deviceW.like(PersonnelAccessRecordDocument::getDeviceName, "出")));
                        } else {
                            // 其他类型直接查询
                            w.eq(PersonnelAccessRecordDocument::getAccessType, accessType);
                        }
                    });
                });
        wrapper.orderByDesc(PersonnelAccessRecordDocument::getAccessTime);
        //分页查询 pageQuery
        personnelAccessEsPageInfo = personnelAccessRecordMapper.pageQuery(wrapper, reqVO.getPageNo(), reqVO.getPageSize());
        if (ObjectUtil.isNull(personnelAccessEsPageInfo) || ObjectUtil.isNull(personnelAccessEsPageInfo.getList())){
            log.error("[分页查询人员通行记录]-es查询结果为空！");
            pageResult.setList(personnelAccessRespList);
            pageResult.setTotal((long) 0);
            return pageResult;
        }
        List<PersonnelAccessRecordDocument> list = personnelAccessEsPageInfo.getList();
        long total = personnelAccessEsPageInfo.getTotal();
        //结果对象包装
        List<PersonnelAccessRespVO> result = list.stream()
                .map(document -> {
                    PersonnelAccessRespVO respVO = BeanUtil.toBean(document, PersonnelAccessRespVO.class);
                    if (document.getAccessType() == 3 && document.getDeviceName().contains("进")){
                        respVO.setAccessType(1);
                    } else if (document.getAccessType() == 3 && document.getDeviceName().contains("出")){
                        respVO.setAccessType(0);
                    }
                    respVO.setId(document.getLogId());
                    return respVO;
                })
                .collect(Collectors.toList());
        pageResult.setList(result);
        pageResult.setTotal(total);
        return pageResult;
    }

    @Override
    public PersonnelAccessCountRespVO countTodayTotal(String categoryCode, String enterDeviceIds, String exitDeviceIds) {
        // 统计所有出入设备id
        List<String> deviceIdList = null;
        List<String> enterDeviceIdList;
        List<String> exitDeviceIdList;
        if(StrUtil.isNotBlank(enterDeviceIds) && StrUtil.isNotBlank(exitDeviceIds)){
            enterDeviceIdList = Arrays.asList(enterDeviceIds.split(","));
            exitDeviceIdList = Arrays.asList(exitDeviceIds.split(","));

            deviceIdList = new ArrayList<>();
            deviceIdList.addAll(enterDeviceIdList);
            deviceIdList.addAll(exitDeviceIdList);
        } else {
            enterDeviceIdList = null;
            exitDeviceIdList = null;
        }

        //处理起止时间(当天)
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTimeUtil.beginOfDay(endTime);
        //统计今天内的全部记录
        
        List<PersonnelAccessRespVO> list = getListByTime(startTime, endTime,categoryCode, deviceIdList);
        //根据进出园type进行过滤
        //出园
        List<PersonnelAccessRespVO> exitList;
        //进园
        List<PersonnelAccessRespVO> enterList;
        if(StrUtil.isNotBlank(enterDeviceIds) && StrUtil.isNotBlank(exitDeviceIds)){
            // 如果存在入园出园设备id，则所有状态以设备为准
            exitList = list.stream()
                    .filter(record -> existDevice(record.getDeviceId(), exitDeviceIdList))
                    .toList();

            enterList = list.stream()
                    .filter(record -> existDevice(record.getDeviceId(), enterDeviceIdList))
                    .toList();
        }else {
            // 否则根据accessType和deviceName辅助判断
            exitList = list.stream()
                    .filter(record -> {
                        if (PersonnelAccessTypeEnum.EXIT.getCode().equals(record.getAccessType())) {
                            return true;
                        }
                        // accessType=3时，且deviceName包含“出”，归为出园
                        return record.getAccessType() == 3 && record.getDeviceName() != null && record.getDeviceName().contains("出");
                    })
                    .toList();

            enterList = list.stream()
                    .filter(record -> {
                        if (PersonnelAccessTypeEnum.ENTER.getCode().equals(record.getAccessType())) {
                            return true;
                        }
                        // accessType=3时，且deviceName包含“进”，归为进园
                        return record.getAccessType() == 3 && record.getDeviceName() != null && record.getDeviceName().contains("进");
                    })
                    .toList();
        }

        // 统计去重后的进出人数
        Set<String> exitPersonIds = exitList.stream()
                .map(PersonnelAccessRespVO::getPersonnelName)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        int exitCount = exitPersonIds.size();

        Set<String> enterPersonIds = enterList.stream()
                .map(PersonnelAccessRespVO::getPersonnelName)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        int enterCount = enterPersonIds.size();

        int totalCount = exitCount + enterCount;

        return PersonnelAccessCountRespVO.builder()
                .exit(exitCount)
                .enter(enterCount)
                .total(totalCount)
                .build();
    }


    /**
     * 设备id列表是否存在这个设备id
     * @param deviceId 设备id
     * @param deviceIdList 设备列表
     * @return 结果
     */
    private Boolean existDevice(String deviceId, List<String> deviceIdList) {
        if(StrUtil.isBlank(deviceId)){
            return false;
        }
        for (String item : deviceIdList) {
            if(deviceId.equals(item)){
                return true;
            }
        }
        return false;
    }

    /**
     * 根据起止时间统计人员通行记录集合
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param deviceIds 出入设备Ids
     * 如果没有出入设备其中一个没有则直接返回全部
     * @return 人员通行记录集合
     */
    private List<PersonnelAccessRespVO> getListByTime(LocalDateTime startTime,LocalDateTime endTime,String categoryCode,
                                                      List<String> deviceIds){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception(TENANT_NOT_EXISTS);
        }
        List<String> deviceIdList;
        List<PersonnelAccessRespVO> respList = new ArrayList<>();
        // 如果有指定设备则优先查指定设备，没有则查询产品分类设备
        if(CollUtil.isNotEmpty(deviceIds)){
            deviceIdList = deviceIds;
        }else {
            CommonResult<List<DeviceRespDTO>> deviceListResult = deviceApi.getMultiDeviceList(categoryCode);
            if (ObjectUtil.isNull(deviceListResult) || CollUtil.isEmpty(deviceListResult.getCheckedData())){
                log.error("[根据起止时间统计人员通行记录集合]-当前租户无有效设备，不处理！");
                return respList;
            }
            List<DeviceRespDTO> deviceList = deviceListResult.getCheckedData();
            deviceIdList = deviceList.stream()
                    .map(DeviceRespDTO::getId)
                    .collect(Collectors.toList());
        }

        //获取索引（使用alias）
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        Boolean exist = personnelAccessRecordMapper.existsIndex(indexName);
        if (!exist) {
            log.error("[根据起止时间统计人员通行记录集合]-ES异常！索引失效,[{}]", indexName);
            return respList;
        }
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        wrapper.indexName(indexName);
        if(CollUtil.isNotEmpty(deviceIdList)){
            wrapper.in(PersonnelAccessRecordDocument::getDeviceId,deviceIdList);
        }
        Optional.ofNullable(startTime)
                .flatMap(start ->
                        Optional.ofNullable(endTime)
                                .map(end -> {
                                    wrapper.between(
                                            PersonnelAccessRecordDocument::getAccessTime,
                                            LocalDateTimeUtils.getTimestamp(start),
                                            LocalDateTimeUtils.getTimestamp(end));
                                    return null;
                                })
                );
        List<PersonnelAccessRecordDocument> recordList = personnelAccessRecordMapper.selectList(wrapper);
        if (CollUtil.isEmpty(recordList)){
            log.error("[分页查询人员通行记录]-es查询结果为空！");
            return respList;
        }
        return recordList.stream()
                .map(document -> BeanUtil.toBean(document, PersonnelAccessRespVO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonnelAccessTrendRespVO> countDayTrend(String categoryCode, String enterDeviceIds, String exitDeviceIds) {
        // 时间处理
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime temporary = endTime.minusHours(23);
        LocalDateTime startTime = temporary.toLocalDate().atTime(temporary.getHour(), 0, 0);
        List<LocalDateTime> timeList = DateIosUtils.generateHourlyTimes(startTime, endTime);
        List<PersonnelAccessTrendRespVO> resultList = timeList.stream().map(
                time -> PersonnelAccessTrendRespVO.of(
                        time.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_HOUR_MINUTE))
                )
        ).collect(Collectors.toList());

        // 构建设备ID列表
        List<String> enterDeviceIdList = null;
        List<String> exitDeviceIdList = null;
        if (StrUtil.isNotBlank(enterDeviceIds) && StrUtil.isNotBlank(exitDeviceIds)) {
            enterDeviceIdList = Arrays.asList(enterDeviceIds.split(","));
            exitDeviceIdList = Arrays.asList(exitDeviceIds.split(","));
        }

        // 查询accessType=ENTER的进园数
        PersonnelAccessHistogramReqBO enterReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .enterDeviceIdList(enterDeviceIdList)
                .accessType(PersonnelAccessTypeEnum.ENTER.getCode())
                .build();
        List<PersonnelAccessTrendRespVO> enterList = getHistogramDataList(enterReqBO);

        // 查询accessType=EXIT的出园数
        PersonnelAccessHistogramReqBO exitReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .exitDeviceIdList(exitDeviceIdList)
                .accessType(PersonnelAccessTypeEnum.EXIT.getCode())
                .build();
        List<PersonnelAccessTrendRespVO> exitList = getHistogramDataList(exitReqBO);

        // 查询accessType=3且deviceName包含“进”的进园数
        PersonnelAccessHistogramReqBO enterType3ReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .enterDeviceIdList(enterDeviceIdList)
                .accessType(3)
                .deviceNameKeyword("进") // 假设getHistogramDataList支持按deviceName模糊查询
                .build();
        List<PersonnelAccessTrendRespVO> enterType3List = getHistogramDataList(enterType3ReqBO);

        // 查询accessType=3且deviceName包含“出”的出园数
        PersonnelAccessHistogramReqBO exitType3ReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .exitDeviceIdList(exitDeviceIdList)
                .accessType(3)
                .deviceNameKeyword("出")
                .build();
        List<PersonnelAccessTrendRespVO> exitType3List = getHistogramDataList(exitType3ReqBO);

        // 合并accessType=ENTER和accessType=3进园数据
        mergeTrendData(resultList, enterList);
        mergeTrendData(resultList, enterType3List);

        // 合并accessType=EXIT和accessType=3出园数据
        mergeTrendData(resultList, exitList);
        mergeTrendData(resultList, exitType3List);

        return resultList;
    }

    /**
     * 合并趋势数据，将sourceList的total累加到resultList对应时间点
     */
    private void mergeTrendData(List<PersonnelAccessTrendRespVO> resultList, List<PersonnelAccessTrendRespVO> sourceList) {
        if (CollUtil.isEmpty(sourceList)) {
            return;
        }
        DateTimeFormatter sourceFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter targetFormatter = DateTimeFormatter.ofPattern("HH:mm");

        sourceList.forEach(source -> {
            // 解析source时间并格式化成HH:mm
            LocalDateTime sourceDateTime = LocalDateTime.parse(source.getTime(), sourceFormatter);
            String sourceTimeFormatted = sourceDateTime.format(targetFormatter);

            resultList.stream()
                    .filter(r -> sourceTimeFormatted.equals(r.getTime()))
                    .findFirst()
                    .ifPresent(r -> {
                        int currentEnter = r.getEnter() == null ? 0 : r.getEnter();
                        int currentExit = r.getExit() == null ? 0 : r.getExit();
                        if (source.getEnter() != null) {
                            r.setEnter(currentEnter + source.getEnter());
                        }
                        if (source.getExit() != null) {
                            r.setExit(currentExit + source.getExit());
                        }
                    });
        });
    }


    @Override
    public List<PersonnelAccessTrendRespVO> countYearTrend(String categoryCode, String enterDeviceIds) {
        //时间处理
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime temporary = endTime.minusMonths(11);
        LocalDateTime startTime = temporary.toLocalDate().atTime(0, 0, 0);
        List<LocalDateTime> timeList = DateIosUtils.generateMonthlyTimes(startTime, endTime);
        List<PersonnelAccessTrendRespVO> resultList = timeList.stream().map(
                time -> PersonnelAccessTrendRespVO.of(time.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH)))
        ).collect(Collectors.toList());
        //查询进园数
        PersonnelAccessHistogramReqBO enterParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.MONTH)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.ENTER.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        if(StrUtil.isNotBlank(enterDeviceIds)){
            enterParkReqBO.setEnterDeviceIdList(Arrays.asList(enterDeviceIds.split(",")));
        }

        List<PersonnelAccessTrendRespVO> enterParkList = getHistogramDataList(enterParkReqBO);
        if (CollUtil.isNotEmpty(enterParkList)){
            enterParkList.forEach(enter -> {
                LocalDateTime dateTime = LocalDateTime.parse(
                        enter.getTime(),
                        DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                );
                String time = dateTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH));
                resultList.stream()
                        .filter(result -> time.equals(result.getTime()))
                        .findFirst()
                        .ifPresent(result -> result.setEnter(enter.getTotal()));
            });
        }
        return resultList;
    }

    @Override
    public List<PersonnelAccessTrendRespVO> getHistogramDataList(PersonnelAccessHistogramReqBO reqBO) {
        if (ObjectUtil.isNull(reqBO) || ObjectUtil.isNull(reqBO.getInterval()) || ObjectUtil.isNull(reqBO.getStartTime())
                || ObjectUtil.isNull(reqBO.getEndTime()) || ObjectUtil.isNull(reqBO.getCategoryCode())){
            log.error("[获取日期直方图数据集合]-非法入参，不处理！");
            return new ArrayList<>();
        }
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception(TENANT_NOT_EXISTS);
        }
        List<String> deviceIdList = new ArrayList<>();
        // 如果有指定设备则优先查指定设备，没有则查询产品分类设备
        if(CollUtil.isNotEmpty(reqBO.getEnterDeviceIdList())){
            deviceIdList = reqBO.getEnterDeviceIdList();
        }
        if(CollUtil.isNotEmpty(reqBO.getExitDeviceIdList())){
            deviceIdList = reqBO.getExitDeviceIdList();
        }
        // 如果都为空则按产品分类查询
        if(CollUtil.isEmpty(reqBO.getEnterDeviceIdList()) && CollUtil.isEmpty(reqBO.getExitDeviceIdList())){
            CommonResult<List<DeviceRespDTO>> deviceListResult = deviceApi.getMultiDeviceList(reqBO.getCategoryCode());
            if (ObjectUtil.isNull(deviceListResult) || CollUtil.isEmpty(deviceListResult.getCheckedData())){
                log.error("[根据起止时间统计人员通行记录集合]-当前租户无有效设备，不处理！");
                return new ArrayList<>();
            }
            List<DeviceRespDTO> deviceList = deviceListResult.getCheckedData();
            deviceIdList = deviceList.stream()
                    .map(DeviceRespDTO::getId)
                    .collect(Collectors.toList());
        }

        //获取索引（使用alias）
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        Boolean exist = personnelAccessRecordMapper.existsIndex(indexName);
        if (!exist) {
            log.error("[根据起止时间统计人员通行记录集合]-ES异常！索引失效,[{}]", indexName);
            return new ArrayList<>();
        }
        LambdaEsQueryWrapper<PersonnelAccessRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        wrapper.indexName(indexName);
        wrapper.between(
                PersonnelAccessRecordDocument::getAccessTime,
                LocalDateTimeUtils.getTimestamp(reqBO.getStartTime()),
                LocalDateTimeUtils.getTimestamp(reqBO.getEndTime())
        );
        if(CollUtil.isNotEmpty(deviceIdList)){
            wrapper.in(PersonnelAccessRecordDocument::getDeviceId,deviceIdList);
            wrapper.eq(PersonnelAccessRecordDocument::getAccessType,reqBO.getAccessType());
        }
        if (StrUtil.isNotBlank(reqBO.getDeviceNameKeyword())) {
            wrapper.like(PersonnelAccessRecordDocument::getDeviceName, reqBO.getDeviceNameKeyword());
        }
        SearchSourceBuilder searchSourceBuilder = personnelAccessRecordMapper.getSearchSourceBuilder(wrapper);
        searchSourceBuilder.aggregation(
                AggregationBuilders.dateHistogram("dateHistogramAggregation")
                        .field(StrUtil.toUnderlineCase(FieldUtils.val(PersonnelAccessRecordDocument::getAccessTime)))
                        .calendarInterval(reqBO.getInterval())
                        .minDocCount(0)
                        .timeZone(ZoneId.of("Asia/Shanghai"))
                        .extendedBounds(
                                new LongBounds(
                                        LocalDateTimeUtils.getTimestamp(reqBO.getStartTime()),
                                        LocalDateTimeUtils.getTimestamp(reqBO.getEndTime())
                                )
                        )
        );
        wrapper.setSearchSourceBuilder(searchSourceBuilder);
        //执行查询
        List<PersonnelAccessTrendRespVO> resultList = new ArrayList<>();
        try {
            SearchResponse response = personnelAccessRecordMapper.search(wrapper);
            Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
            ParsedDateHistogram dateHistogramAggregation = (ParsedDateHistogram) aggregationMap.get("dateHistogramAggregation");

            if (ObjectUtil.isEmpty(dateHistogramAggregation)) {
                return new ArrayList<>();
            }

            Integer accessType = reqBO.getAccessType();
            String deviceNameKeyword = reqBO.getDeviceNameKeyword();

            for (Histogram.Bucket bucket : dateHistogramAggregation.getBuckets()) {
                String time = bucket.getKeyAsString();
                int docCount = (int) bucket.getDocCount();

                PersonnelAccessTrendRespVO respVO = PersonnelAccessTrendRespVO.builder()
                        .time(time)
                        .total(docCount)
                        .build();

                // 根据accessType设置enter或exit
                setEnterExitCount(respVO, accessType, deviceNameKeyword, docCount);
                resultList.add(respVO);
            }
        } catch (Exception e) {
            log.error("[根据起止时间统计人员通行记录集合]-ES聚合查询失败，异常信息为：{}", e.getMessage());
            return resultList;
        }
        return resultList;
    }

    @Override
    public List<PersonnelAccessTenantCountRespVO> countTotalByTenant(PersonnelAccessCountReqVO reqVO) {
        List<PersonnelAccessTenantCountRespVO> respList = new ArrayList<>();
        //数据预判断
        if (reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("日期入参错误！不处理！开始时间为：[{}],结束时间:[{}]",reqVO.getStartTime(),reqVO.getEndTime());
            return respList;
        }
        //1、根据集团租户查询园区租户信息
        Long tenantId = TenantContextHolder.getTenantId();
        if (ObjectUtil.isNull(tenantId)){
            log.error("当前集团租户不存在！不处理！");
            return respList;
        }
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(tenantId).getCheckedData();
        //2、遍历租户list查询->处理查询结果
        if (CollUtil.isEmpty(parkList)){
            log.error("当前集团下不存在有效园区！不处理！tenantId:[{}]",tenantId);
            return respList;
        }
        LocalDateTime startTime = reqVO.getStartTime();
        LocalDateTime endTime = reqVO.getEndTime();
        String categoryCode = reqVO.getCategoryCode();
        parkList.forEach(
                park -> {
                    //查询
                    //设置租户信息
                    TenantContextHolder.setTenantId(park.getId());
                    TenantContextHolder.setIgnore(false);
                    PersonnelAccessTenantCountRespVO respVO = PersonnelAccessTenantCountRespVO.of(park.getId(), park.getName());
                    List<PersonnelAccessRespVO> list = getListByTime(startTime, endTime, categoryCode, null);
                    if (CollUtil.isNotEmpty(list)){
                        //出园
                        List<PersonnelAccessRespVO> exitList = list.stream()
                                .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()) &&
                                        PersonnelAccessTypeEnum.EXIT.getCode().equals(record.getAccessType()))
                                .toList();
                        //进园
                        List<PersonnelAccessRespVO> enterList = list.stream()
                                .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()) &&
                                        PersonnelAccessTypeEnum.ENTER.getCode().equals(record.getAccessType()))
                                .toList();
                        //总进出园
                        List<PersonnelAccessRespVO> totalList = list.stream()
                                .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()))
                                .toList();
                        respVO.setExit(exitList.size());
                        respVO.setEnter(enterList.size());
                        respVO.setTotal(totalList.size());
                    }
                    respList.add(respVO);
                }
        );
        return respList;
    }

    @Override
    public PersonnelAccessTenantCountRespVO countTotalPark(PersonnelAccessCountReqVO reqVO) {
        //数据预判断
        if (reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("日期入参错误！不处理！开始时间为：[{}],结束时间:[{}]",reqVO.getStartTime(),reqVO.getEndTime());
            return null;
        }
        Long tenantId = TenantContextHolder.getTenantId();
        PersonnelAccessTenantCountRespVO respVO = PersonnelAccessTenantCountRespVO.of(tenantId, null);
        List<PersonnelAccessRespVO> list = getListByTime(reqVO.getStartTime(), reqVO.getEndTime(), reqVO.getCategoryCode(), null);
        if (CollUtil.isNotEmpty(list)){
            //出园
            List<PersonnelAccessRespVO> exitList = list.stream()
                    .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()) &&
                            PersonnelAccessTypeEnum.EXIT.getCode().equals(record.getAccessType()))
                    .toList();
            //进园
            List<PersonnelAccessRespVO> enterList = list.stream()
                    .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()) &&
                            PersonnelAccessTypeEnum.ENTER.getCode().equals(record.getAccessType()))
                    .toList();
            //总进出园
            List<PersonnelAccessRespVO> totalList = list.stream()
                    .filter(record -> PersonnelAccessProductTypeEnum.PARK.getCode().equals(record.getProductType()))
                    .toList();
            respVO.setExit(exitList.size());
            respVO.setEnter(enterList.size());
            respVO.setTotal(totalList.size());
        }
        return respVO;
    }

    @Override
    public List<PersonnelAccessTrendRespVO> statisticsTrendPark(PersonnelAccessStatisticsReqVO reqVO) {
        List<PersonnelAccessTrendRespVO> respList = new ArrayList<>();
        //数据预判断
        if (reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("日期入参错误！不处理！开始时间为：[{}],结束时间:[{}]",reqVO.getStartTime(),reqVO.getEndTime());
            return respList;
        }
        DateIntervalEnum interval = DateIntervalEnum.valueOf(reqVO.getInterval());
        //获取日期聚合分桶规则
        DateHistogramInterval dateHistogramInterval = INTERVAL_TO_HISTOGRAM_MAP.getOrDefault(interval, null);
        if (ObjectUtil.isNull(dateHistogramInterval)){
            log.error("统计维度异常！不处理！源数据:[{}]", JSONUtil.toJsonStr(reqVO));
            return respList;
        }
        LocalDateTime startTime = reqVO.getStartTime();
        LocalDateTime endTime = reqVO.getEndTime();
        String categoryCode = reqVO.getCategoryCode();
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(),
                reqVO.getEndTime(),
                interval
        );
        //响应数据准备
        respList = dateRangeList.stream()
                .map(dateTimes -> PersonnelAccessTrendRespVO.of(
                        dateTimes[0].format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND))))
                .toList();
        //查询进园数
        PersonnelAccessHistogramReqBO enterParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(dateHistogramInterval)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.ENTER.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        List<PersonnelAccessTrendRespVO> enterParkList = getHistogramDataList(enterParkReqBO);
        if (CollUtil.isNotEmpty(enterParkList)){
            //数据处理
            Map<String, PersonnelAccessTrendRespVO> enterMap = enterParkList.stream()
                    .collect(Collectors.toMap(PersonnelAccessTrendRespVO::getTime, respVO -> respVO));
            respList.forEach(
                    vo -> {
                        PersonnelAccessTrendRespVO newResp = enterMap.get(vo.getTime());
                        if (ObjectUtil.isNotNull(newResp)){
                            vo.setEnter(newResp.getTotal());
                        }
                    }
            );
        }
        //查询出园数
        PersonnelAccessHistogramReqBO exitParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(dateHistogramInterval)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.EXIT.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        List<PersonnelAccessTrendRespVO> exitParkList = getHistogramDataList(exitParkReqBO);
        if (CollUtil.isNotEmpty(exitParkList)){
            //数据处理
            Map<String, PersonnelAccessTrendRespVO> exitMap = exitParkList.stream()
                    .collect(Collectors.toMap(PersonnelAccessTrendRespVO::getTime, respVO -> respVO));
            respList.forEach(
                    vo -> {
                        PersonnelAccessTrendRespVO newResp = exitMap.get(vo.getTime());
                        if (ObjectUtil.isNotNull(newResp)){
                            vo.setExit(newResp.getTotal());
                        }
                    }
            );
        }
        return respList;
    }

    /**
     * 根据accessType和deviceNameKeyword设置进出数量
     */
    private void setEnterExitCount(PersonnelAccessTrendRespVO respVO, Integer accessType, String deviceNameKeyword, int docCount) {
        if (PersonnelAccessTypeEnum.EXIT.getCode().equals(accessType)) {
            respVO.setExit(docCount);
        } else if (PersonnelAccessTypeEnum.ENTER.getCode().equals(accessType)) {
            respVO.setEnter(docCount);
        } else if (accessType == 3 && StrUtil.isNotBlank(deviceNameKeyword)) {
            if ("进".equals(deviceNameKeyword)) {
                respVO.setEnter(docCount);
            } else if ("出".equals(deviceNameKeyword)) {
                respVO.setExit(docCount);
            }
        }
    }


}


