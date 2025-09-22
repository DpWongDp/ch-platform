package com.sn.platform.module.security.service.parkingrecord.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.enums.ChannelEnum;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.number.NumberUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.*;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.*;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
import com.sn.platform.module.security.enums.parking.ParkingRecordAccessTypeEnum;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PARKING_RECORD_NOT_EXISTS;

/**
 * 停车场过车记录 Service 实现类
 *
 * @author 超级管理员
 */
@Slf4j
@Service
@Validated
public class ParkingRecordServiceImpl extends ServiceImpl<ParkingRecordMapper, ParkingRecordDO> implements ParkingRecordService {

    @Resource
    private ParkingRecordMapper parkingRecordMapper;

    @Resource
    private TenantApi tenantApi;

    @Override
    public String createParkingRecord(ParkingRecordSaveReqVO createReqVO) {
        // 校验停车场、车牌、时间唯一，出现重复则不入库
        ParkingRecordDO recordDO = null;
        if(ParkingRecordAccessTypeEnum.ENTER.getCode().equals(createReqVO.getAccessType())){
            // 进
            recordDO = parkingRecordMapper.selectOne(new LambdaQueryWrapperX<ParkingRecordDO>()
                    .eq(ParkingRecordDO::getParkCode, createReqVO.getParkCode())
                    .eq(ParkingRecordDO::getInTime, createReqVO.getInTime())
                    .eqIfPresent(ParkingRecordDO::getCarNumber, createReqVO.getCarNumber()));
        }
        if(ParkingRecordAccessTypeEnum.EXIT.getCode().equals(createReqVO.getAccessType())){
            // 出
            recordDO = parkingRecordMapper.selectOne(new LambdaQueryWrapperX<ParkingRecordDO>()
                    .eq(ParkingRecordDO::getParkCode, createReqVO.getParkCode())
                    .eq(ParkingRecordDO::getOutTime, createReqVO.getOutTime())
                    .eqIfPresent(ParkingRecordDO::getCarNumber, createReqVO.getCarNumber()));
        }
        if(ObjectUtil.isNotNull(recordDO)){
            log.warn("[createParkingRecord]校验收到数据库已存在的数据不在进行落库:[{}]", JSONUtil.toJsonStr(createReqVO));
            return "";
        }
        // 插入
        ParkingRecordDO parkingRecord = BeanUtils.toBean(createReqVO, ParkingRecordDO.class);
        parkingRecordMapper.insert(parkingRecord);
        // 返回
        return parkingRecord.getId();
    }

