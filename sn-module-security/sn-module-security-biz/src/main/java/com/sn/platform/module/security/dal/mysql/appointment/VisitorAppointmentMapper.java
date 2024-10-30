package com.sn.platform.module.security.dal.mysql.appointment;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 访客预约 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface VisitorAppointmentMapper extends BaseMapperX<VisitorAppointmentDO> {

    default PageResult<VisitorAppointmentDO> selectPage(VisitorAppointmentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitorAppointmentDO>()
                .eqIfPresent(VisitorAppointmentDO::getCode, reqVO.getCode())
                .likeIfPresent(VisitorAppointmentDO::getName, reqVO.getName())
                .eqIfPresent(VisitorAppointmentDO::getPhone, reqVO.getPhone())
                .eqIfPresent(VisitorAppointmentDO::getCompany, reqVO.getCompany())
                .eqIfPresent(VisitorAppointmentDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(VisitorAppointmentDO::getQrcodeUrl, reqVO.getQrcodeUrl())
                .eqIfPresent(VisitorAppointmentDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(VisitorAppointmentDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(VisitorAppointmentDO::getLicenseNumber, reqVO.getLicenseNumber())
                .eqIfPresent(VisitorAppointmentDO::getFollowQuality, reqVO.getFollowQuality())
                .likeIfPresent(VisitorAppointmentDO::getPassivityName, reqVO.getPassivityName())
                .eqIfPresent(VisitorAppointmentDO::getPassivityPhone, reqVO.getPassivityPhone())
                .eqIfPresent(VisitorAppointmentDO::getReasonType, reqVO.getReasonType())
                .eqIfPresent(VisitorAppointmentDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(VisitorAppointmentDO::getPassivityTime, reqVO.getPassivityTime())
                .eqIfPresent(VisitorAppointmentDO::getState, reqVO.getState())
                .eqIfPresent(VisitorAppointmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(VisitorAppointmentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VisitorAppointmentDO::getId));
    }

    default List<VisitorAppointmentDO> selectAllList(VisitorAppointmentPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VisitorAppointmentDO>()
                .eqIfPresent(VisitorAppointmentDO::getCode, reqVO.getCode())
                .likeIfPresent(VisitorAppointmentDO::getName, reqVO.getName())
                .eqIfPresent(VisitorAppointmentDO::getPhone, reqVO.getPhone())
                .eqIfPresent(VisitorAppointmentDO::getCompany, reqVO.getCompany())
                .eqIfPresent(VisitorAppointmentDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(VisitorAppointmentDO::getQrcodeUrl, reqVO.getQrcodeUrl())
                .eqIfPresent(VisitorAppointmentDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(VisitorAppointmentDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(VisitorAppointmentDO::getLicenseNumber, reqVO.getLicenseNumber())
                .eqIfPresent(VisitorAppointmentDO::getFollowQuality, reqVO.getFollowQuality())
                .likeIfPresent(VisitorAppointmentDO::getPassivityName, reqVO.getPassivityName())
                .eqIfPresent(VisitorAppointmentDO::getPassivityPhone, reqVO.getPassivityPhone())
                .eqIfPresent(VisitorAppointmentDO::getReasonType, reqVO.getReasonType())
                .eqIfPresent(VisitorAppointmentDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(VisitorAppointmentDO::getPassivityTime, reqVO.getPassivityTime())
                .eqIfPresent(VisitorAppointmentDO::getState, reqVO.getState())
                .eqIfPresent(VisitorAppointmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(VisitorAppointmentDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(VisitorAppointmentDO::getId));
    }

}