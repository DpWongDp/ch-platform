package com.sn.platform.module.security.service.parkingrecord.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.enums.VehicleVideoChannelEnum;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.VehicleCountRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.dal.mysql.parkingrecord.ParkingRecordMapper;
import com.sn.platform.module.security.enums.parking.ParkingRecordAccessTypeEnum;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordReportService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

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

    @Override
    public List<ComeGoIntervalRespDTO> countParkInterval(CountParkIntervalReqDTO reqDTO) {
        //遍历时间段
        if (CollUtil.isEmpty(reqDTO.getDateRangeList())){
            return CollUtil.newArrayList();
        }
        if (reqDTO.getDateFormat() == null){
            reqDTO.setDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return reqDTO.getDateRangeList().stream().map(
                dateTimes -> {
                    String label = dateTimes[0].format(
                            DateTimeFormatter.ofPattern(reqDTO.getDateFormat())
                    );
                    ComeGoIntervalRespDTO respDTO = ComeGoIntervalRespDTO.builder().label(label).build();
                    //统计进园数【只统计A岗亭入口_视频通道_1、C岗亭入口_视频通道_1这两个室外入口的数据】
                    Long enter = parkingRecordMapper.selectCount(
                            new LambdaQueryWrapperX<ParkingRecordDO>()
                                    .between(ParkingRecordDO::getInTime, dateTimes[0], dateTimes[1])
                                    .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.ENTER.getCode())
                                    .in(ParkingRecordDO::getEnterItcDevChnid, VehicleVideoChannelEnum.A_GUARD_ENTRANCE.getValue(),
                                            VehicleVideoChannelEnum.C_GUARD_ENTRANCE.getValue())
                                    .in(CollUtil.isNotEmpty(reqDTO.getDeviceIdList()), ParkingRecordDO::getEnterItcDevChnid, reqDTO.getDeviceIdList())
                    );
                    //统计出园数【只统计A岗亭出口_视频通道_1、C岗亭出口_视频通道_1这两个室外出口的数据】
                    Long exit = parkingRecordMapper.selectCount(
                            new LambdaQueryWrapperX<ParkingRecordDO>()
                                    .between(ParkingRecordDO::getInTime, dateTimes[0], dateTimes[1])
                                    .eq(ParkingRecordDO::getAccessType, ParkingRecordAccessTypeEnum.EXIT.getCode())
                                    .in(ParkingRecordDO::getEnterItcDevChnid, VehicleVideoChannelEnum.A_GUARD_EXIT.getValue(),
                                            VehicleVideoChannelEnum.C_GUARD_EXIT.getValue())
                                    .in(CollUtil.isNotEmpty(reqDTO.getDeviceIdList()), ParkingRecordDO::getEnterItcDevChnid, reqDTO.getDeviceIdList())
                    );

                    //数据填充
                    if (ObjectUtil.isNotNull(reqDTO.getAccessType())
                            && reqDTO.getAccessType().equals(ParkingRecordAccessTypeEnum.ENTER.getCode())) {
                        respDTO.setValue(enter);
                    } else if (ObjectUtil.isNotNull(reqDTO.getAccessType())
                            && reqDTO.getAccessType().equals(ParkingRecordAccessTypeEnum.EXIT.getCode())) {
                        respDTO.setValue(exit);
                    } else {
                        respDTO.setValue(exit + enter);
                    }
                    return respDTO;
                }
        ).toList();
    }

    @Override
    public VehicleCountRespDTO getVehicleCountsAndComparisons() {
        // 获取所有室外入口通道名称
        List<String> channelList = VehicleVideoChannelEnum.getOutdoorEntranceChannels();
        return parkingRecordMapper.getVehicleCountsAndComparisons(channelList);
    }
}