    @Override
    public void updateParkingRecord(ParkingRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateParkingRecordExists(updateReqVO.getId());
        // 更新
        ParkingRecordDO updateObj = BeanUtils.toBean(updateReqVO, ParkingRecordDO.class);
        parkingRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteParkingRecord(String id) {
        // 校验存在
        validateParkingRecordExists(id);
        // 删除
        parkingRecordMapper.deleteById(id);
    }

    @SuppressWarnings("all")
    private ParkingRecordDO validateParkingRecordExists(String id) {
        var entity = parkingRecordMapper.selectById(id);
        if (entity == null) {
            throw exception(PARKING_RECORD_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public ParkingRecordDO getParkingRecord(String id) {
        return parkingRecordMapper.selectById(id);
    }

    @Override
    public PageResult<ParkingRecordDO> getParkingRecordPage(ParkingRecordPageReqVO pageReqVO) {
        return parkingRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ParkingRecordDO> getAllParkingRecordList(ParkingRecordPageReqVO pageReqVO) {
        return parkingRecordMapper.selectAllList(pageReqVO);
    }

    @Override
    public PageResult<ParkingRecordStandardPageRespVO> getParkingRecordStandardPage(ParkingRecordStandardPageReqVO pageReqVO) {
        ParkingRecordPageReqVO queryReqVO = new ParkingRecordPageReqVO();
        queryReqVO.setPageNo(pageReqVO.getPageNo());
        queryReqVO.setPageSize(pageReqVO.getPageSize());
        Optional.ofNullable(pageReqVO.getParkName()).ifPresent(queryReqVO::setParkName);
        Optional.ofNullable(pageReqVO.getParkCode()).ifPresent(queryReqVO::setParkCode);
        Optional.ofNullable(pageReqVO.getCarNumber()).ifPresent(queryReqVO::setCarNumber);
        Optional.ofNullable(pageReqVO.getCarType()).ifPresent(queryReqVO::setCarType);
        Optional.ofNullable(pageReqVO.getAccessType()).ifPresent(queryReqVO::setAccessType);
        Optional.ofNullable(pageReqVO.getInTime()).ifPresent(queryReqVO::setInTime);
        Optional.ofNullable(pageReqVO.getOutTime()).ifPresent(queryReqVO::setOutTime);
        PageResult<ParkingRecordDO> pageResult = parkingRecordMapper.selectPage(queryReqVO);
        PageResult<ParkingRecordStandardPageRespVO> finalPageResult = PageResult.empty();
        List<ParkingRecordStandardPageRespVO> standard = BeanUtil.copyToList(pageResult.getList(), ParkingRecordStandardPageRespVO.class);
        finalPageResult.setList(standard);
        finalPageResult.setTotal(pageResult.getTotal());
        return finalPageResult;
    }

    @Override
    public List<ParkingRecordTenantCountRespVO> countTotalGroup(ParkingRecordCountReqVO reqVO) {
        List<ParkingRecordTenantCountRespVO> respList = new ArrayList<>();
        //数据预判断
        if (ObjectUtil.isNull(reqVO) || reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("入参错误！不处理！源数据:[{}]",JSONUtil.toJsonStr(reqVO));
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
            log.error("当前集团不存在有效园区！不处理！tenantId:[{}]",tenantId);
            return respList;
        }
        parkList.forEach(
                park -> {
                    //返回数据准备
                    if (ObjectUtil.isNotNull(park.getId())){
                        TenantContextHolder.setTenantId(park.getId());
                        TenantContextHolder.setIgnore(false);
                        ParkingRecordTenantCountRespVO respVO = countTotalPark(reqVO);
                        respVO.setTenantName(park.getName());
                        respList.add(respVO);
                    }
                }
        );
        return respList;
    }

    @Override
    public ParkingRecordTenantCountRespVO countTotalPark(ParkingRecordCountReqVO reqVO) {
        ParkingRecordTenantCountRespVO respVO = ParkingRecordTenantCountRespVO.of(TenantContextHolder.getTenantId(), null);
        if (ObjectUtil.isNull(reqVO) || reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("入参错误！不处理！源数据:[{}]",JSONUtil.toJsonStr(reqVO));
            return respVO;
        }
        LocalDateTime startTime = reqVO.getStartTime();
        LocalDateTime endTime = reqVO.getEndTime();
        List<String> channelValues = Arrays.stream(ChannelEnum.values())
                .map(ChannelEnum::getValue)
                .collect(Collectors.toList());
        //统计进场数
        LambdaQueryWrapper<ParkingRecordDO> enterWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                .between(ParkingRecordDO::getInTime, startTime, endTime)
                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode())
                .and(wrapper -> wrapper
                        .in(ParkingRecordDO::getEnterItcDevChnid, channelValues)
                        .or()
                        .in(ParkingRecordDO::getExitItcDevChnid, channelValues)
                );
        if(StrUtil.isNotBlank(reqVO.getParkingCodes())){
            enterWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(reqVO.getParkingCodes(), ","));
        }
        Long enter = parkingRecordMapper.selectCount(enterWrapper);
        //统计出场数
        LambdaQueryWrapper<ParkingRecordDO> exitWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                .between(ParkingRecordDO::getInTime, startTime, endTime)
                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.EXIT.getCode())
                .and(wrapper -> wrapper
                        .in(ParkingRecordDO::getEnterItcDevChnid, channelValues)
                        .or()
                        .in(ParkingRecordDO::getExitItcDevChnid, channelValues)
                );
        if(StrUtil.isNotBlank(reqVO.getParkingCodes())){
            exitWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(reqVO.getParkingCodes(), ","));
        }
        Long exit = parkingRecordMapper.selectCount(exitWrapper);
        respVO.setEnter(enter);
        respVO.setExit(exit);
        return respVO;
    }

    @Override
    public ParkingRecordWeekRespVO statisticsRecordWeek(String parkingCodes) {
        List<String> dimension = new ArrayList<>();
        List<Long> thisEnter = new ArrayList<>();
        List<Long> lastEnter = new ArrayList<>();
        Date now = new Date();
        DateTime thisWeek = DateUtil.beginOfWeek(now);
        DateTime startDay = DateUtil.beginOfDay(thisWeek);
        do{
            DateTime thisDay = startDay;
            DateTime endDay = DateUtil.endOfDay(startDay);
            SimpleDateFormat sdf = new SimpleDateFormat("E", Locale.SIMPLIFIED_CHINESE);
            dimension.add(sdf.format(startDay));
            //统计本次进园数
            LambdaQueryWrapper<ParkingRecordDO> enterWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                    .between(ParkingRecordDO::getInTime, DateUtil.formatDateTime(thisDay), DateUtil.formatDateTime(endDay))
                    .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode());
            if(StrUtil.isNotBlank(parkingCodes)){
                enterWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(parkingCodes, ","));
            }
            thisEnter.add(parkingRecordMapper.selectCount(enterWrapper));
            //统计上次进园数
            LambdaQueryWrapper<ParkingRecordDO> lastEnterWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                    .between(ParkingRecordDO::getInTime, DateUtil.formatDateTime(DateUtil.offsetWeek(thisDay, -1)),
                            DateUtil.formatDateTime(DateUtil.offsetWeek(endDay, -1)))
                    .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode());
            if(StrUtil.isNotBlank(parkingCodes)){
                lastEnterWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(parkingCodes, ","));
            }
            lastEnter.add(parkingRecordMapper.selectCount(lastEnterWrapper));

            // 加一天
            startDay = DateUtil.offsetDay(startDay, 1);
        } while (DateUtil.endOfWeek(now).compareTo(DateUtil.endOfDay(startDay)) >= 0);
        return ParkingRecordWeekRespVO.builder()
                .dimension(dimension)
                .thisEnter(thisEnter)
                .lastEnter(lastEnter).build();
    }

    @Override
    public List<ParkingRecordTrendRespVO> statisticsRecordTrend(ParkingRecordStatisticsReqVO reqVO) {
        List<ParkingRecordTrendRespVO> respList = new ArrayList<>();
        if (ObjectUtil.isNull(reqVO) || reqVO.getStartTime().isAfter(reqVO.getEndTime())){
            log.error("入参错误！不处理！源数据:[{}]", JSONUtil.toJsonStr(reqVO));
            return respList;
        }
        DateIntervalEnum interval = DateIntervalEnum.valueOf(reqVO.getInterval());
        if (ObjectUtil.isNull(interval)){
            log.error("当前指定时间间隔不存在！不处理！源数据:[{}]",JSONUtil.toJsonStr(reqVO));
            return respList;
        }
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(),
                reqVO.getEndTime(),
                interval
        );
        if (CollUtil.isNotEmpty(dateRangeList)){
            respList = dateRangeList.stream()
                    .map(dateTimes -> {
                        String dimension = dateTimes[0].format(
                                DateTimeFormatter.ofPattern(LocalDateTimeUtils.getFormatToInterval(interval.getInterval()))
                        );
                        //统计进园数
                        LambdaQueryWrapper<ParkingRecordDO> enterWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                                .between(ParkingRecordDO::getInTime, dateTimes[0], dateTimes[1])
                                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode());
                        if(StrUtil.isNotBlank(reqVO.getParkingCodes())){
                            enterWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(reqVO.getParkingCodes(), ","));
                        }
                        Long enter = parkingRecordMapper.selectCount(enterWrapper);
                        //统计出园数
                        LambdaQueryWrapper<ParkingRecordDO> exitWrapper = new LambdaQueryWrapperX<ParkingRecordDO>()
                                .between(ParkingRecordDO::getInTime, dateTimes[0], dateTimes[1])
                                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.EXIT.getCode());
                        if(StrUtil.isNotBlank(reqVO.getParkingCodes())){
                            exitWrapper.in(ParkingRecordDO::getParkCode, StrUtil.split(reqVO.getParkingCodes(), ","));
                        }
                        Long exit = parkingRecordMapper.selectCount(exitWrapper);


                        return ParkingRecordTrendRespVO.builder()
                                .dimension(dimension)
                                .enter(enter)
                                .exit(exit).build();
                    })
                    .toList();
        }
        return respList;
    }

    @Override
    public HomeParkingDayRespVO statisticsEnterRecordHome(String parkingCodes) {
        HomeParkingDayRespVO result = HomeParkingDayRespVO.of();
        //今日进场数
        LocalDateTime[] today = LocalDateTimeUtils.today();
        ParkingRecordCountReqVO todayReqVO = ParkingRecordCountReqVO.builder()
                .parkingCodes(parkingCodes)
                .startTime(today[0])
                .endTime(today[1]).build();
        ParkingRecordTenantCountRespVO todayCount = countTotalPark(todayReqVO);
        result.setEnterToday(todayCount.getEnter());
        //昨日进场数
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        ParkingRecordCountReqVO yesterdayReqVO = ParkingRecordCountReqVO.builder()
                .parkingCodes(parkingCodes)
                .startTime(yesterday[0])
                .endTime(yesterday[1]).build();
        ParkingRecordTenantCountRespVO yesterdayCount = countTotalPark(yesterdayReqVO);
        result.setEnterYesterday(yesterdayCount.getEnter());
        //环比
        BigDecimal ringRate = NumberUtils.getRingRate(
                BigDecimal.valueOf(result.getEnterToday()),
                BigDecimal.valueOf(result.getEnterYesterday())
        );
        result.setRingRateToday(ringRate);
        return result;
    }
}