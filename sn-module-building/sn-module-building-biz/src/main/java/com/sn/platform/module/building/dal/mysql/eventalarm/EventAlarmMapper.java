package com.sn.platform.module.building.dal.mysql.eventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.building.dal.dataobject.eventalarm.EventAlarmDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产类型信息管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface EventAlarmMapper extends BaseMapperX<EventAlarmDO> {

    default PageResult<EventAlarmDO> selectPage(EventAlarmPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EventAlarmDO>()
                .eqIfPresent(EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .betweenIfPresent(EventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .betweenIfPresent(EventAlarmDO::getKeepWatchTime, reqVO.getKeepWatchTime())
                .betweenIfPresent(EventAlarmDO::getSnapTime, reqVO.getSnapTime())
                .betweenIfPresent(EventAlarmDO::getReportTime, reqVO.getReportTime())
                .eqIfPresent(EventAlarmDO::getReportUser, reqVO.getReportUser())
                .eqIfPresent(EventAlarmDO::getAlarmContent, reqVO.getAlarmContent())
                .eqIfPresent(EventAlarmDO::getSnapPicture, reqVO.getSnapPicture())
                .eqIfPresent(EventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventAlarmDO::getAssetNumber, reqVO.getAssetNumber())
                .likeIfPresent(EventAlarmDO::getAssetName, reqVO.getAssetName())
                .eqIfPresent(EventAlarmDO::getHandleUser, reqVO.getHandleUser())
                .eqIfPresent(EventAlarmDO::getHandlePhone, reqVO.getHandlePhone())
                .eqIfPresent(EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(EventAlarmDO::getHandleRemarks, reqVO.getHandleRemarks())
                .betweenIfPresent(EventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EventAlarmDO::getId));
    }

}