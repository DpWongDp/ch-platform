package com.sn.platform.module.security.service.parkingrecord.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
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
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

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
        IPage<ParkingRecordDO> parkingRecordPage = parkingRecordMapper.selectStandardPage(pageReqVO);
        PageResult<ParkingRecordStandardPageRespVO> finalPageResult = new PageResult<>();
        finalPageResult.setTotal(parkingRecordPage.getTotal());
        List<ParkingRecordDO> recordList = parkingRecordPage.getRecords();
        LocalDateTime now = LocalDateTime.now();
        if (CollUtil.isNotEmpty(recordList)){
            List<ParkingRecordStandardPageRespVO> standardList = recordList.stream().map(
                    record -> {
                        ParkingRecordStandardPageRespVO standard = BeanUtil.copyProperties(record, ParkingRecordStandardPageRespVO.class);
                        if (ParkingRecordAccessTypeEnum.ENTER.getCode().equals(record.getAccessType())) {
                            //进
                            standard.setAccessTime(record.getInTime());
                            standard.setAccessLocation(record.getInAccessLocation());
                            standard.setCarPhoto(record.getInCarPhoto());
                            standard.setDuration(generateDuration(record.getInTime(), now));
                            return standard;
                        }
                        if (ParkingRecordAccessTypeEnum.EXIT.getCode().equals(record.getAccessType())) {
                            //出
                            standard.setAccessTime(record.getOutTime());
                            standard.setAccessLocation(record.getOutAccessLocation());
                            standard.setCarPhoto(record.getOutCarPhoto());
                            standard.setDuration(generateDuration(record.getInTime(), record.getOutTime()));
                            return standard;
                        }
                        return standard;
                    }
            ).toList();
            finalPageResult.setList(standardList);
        }
        return finalPageResult;
    }

    private String generateDuration(LocalDateTime startTime, LocalDateTime endTime){
        Duration parkingDuration = Duration.between(startTime, endTime);
        long hours = parkingDuration.toHours();
        long minutes = parkingDuration.toMillis() % 60;
        // 返回格式化的字符串
        return String.format("%d小时%d分钟", hours, minutes);
    }
}