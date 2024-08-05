package com.sn.platform.module.security.dal.mysql.carrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 车辆通行记录 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface CarRecordMapper extends BaseMapperX<CarRecordDO> {

    default PageResult<CarRecordDO> selectPage(CarRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarRecordDO>()
                .eqIfPresent(CarRecordDO::getCrossRecordSyscode, reqVO.getCrossRecordSyscode())
                .eqIfPresent(CarRecordDO::getParkSyscode, reqVO.getParkSyscode())
                .likeIfPresent(CarRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(CarRecordDO::getEntranceSyscode, reqVO.getEntranceSyscode())
                .likeIfPresent(CarRecordDO::getEntranceName, reqVO.getEntranceName())
                .eqIfPresent(CarRecordDO::getRoadwaySyscode, reqVO.getRoadwaySyscode())
                .likeIfPresent(CarRecordDO::getRoadwayName, reqVO.getRoadwayName())
                .eqIfPresent(CarRecordDO::getVehicleOut, reqVO.getVehicleOut())
                .eqIfPresent(CarRecordDO::getReleaseMode, reqVO.getReleaseMode())
                .eqIfPresent(CarRecordDO::getReleaseResult, reqVO.getReleaseResult())
                .eqIfPresent(CarRecordDO::getReleaseWay, reqVO.getReleaseWay())
                .eqIfPresent(CarRecordDO::getReleaseReason, reqVO.getReleaseReason())
                .eqIfPresent(CarRecordDO::getPlateNo, reqVO.getPlateNo())
                .eqIfPresent(CarRecordDO::getCardNo, reqVO.getCardNo())
                .eqIfPresent(CarRecordDO::getVehicleColor, reqVO.getVehicleColor())
                .eqIfPresent(CarRecordDO::getVehicleType, reqVO.getVehicleType())
                .eqIfPresent(CarRecordDO::getPlateColor, reqVO.getPlateColor())
                .eqIfPresent(CarRecordDO::getPlateType, reqVO.getPlateType())
                .eqIfPresent(CarRecordDO::getCarCategory, reqVO.getCarCategory())
                .likeIfPresent(CarRecordDO::getCarCategoryName, reqVO.getCarCategoryName())
                .eqIfPresent(CarRecordDO::getVehiclePicUri, reqVO.getVehiclePicUri())
                .eqIfPresent(CarRecordDO::getPlateNoPicUri, reqVO.getPlateNoPicUri())
                .eqIfPresent(CarRecordDO::getFacePicUri, reqVO.getFacePicUri())
                .eqIfPresent(CarRecordDO::getAswSyscode, reqVO.getAswSyscode())
                .betweenIfPresent(CarRecordDO::getCrossTime, reqVO.getCrossTime())
                .betweenIfPresent(CarRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarRecordDO::getId));
    }

    default List<CarRecordDO> selectList(CarRecordExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarRecordDO>()
                .eqIfPresent(CarRecordDO::getCrossRecordSyscode, reqVO.getCrossRecordSyscode())
                .eqIfPresent(CarRecordDO::getParkSyscode, reqVO.getParkSyscode())
                .likeIfPresent(CarRecordDO::getParkName, reqVO.getParkName())
                .eqIfPresent(CarRecordDO::getEntranceSyscode, reqVO.getEntranceSyscode())
                .likeIfPresent(CarRecordDO::getEntranceName, reqVO.getEntranceName())
                .eqIfPresent(CarRecordDO::getRoadwaySyscode, reqVO.getRoadwaySyscode())
                .likeIfPresent(CarRecordDO::getRoadwayName, reqVO.getRoadwayName())
                .eqIfPresent(CarRecordDO::getVehicleOut, reqVO.getVehicleOut())
                .eqIfPresent(CarRecordDO::getReleaseMode, reqVO.getReleaseMode())
                .eqIfPresent(CarRecordDO::getReleaseResult, reqVO.getReleaseResult())
                .eqIfPresent(CarRecordDO::getReleaseWay, reqVO.getReleaseWay())
                .eqIfPresent(CarRecordDO::getReleaseReason, reqVO.getReleaseReason())
                .eqIfPresent(CarRecordDO::getPlateNo, reqVO.getPlateNo())
                .eqIfPresent(CarRecordDO::getCardNo, reqVO.getCardNo())
                .eqIfPresent(CarRecordDO::getVehicleColor, reqVO.getVehicleColor())
                .eqIfPresent(CarRecordDO::getVehicleType, reqVO.getVehicleType())
                .eqIfPresent(CarRecordDO::getPlateColor, reqVO.getPlateColor())
                .eqIfPresent(CarRecordDO::getPlateType, reqVO.getPlateType())
                .eqIfPresent(CarRecordDO::getCarCategory, reqVO.getCarCategory())
                .likeIfPresent(CarRecordDO::getCarCategoryName, reqVO.getCarCategoryName())
                .eqIfPresent(CarRecordDO::getVehiclePicUri, reqVO.getVehiclePicUri())
                .eqIfPresent(CarRecordDO::getPlateNoPicUri, reqVO.getPlateNoPicUri())
                .eqIfPresent(CarRecordDO::getFacePicUri, reqVO.getFacePicUri())
                .eqIfPresent(CarRecordDO::getAswSyscode, reqVO.getAswSyscode())
                .betweenIfPresent(CarRecordDO::getCrossTime, reqVO.getCrossTime())
                .betweenIfPresent(CarRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarRecordDO::getId));
    }

}
