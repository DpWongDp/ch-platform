package com.sn.platform.module.security.dal.mysql.eventalarm;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.security.dal.dataobject.eventalarm.EventAlarmDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.*;

/**
 * 安全管理告警 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface EventAlarmMapper extends BaseMapperX<EventAlarmDO> {

    default PageResult<EventAlarmDO> selectPage(EventAlarmPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EventAlarmDO>()
                .betweenIfPresent(EventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(EventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(EventAlarmDO::getHandleSuggestion, reqVO.getHandleSuggestion())
                .eqIfPresent(EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .betweenIfPresent(EventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .eqIfPresent(EventAlarmDO::getOrderType, reqVO.getOrderType())
                .likeIfPresent(EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eqIfPresent(EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(EventAlarmDO::getDealType, reqVO.getDealType())
                .likeIfPresent(EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(EventAlarmDO::getAlarmRules, reqVO.getAlarmRules())
                .eqIfPresent(EventAlarmDO::getRelatedProcesses, reqVO.getRelatedProcesses())
                .eqIfPresent(EventAlarmDO::getTriggerAttr, reqVO.getTriggerAttr())
                .likeIfPresent(EventAlarmDO::getTriggerName, reqVO.getTriggerName())
                .eqIfPresent(EventAlarmDO::getAttrUnit, reqVO.getAttrUnit())
                .eqIfPresent(EventAlarmDO::getAlarmValue, reqVO.getAlarmValue())
                .eqIfPresent(EventAlarmDO::getTriggerCon, reqVO.getTriggerCon())
                .eqIfPresent(EventAlarmDO::getPlatConfirm, reqVO.getPlatConfirm())
                .eqIfPresent(EventAlarmDO::getDtConfirm, reqVO.getDtConfirm())
                .eqIfPresent(EventAlarmDO::getDeAlarmType, reqVO.getDeAlarmType())
                .eqIfPresent(EventAlarmDO::getDeviceProductId, reqVO.getDeviceProductId())
                .likeIfPresent(EventAlarmDO::getDeviceProductName, reqVO.getDeviceProductName())
                .eqIfPresent(EventAlarmDO::getRuleId, reqVO.getRuleId())
                .orderByDesc(EventAlarmDO::getId));
    }

    default List<EventAlarmDO> selectAllList(EventAlarmPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EventAlarmDO>()
                .betweenIfPresent(EventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(EventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(EventAlarmDO::getHandleSuggestion, reqVO.getHandleSuggestion())
                .eqIfPresent(EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .betweenIfPresent(EventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .eqIfPresent(EventAlarmDO::getOrderType, reqVO.getOrderType())
                .likeIfPresent(EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eqIfPresent(EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(EventAlarmDO::getDealType, reqVO.getDealType())
                .likeIfPresent(EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(EventAlarmDO::getAlarmRules, reqVO.getAlarmRules())
                .eqIfPresent(EventAlarmDO::getRelatedProcesses, reqVO.getRelatedProcesses())
                .eqIfPresent(EventAlarmDO::getTriggerAttr, reqVO.getTriggerAttr())
                .likeIfPresent(EventAlarmDO::getTriggerName, reqVO.getTriggerName())
                .eqIfPresent(EventAlarmDO::getAttrUnit, reqVO.getAttrUnit())
                .eqIfPresent(EventAlarmDO::getAlarmValue, reqVO.getAlarmValue())
                .eqIfPresent(EventAlarmDO::getTriggerCon, reqVO.getTriggerCon())
                .eqIfPresent(EventAlarmDO::getPlatConfirm, reqVO.getPlatConfirm())
                .eqIfPresent(EventAlarmDO::getDtConfirm, reqVO.getDtConfirm())
                .eqIfPresent(EventAlarmDO::getDeAlarmType, reqVO.getDeAlarmType())
                .eqIfPresent(EventAlarmDO::getDeviceProductId, reqVO.getDeviceProductId())
                .likeIfPresent(EventAlarmDO::getDeviceProductName, reqVO.getDeviceProductName())
                .eqIfPresent(EventAlarmDO::getRuleId, reqVO.getRuleId())
            .orderByDesc(EventAlarmDO::getId));
    }

}