package com.sn.platform.module.security.service.parkingrecord.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.*;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordStandardPageRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTrendRespVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
import com.sn.platform.module.security.enums.parking.ParkingRecordAccessTypeEnum;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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
        if(ObjectUtil.isNull(recordDO)){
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
        Optional.ofNullable(pageReqVO.getParkName()).ifPresent(queryReqVO::setParkName);
        Optional.ofNullable(pageReqVO.getParkCode()).ifPresent(queryReqVO::setParkCode);
        Optional.ofNullable(pageReqVO.getCarNumber()).ifPresent(queryReqVO::setCarNumber);
        Optional.ofNullable(pageReqVO.getCarType()).ifPresent(queryReqVO::setCarType);
        Optional.ofNullable(pageReqVO.getAccessType()).ifPresent(queryReqVO::setAccessType);
        List<ParkingRecordDO> recordList = parkingRecordMapper.selectAllList(queryReqVO);
        PageResult<ParkingRecordStandardPageRespVO> finalPageResult = PageResult.empty();
        if (CollUtil.isNotEmpty(recordList)){
            List<ParkingRecordStandardPageRespVO> standardList = recordList.stream().map(
                    record -> {
                        ParkingRecordStandardPageRespVO standard = BeanUtil.copyProperties(record, ParkingRecordStandardPageRespVO.class);
                        if (ParkingRecordAccessTypeEnum.ENTER.getCode().equals(record.getAccessType())) {
                            //进
                            standard.setAccessTime(record.getInTime());
                            standard.setAccessLocation(record.getInAccessLocation());
                            standard.setCarPhoto(record.getInCarPhoto());
                            return standard;
                        }
                        if (ParkingRecordAccessTypeEnum.EXIT.getCode().equals(record.getAccessType())) {
                            //出
                            standard.setAccessTime(record.getOutTime());
                            standard.setAccessLocation(record.getOutAccessLocation());
                            standard.setCarPhoto(record.getOutCarPhoto());
                            return standard;
                        }
                        return standard;
                    }
            ).toList();
            //过滤通行时间
            if (ArrayUtil.isNotEmpty(pageReqVO.getAccessTime()) && CollUtil.isNotEmpty(standardList)){
                LocalDateTime[] accessTime = pageReqVO.getAccessTime();
                standardList = standardList.stream()
                        .filter(
                                standard -> ObjectUtil.isNotNull(standard.getAccessTime())
                                && standard.getAccessTime().compareTo(accessTime[0]) >= 0
                                && standard.getAccessTime().compareTo(accessTime[1]) <= 0
                        )
                        .toList();
            }
            //过滤通行位置
            if (StringUtils.isNotEmpty(pageReqVO.getAccessLocation()) && CollUtil.isNotEmpty(standardList)){
                standardList = standardList.stream()
                        .filter(standard -> StringUtils.isNotEmpty(standard.getAccessLocation())
                                        && standard.getAccessLocation().contains(pageReqVO.getAccessLocation()))
                        .toList();
            }
            if (CollUtil.isNotEmpty(standardList)){
                //排序
                standardList = standardList.stream()
                        .sorted(Comparator.comparing(ParkingRecordStandardPageRespVO::getAccessTime,
                                Comparator.nullsLast(Comparator.reverseOrder())))
                        .toList();
                //获取当前页 [from,to)
                int size = standardList.size();
                Integer pageNo = pageReqVO.getPageNo();
                Integer pageSize = pageReqVO.getPageSize();
                int from = (pageNo - 1) * pageSize;
                int to = Math.min(pageNo * pageSize, size);
                List<ParkingRecordStandardPageRespVO> subList = standardList.subList(from, to);
                finalPageResult.setTotal((long) size);
                finalPageResult.setList(subList);
            }
        }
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
        //设置租户信息
        //统计进场数
        Long enter = parkingRecordMapper.selectCount(new LambdaQueryWrapperX<ParkingRecordDO>()
                .between(ParkingRecordDO::getInTime, startTime, endTime)
                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode()));
        //统计出场数
        Long exit = parkingRecordMapper.selectCount(new LambdaQueryWrapperX<ParkingRecordDO>()
                .between(ParkingRecordDO::getOutTime, startTime, endTime)
                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.EXIT.getCode()));
        respVO.setEnter(enter);
        respVO.setExit(exit);
        return respVO;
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
                                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                        );
                        //统计进园数
                        Long enter = parkingRecordMapper.selectCount(new LambdaQueryWrapperX<ParkingRecordDO>()
                                .between(ParkingRecordDO::getInTime, dateTimes[0], dateTimes[1])
                                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode()));
                        //统计出园数
                        Long exit = parkingRecordMapper.selectCount(new LambdaQueryWrapperX<ParkingRecordDO>()
                                .between(ParkingRecordDO::getOutTime, dateTimes[0], dateTimes[1])
                                .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.EXIT.getCode()));
                        return ParkingRecordTrendRespVO.builder()
                                .dimension(dimension)
                                .enter(enter)
                                .exit(exit).build();
                    })
                    .toList();
        }
        return respList;
    }

}