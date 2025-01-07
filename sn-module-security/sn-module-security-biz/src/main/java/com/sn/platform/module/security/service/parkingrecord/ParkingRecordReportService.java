package com.sn.platform.module.security.service.parkingrecord;

import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 车辆通行记录报表Service接口
 * @date 2025/1/7
 */
public interface ParkingRecordReportService {

    /**
     * 按车辆类型和通行类型统计车辆通行记录数
     * @return 统计信息
     */
    ParkingRecordTypeStatisticsRespDTO countRecordByType();
}
