package com.sn.platform.module.visitor.dal.mysql.appointment;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.visitor.dal.dataobject.appointment.AppointmentDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.*;

/**
 * 访客预约 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface AppointmentMapper extends BaseMapperX<AppointmentDO> {

    default PageResult<AppointmentDO> selectPage(AppointmentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AppointmentDO>()
                .eqIfPresent(AppointmentDO::getCode, reqVO.getCode())
                .likeIfPresent(AppointmentDO::getName, reqVO.getName())
                .eqIfPresent(AppointmentDO::getPhone, reqVO.getPhone())
                .eqIfPresent(AppointmentDO::getCompany, reqVO.getCompany())
                .eqIfPresent(AppointmentDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(AppointmentDO::getQrcodeUrl, reqVO.getQrcodeUrl())
                .eqIfPresent(AppointmentDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(AppointmentDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(AppointmentDO::getLicenseNumber, reqVO.getLicenseNumber())
                .eqIfPresent(AppointmentDO::getFollowQuality, reqVO.getFollowQuality())
                .likeIfPresent(AppointmentDO::getPassivityName, reqVO.getPassivityName())
                .eqIfPresent(AppointmentDO::getPassivityPhone, reqVO.getPassivityPhone())
                .eqIfPresent(AppointmentDO::getReasonType, reqVO.getReasonType())
                .eqIfPresent(AppointmentDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(AppointmentDO::getPassivityTime, reqVO.getPassivityTime())
                .eqIfPresent(AppointmentDO::getState, reqVO.getState())
                .eqIfPresent(AppointmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(AppointmentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AppointmentDO::getId));
    }

    default List<AppointmentDO> selectAllList(AppointmentPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AppointmentDO>()
                .eqIfPresent(AppointmentDO::getCode, reqVO.getCode())
                .likeIfPresent(AppointmentDO::getName, reqVO.getName())
                .eqIfPresent(AppointmentDO::getPhone, reqVO.getPhone())
                .eqIfPresent(AppointmentDO::getCompany, reqVO.getCompany())
                .eqIfPresent(AppointmentDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(AppointmentDO::getQrcodeUrl, reqVO.getQrcodeUrl())
                .eqIfPresent(AppointmentDO::getCertificateType, reqVO.getCertificateType())
                .eqIfPresent(AppointmentDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(AppointmentDO::getLicenseNumber, reqVO.getLicenseNumber())
                .eqIfPresent(AppointmentDO::getFollowQuality, reqVO.getFollowQuality())
                .likeIfPresent(AppointmentDO::getPassivityName, reqVO.getPassivityName())
                .eqIfPresent(AppointmentDO::getPassivityPhone, reqVO.getPassivityPhone())
                .eqIfPresent(AppointmentDO::getReasonType, reqVO.getReasonType())
                .eqIfPresent(AppointmentDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(AppointmentDO::getPassivityTime, reqVO.getPassivityTime())
                .eqIfPresent(AppointmentDO::getState, reqVO.getState())
                .eqIfPresent(AppointmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(AppointmentDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(AppointmentDO::getId));
    }

}