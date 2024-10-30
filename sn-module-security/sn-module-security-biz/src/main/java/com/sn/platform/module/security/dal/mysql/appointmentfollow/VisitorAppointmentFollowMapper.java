package com.sn.platform.module.security.dal.mysql.appointmentfollow;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowPageReqVO;
import com.sn.platform.module.security.dal.dataobject.appointmentfollow.VisitorAppointmentFollowDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 预约随访人员 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface VisitorAppointmentFollowMapper extends BaseMapperX<VisitorAppointmentFollowDO> {

    default PageResult<VisitorAppointmentFollowDO> selectPage(VisitorAppointmentFollowPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitorAppointmentFollowDO>()
                .eqIfPresent(VisitorAppointmentFollowDO::getAppointmentId, reqVO.getAppointmentId())
                .likeIfPresent(VisitorAppointmentFollowDO::getName, reqVO.getName())
                .eqIfPresent(VisitorAppointmentFollowDO::getPhone, reqVO.getPhone())
                .eqIfPresent(VisitorAppointmentFollowDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(VisitorAppointmentFollowDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(VisitorAppointmentFollowDO::getCertificateCode, reqVO.getCertificateCode())
                .betweenIfPresent(VisitorAppointmentFollowDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VisitorAppointmentFollowDO::getId));
    }

    default List<VisitorAppointmentFollowDO> selectAllList(VisitorAppointmentFollowPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VisitorAppointmentFollowDO>()
                .eqIfPresent(VisitorAppointmentFollowDO::getAppointmentId, reqVO.getAppointmentId())
                .likeIfPresent(VisitorAppointmentFollowDO::getName, reqVO.getName())
                .eqIfPresent(VisitorAppointmentFollowDO::getPhone, reqVO.getPhone())
                .eqIfPresent(VisitorAppointmentFollowDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(VisitorAppointmentFollowDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(VisitorAppointmentFollowDO::getCertificateCode, reqVO.getCertificateCode())
                .betweenIfPresent(VisitorAppointmentFollowDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(VisitorAppointmentFollowDO::getId));
    }

}