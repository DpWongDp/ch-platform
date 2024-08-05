package com.sn.platform.module.event.dal.mysql.eventtohik;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikPageReqVO;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 事件类型-海康事件编码映射 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface EventToHikMapper extends BaseMapperX<EventToHikDO> {

    default PageResult<EventToHikDO> selectPage(EventToHikPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EventToHikDO>()
                .eqIfPresent(EventToHikDO::getCode, reqVO.getCode())
                .eqIfPresent(EventToHikDO::getHikCode, reqVO.getHikCode())
                .eqIfPresent(EventToHikDO::getDescription, reqVO.getDescription())
                .eqIfPresent(EventToHikDO::getChangeType, reqVO.getChangeType())
                .eqIfPresent(EventToHikDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventToHikDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(EventToHikDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventToHikDO::getIsReceive, reqVO.getIsReceive())
                .betweenIfPresent(EventToHikDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventToHikDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(EventToHikDO::getId));
    }

    default List<EventToHikDO> selectList(EventToHikExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EventToHikDO>()
                .eqIfPresent(EventToHikDO::getCode, reqVO.getCode())
                .eqIfPresent(EventToHikDO::getHikCode, reqVO.getHikCode())
                .eqIfPresent(EventToHikDO::getIsReceive, reqVO.getIsReceive())
                .eqIfPresent(EventToHikDO::getDescription, reqVO.getDescription())
                .eqIfPresent(EventToHikDO::getChangeType, reqVO.getChangeType())
                .eqIfPresent(EventToHikDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventToHikDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(EventToHikDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(EventToHikDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventToHikDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(EventToHikDO::getId));
    }

}
