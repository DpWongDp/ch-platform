package com.sn.platform.module.security.dal.mysql.parkinginfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingCarVo;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 停车场信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ParkingInfoMapper extends BaseMapperX<ParkingInfoDO> {

    default PageResult<ParkingInfoDO> selectPage(ParkingInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ParkingInfoDO>()
                .likeIfPresent(ParkingInfoDO::getName, reqVO.getName())
                .eqIfPresent(ParkingInfoDO::getCode, reqVO.getCode())
                .eqIfPresent(ParkingInfoDO::getThirdId, reqVO.getThirdId())
                .eqIfPresent(ParkingInfoDO::getTotalSpace, reqVO.getTotalSpace())
                .eqIfPresent(ParkingInfoDO::getRemainSpace, reqVO.getRemainSpace())
                .eqIfPresent(ParkingInfoDO::getTotalBookSpace, reqVO.getTotalBookSpace())
                .eqIfPresent(ParkingInfoDO::getRemainBookSpace, reqVO.getRemainBookSpace())
                .eqIfPresent(ParkingInfoDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ParkingInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ParkingInfoDO::getId));
    }

    default List<ParkingInfoDO> selectAllList(ParkingInfoPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ParkingInfoDO>()
                .likeIfPresent(ParkingInfoDO::getName, reqVO.getName())
                .eqIfPresent(ParkingInfoDO::getCode, reqVO.getCode())
                .eqIfPresent(ParkingInfoDO::getThirdId, reqVO.getThirdId())
                .eqIfPresent(ParkingInfoDO::getTotalSpace, reqVO.getTotalSpace())
                .eqIfPresent(ParkingInfoDO::getRemainSpace, reqVO.getRemainSpace())
                .eqIfPresent(ParkingInfoDO::getTotalBookSpace, reqVO.getTotalBookSpace())
                .eqIfPresent(ParkingInfoDO::getRemainBookSpace, reqVO.getRemainBookSpace())
                .eqIfPresent(ParkingInfoDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ParkingInfoDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(ParkingInfoDO::getId));
    }

    /**
     * 查找停车场停车数据
     * @param startTime
     * @return
     */
    List<ParkingCarVo> findParkingCarCount(@Param("startTime") LocalDateTime startTime);

}