package com.sn.platform.module.security.dal.mysql.alarmorder;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.*;

/**
 * 告警工单 Mapper
 *
 * @author 京广超管
 */
@Mapper
public interface AlarmOrderMapper extends BaseMapperX<AlarmOrderDO> {

    default PageResult<AlarmOrderDO> selectPage(AlarmOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmOrderDO>()
                .eqIfPresent(AlarmOrderDO::getAlarmRecordId, reqVO.getAlarmRecordId())
                .likeIfPresent(AlarmOrderDO::getName, reqVO.getName())
                .eqIfPresent(AlarmOrderDO::getCode, reqVO.getCode())
                .eqIfPresent(AlarmOrderDO::getContent, reqVO.getContent())
                .eqIfPresent(AlarmOrderDO::getHandlerId, reqVO.getHandlerId())
                .likeIfPresent(AlarmOrderDO::getHandlerName, reqVO.getHandlerName())
                .eqIfPresent(AlarmOrderDO::getHandlerMobile, reqVO.getHandlerMobile())
                .eqIfPresent(AlarmOrderDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(AlarmOrderDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(AlarmOrderDO::getState, reqVO.getState())
                .eqIfPresent(AlarmOrderDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmOrderDO::getCreateTime));
    }

    default List<AlarmOrderDO> selectAllList(AlarmOrderPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmOrderDO>()
                .eqIfPresent(AlarmOrderDO::getAlarmRecordId, reqVO.getAlarmRecordId())
                .likeIfPresent(AlarmOrderDO::getName, reqVO.getName())
                .eqIfPresent(AlarmOrderDO::getCode, reqVO.getCode())
                .eqIfPresent(AlarmOrderDO::getContent, reqVO.getContent())
                .eqIfPresent(AlarmOrderDO::getHandlerId, reqVO.getHandlerId())
                .likeIfPresent(AlarmOrderDO::getHandlerName, reqVO.getHandlerName())
                .eqIfPresent(AlarmOrderDO::getHandlerMobile, reqVO.getHandlerMobile())
                .eqIfPresent(AlarmOrderDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(AlarmOrderDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(AlarmOrderDO::getState, reqVO.getState())
                .eqIfPresent(AlarmOrderDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmOrderDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(AlarmOrderDO::getId));
    }

    List<AlarmOrderDO> selectUnfinishedOrder();

}