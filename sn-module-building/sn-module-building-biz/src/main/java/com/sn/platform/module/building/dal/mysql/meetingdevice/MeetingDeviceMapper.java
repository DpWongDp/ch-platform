package com.sn.platform.module.building.dal.mysql.meetingdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDevicePageReqVO;
import com.sn.platform.module.building.dal.dataobject.meetingdevice.MeetingDeviceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会议室设备绑定关系 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface MeetingDeviceMapper extends BaseMapperX<MeetingDeviceDO> {

    default PageResult<MeetingDeviceDO> selectPage(MeetingDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MeetingDeviceDO>()
                .eqIfPresent(MeetingDeviceDO::getMeetingId, reqVO.getMeetingId())
                .eqIfPresent(MeetingDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(MeetingDeviceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MeetingDeviceDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(MeetingDeviceDO::getId));
    }

}