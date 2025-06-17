package com.sn.platform.module.security.dal.mysql.alarmrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordBimDTO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 告警记录 Mapper
 *
 * @author 京广超管
 */
@Mapper
public interface AlarmRecordMapper extends BaseMapperX<AlarmRecordDO> {

    default PageResult<AlarmRecordDO> selectPage(AlarmRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmRecordDO>()
                .likeIfPresent(AlarmRecordDO::getAlarmName, reqVO.getAlarmName())
                .eqIfPresent(AlarmRecordDO::getAlarmLevel, reqVO.getAlarmLevel())
                .betweenIfPresent(AlarmRecordDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmRecordDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmRecordDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(AlarmRecordDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(AlarmRecordDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(AlarmRecordDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(AlarmRecordDO::getDeviceProductId, reqVO.getDeviceProductId())
                .likeIfPresent(AlarmRecordDO::getDeviceProductName, reqVO.getDeviceProductName())
                .eqIfPresent(AlarmRecordDO::getDeviceSpaceId, reqVO.getDeviceSpaceId())
                .eqIfPresent(AlarmRecordDO::getDeviceSpace, reqVO.getDeviceSpace())
                .eqIfPresent(AlarmRecordDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AlarmRecordDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(AlarmRecordDO::getHandlerId, reqVO.getHandlerId())
                .likeIfPresent(AlarmRecordDO::getHandlerName, reqVO.getHandlerName())
                .eqIfPresent(AlarmRecordDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(AlarmRecordDO::getHandleSuggestion, reqVO.getHandleSuggestion())
                .eqIfPresent(AlarmRecordDO::getRuleId, reqVO.getRuleId())
                .eqIfPresent(AlarmRecordDO::getAlarmRule, reqVO.getAlarmRule())
                .eqIfPresent(AlarmRecordDO::getRuleType, reqVO.getRuleType())
                .orderByDesc(AlarmRecordDO::getAlarmTime));
    }

    default List<AlarmRecordDO> selectAllList(AlarmRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmRecordDO>()
                .likeIfPresent(AlarmRecordDO::getAlarmName, reqVO.getAlarmName())
                .eqIfPresent(AlarmRecordDO::getAlarmLevel, reqVO.getAlarmLevel())
                .betweenIfPresent(AlarmRecordDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmRecordDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmRecordDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(AlarmRecordDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(AlarmRecordDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(AlarmRecordDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(AlarmRecordDO::getDeviceProductId, reqVO.getDeviceProductId())
                .likeIfPresent(AlarmRecordDO::getDeviceProductName, reqVO.getDeviceProductName())
                .eqIfPresent(AlarmRecordDO::getDeviceSpaceId, reqVO.getDeviceSpaceId())
                .eqIfPresent(AlarmRecordDO::getDeviceSpace, reqVO.getDeviceSpace())
                .eqIfPresent(AlarmRecordDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AlarmRecordDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(AlarmRecordDO::getHandlerId, reqVO.getHandlerId())
                .likeIfPresent(AlarmRecordDO::getHandlerName, reqVO.getHandlerName())
                .eqIfPresent(AlarmRecordDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(AlarmRecordDO::getHandleSuggestion, reqVO.getHandleSuggestion())
                .eqIfPresent(AlarmRecordDO::getRuleId, reqVO.getRuleId())
                .eqIfPresent(AlarmRecordDO::getAlarmRule, reqVO.getAlarmRule())
                .eqIfPresent(AlarmRecordDO::getRuleType, reqVO.getRuleType())
            .orderByDesc(AlarmRecordDO::getId));
    }

    List<AlarmRecordBimDTO> getRecordListForBim(AlarmRecordPageReqVO reqVO);

    // 新增方法：获取总记录数
    Long countRecordListForBim(AlarmRecordPageReqVO reqVO);

}