package com.sn.platform.module.security.service.parkingrecord;

import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.VehicleCountRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;

import java.util.List;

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

    /**
     * 分段统计车辆通行记录
     * @param reqDTO 请求对象(包括：时间段集合和通行类型)
     * @return 统计信息
     */
    List<ComeGoIntervalRespDTO> countParkInterval(CountParkIntervalReqDTO reqDTO);

    /**
     * 统计
     * @return 统计信息
     */
    VehicleCountRespDTO getVehicleCountsAndComparisons();

}
