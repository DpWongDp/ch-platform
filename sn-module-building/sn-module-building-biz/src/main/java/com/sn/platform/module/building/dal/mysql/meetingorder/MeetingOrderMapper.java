package com.sn.platform.module.building.dal.mysql.meetingorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderPageReqVO;
import com.sn.platform.module.building.dal.dataobject.meetingorder.MeetingOrderDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 会议室预约 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface MeetingOrderMapper extends BaseMapperX<MeetingOrderDO> {

    default PageResult<MeetingOrderDO> selectPage(MeetingOrderPageReqVO reqVO) {
        LambdaQueryWrapperX<MeetingOrderDO> wrapper = new LambdaQueryWrapperX<MeetingOrderDO>()
                .eqIfPresent(MeetingOrderDO::getMeetingId, reqVO.getMeetingId())
                .likeIfPresent(MeetingOrderDO::getTheme, reqVO.getTheme())
                .eqIfPresent(MeetingOrderDO::getPeopleNum, reqVO.getPeopleNum())
                .likeIfPresent(MeetingOrderDO::getHostPersonName, reqVO.getHostPersonName())
                .eqIfPresent(MeetingOrderDO::getAppointmentPersonId, reqVO.getAppointmentPersonId())
                .betweenIfPresent(MeetingOrderDO::getApplyTime, reqVO.getApplyTime())
                .betweenIfPresent(MeetingOrderDO::getAppointmentDate, reqVO.getAppointmentDate())
                .eqIfPresent(MeetingOrderDO::getAppointmentStatus, reqVO.getAppointmentStatus())
                .betweenIfPresent(MeetingOrderDO::getMeetingTime, reqVO.getMeetingTime())
                .eqIfPresent(MeetingOrderDO::getMeetingFiles, reqVO.getMeetingFiles())
                .betweenIfPresent(MeetingOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MeetingOrderDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(MeetingOrderDO::getReviewId, reqVO.getReviewId())
                .betweenIfPresent(MeetingOrderDO::getReviewTime, reqVO.getReviewTime())
                .eqIfPresent(MeetingOrderDO::getMobile, reqVO.getMobile())
                .eqIfPresent(MeetingOrderDO::getMeetingPeople, reqVO.getMeetingPeople())
                .eqIfPresent(MeetingOrderDO::getMeetingDetail, reqVO.getMeetingDetail())
                .orderByDesc(MeetingOrderDO::getId);

        // 添加时间重叠查询条件
        if (reqVO.getStartTime() != null && reqVO.getStartTime().length > 0) {
            Date start = reqVO.getStartTime()[0];
            Date end = reqVO.getStartTime()[1];
            wrapper.apply("(start_time BETWEEN {0} AND {1} OR end_time BETWEEN {0} AND {1} OR (start_time <= {0} AND end_time >= {1}))",
                    start, end);
        }

        return selectPage(reqVO, wrapper);
    }

    default List<MeetingOrderDO> selectList(MeetingOrderPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MeetingOrderDO>()
                .eqIfPresent(MeetingOrderDO::getMeetingId, reqVO.getMeetingId())
                .likeIfPresent(MeetingOrderDO::getTheme, reqVO.getTheme())
                .eqIfPresent(MeetingOrderDO::getPeopleNum, reqVO.getPeopleNum())
                .likeIfPresent(MeetingOrderDO::getHostPersonName, reqVO.getHostPersonName())
                .eqIfPresent(MeetingOrderDO::getAppointmentPersonId, reqVO.getAppointmentPersonId())
                .betweenIfPresent(MeetingOrderDO::getApplyTime, reqVO.getApplyTime())
                .betweenIfPresent(MeetingOrderDO::getAppointmentDate, reqVO.getAppointmentDate())
//                .betweenIfPresent(MeetingOrderDO::getStartTime, reqVO.getStartTime())
//                .betweenIfPresent(MeetingOrderDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(MeetingOrderDO::getAppointmentStatus, reqVO.getAppointmentStatus())
                .betweenIfPresent(MeetingOrderDO::getMeetingTime, reqVO.getMeetingTime())
                .eqIfPresent(MeetingOrderDO::getMeetingFiles, reqVO.getMeetingFiles())
                .betweenIfPresent(MeetingOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MeetingOrderDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(MeetingOrderDO::getReviewId, reqVO.getReviewId())
                .betweenIfPresent(MeetingOrderDO::getReviewTime, reqVO.getReviewTime())
                .eqIfPresent(MeetingOrderDO::getMobile, reqVO.getMobile())
                .eqIfPresent(MeetingOrderDO::getMeetingPeople, reqVO.getMeetingPeople())
                .eqIfPresent(MeetingOrderDO::getMeetingDetail, reqVO.getMeetingDetail())
                .orderByDesc(MeetingOrderDO::getId));
    }

}