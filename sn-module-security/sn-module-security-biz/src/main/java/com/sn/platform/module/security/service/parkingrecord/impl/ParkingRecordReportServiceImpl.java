package com.sn.platform.module.security.service.parkingrecord.impl;

import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordReportService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 车辆通行记录报表Service接口实现类
 * @date 2025/1/7
 */
@Slf4j
@Service
public class ParkingRecordReportServiceImpl implements ParkingRecordReportService {

    @Resource
    private ParkingRecordMapper parkingRecordMapper;

    @Override
    public ParkingRecordTypeStatisticsRespDTO countRecordByType() {
        return parkingRecordMapper.selectCountByType();
    }
}
