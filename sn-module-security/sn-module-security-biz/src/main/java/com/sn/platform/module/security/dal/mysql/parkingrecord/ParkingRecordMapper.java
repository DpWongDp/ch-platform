package com.sn.platform.module.security.dal.mysql.parkingrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.VehicleCountRespDTO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordPageReqVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 停车场过车记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ParkingRecordMapper extends BaseMapperX<ParkingRecordDO> {

    default PageResult<ParkingRecordDO> selectPage(ParkingRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ParkingRecordDO>()
                .likeIfPresent(ParkingRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(ParkingRecordDO::getParkCode, reqVO.getParkCode())
                .eqIfPresent(ParkingRecordDO::getCarNumber, reqVO.getCarNumber())
                .eqIfPresent(ParkingRecordDO::getCarType, reqVO.getCarType())
                .betweenIfPresent(ParkingRecordDO::getInTime, reqVO.getInTime())
                .eqIfPresent(ParkingRecordDO::getInCarPhoto, reqVO.getInCarPhoto())
                .eqIfPresent(ParkingRecordDO::getInAccessLocation, reqVO.getInAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getOutTime, reqVO.getOutTime())
                .eqIfPresent(ParkingRecordDO::getOutCarPhoto, reqVO.getOutCarPhoto())
                .eqIfPresent(ParkingRecordDO::getOutAccessLocation, reqVO.getOutAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ParkingRecordDO::getAccessType, reqVO.getAccessType())
                .and(reqVO.getChannelNumber() != null, wrapper -> wrapper
                        .eq(ParkingRecordDO::getExitItcDevChnid, reqVO.getChannelNumber())
                        .or()
                        .eq(ParkingRecordDO::getEnterItcDevChnid, reqVO.getChannelNumber())
                )
                .orderByDesc(ParkingRecordDO::getInTime, ParkingRecordDO::getOutTime)
        );
    }

    default List<ParkingRecordDO> selectAllList(ParkingRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ParkingRecordDO>()
                .likeIfPresent(ParkingRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(ParkingRecordDO::getParkCode, reqVO.getParkCode())
                .likeIfPresent(ParkingRecordDO::getCarNumber, reqVO.getCarNumber())
                .eqIfPresent(ParkingRecordDO::getCarType, reqVO.getCarType())
                .eqIfPresent(ParkingRecordDO::getAccessType,reqVO.getAccessType())
                .betweenIfPresent(ParkingRecordDO::getInTime, reqVO.getInTime())
                .eqIfPresent(ParkingRecordDO::getInCarPhoto, reqVO.getInCarPhoto())
                .eqIfPresent(ParkingRecordDO::getInAccessLocation, reqVO.getInAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getOutTime, reqVO.getOutTime())
                .eqIfPresent(ParkingRecordDO::getOutCarPhoto, reqVO.getOutCarPhoto())
                .eqIfPresent(ParkingRecordDO::getOutAccessLocation, reqVO.getOutAccessLocation())
                .betweenIfPresent(ParkingRecordDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(ParkingRecordDO::getId));
    }

    /**
     * 按车辆类型和通行类型统计车辆通行记录数
     * @return 统计结果
     */
    ParkingRecordTypeStatisticsRespDTO selectCountByType();

    VehicleCountRespDTO getVehicleCountsAndComparisons(@Param(value = "channelList") List<String> channelList);

}