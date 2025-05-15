package com.sn.platform.module.building.dal.mysql.meeting;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.meeting.vo.MeetingPageReqVO;
import com.sn.platform.module.building.dal.dataobject.meeting.MeetingDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 会议室信息管理 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface MeetingMapper extends BaseMapperX<MeetingDO> {

    default PageResult<MeetingDO> selectPage(MeetingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MeetingDO>()
                .likeIfPresent(MeetingDO::getName, reqVO.getName())
                .eqIfPresent(MeetingDO::getType, reqVO.getType())
//                .eqIfPresent(MeetingDO::getLocationId, reqVO.getLocationId())
                .eqIfPresent(MeetingDO::getCapacity, reqVO.getCapacity())
                .eqIfPresent(MeetingDO::getAdminDept, reqVO.getAdminDept())
                .eqIfPresent(MeetingDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(MeetingDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MeetingDO::getRemarks, reqVO.getRemarks())
                .eq(MeetingDO::getDeleted, 0)
                .orderByDesc(MeetingDO::getId));
    }

    default List<MeetingDO> selectList(MeetingPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MeetingDO>()
                .likeIfPresent(MeetingDO::getName, reqVO.getName())
                .eqIfPresent(MeetingDO::getType, reqVO.getType())
                .eqIfPresent(MeetingDO::getCapacity, reqVO.getCapacity())
                .eqIfPresent(MeetingDO::getAdminDept, reqVO.getAdminDept())
                .eqIfPresent(MeetingDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(MeetingDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MeetingDO::getRemarks, reqVO.getRemarks())
                .eq(MeetingDO::getDeleted, 0)
                .orderByDesc(MeetingDO::getId));
    }

}