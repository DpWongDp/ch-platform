package com.sn.platform.module.security.service.parkingrecord.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordStandardPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordStandardPageRespVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
import com.sn.platform.module.security.enums.parking.ParkingRecordAccessTypeEnum;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.LocalDateTime;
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
@Service
@Validated
public class ParkingRecordServiceImpl extends ServiceImpl<ParkingRecordMapper, ParkingRecordDO> implements ParkingRecordService {

    @Resource
    private ParkingRecordMapper parkingRecordMapper;

    @Override
    public String createParkingRecord(ParkingRecordSaveReqVO createReqVO) {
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
                standardList = standardList.stream()
                        .filter(
                                standard -> ObjectUtil.isNotNull(standard.getAccessTime())
                                        && standard.getAccessTime().isAfter(ArrayUtil.get(pageReqVO.getAccessTime(), 0))
                                        && standard.getAccessTime().isBefore(ArrayUtil.get(pageReqVO.getAccessTime(), 1))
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

    /**
     * 生成日期间隔
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return
     */
    private String generateDuration(LocalDateTime startTime, LocalDateTime endTime){
        Duration parkingDuration = Duration.between(startTime, endTime);
        long hours = parkingDuration.toHours();
        long minutes = parkingDuration.toMillis() % 60;
        // 返回格式化的字符串
        return String.format("%d小时%d分钟", hours, minutes);
    }
}