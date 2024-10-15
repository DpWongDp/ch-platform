package com.sn.platform.module.visitor.dal.mysql.appointmentfollow;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.visitor.dal.dataobject.appointmentfollow.AppointmentFollowDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.*;

/**
 * 预约随访人员 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface AppointmentFollowMapper extends BaseMapperX<AppointmentFollowDO> {

    default PageResult<AppointmentFollowDO> selectPage(AppointmentFollowPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AppointmentFollowDO>()
                .eqIfPresent(AppointmentFollowDO::getAppointmentId, reqVO.getAppointmentId())
                .likeIfPresent(AppointmentFollowDO::getName, reqVO.getName())
                .eqIfPresent(AppointmentFollowDO::getPhone, reqVO.getPhone())
                .eqIfPresent(AppointmentFollowDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(AppointmentFollowDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(AppointmentFollowDO::getCertificateCode, reqVO.getCertificateCode())
                .betweenIfPresent(AppointmentFollowDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AppointmentFollowDO::getId));
    }

    default List<AppointmentFollowDO> selectAllList(AppointmentFollowPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AppointmentFollowDO>()
                .eqIfPresent(AppointmentFollowDO::getAppointmentId, reqVO.getAppointmentId())
                .likeIfPresent(AppointmentFollowDO::getName, reqVO.getName())
                .eqIfPresent(AppointmentFollowDO::getPhone, reqVO.getPhone())
                .eqIfPresent(AppointmentFollowDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(AppointmentFollowDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(AppointmentFollowDO::getCertificateCode, reqVO.getCertificateCode())
                .betweenIfPresent(AppointmentFollowDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(AppointmentFollowDO::getId));
    }

}