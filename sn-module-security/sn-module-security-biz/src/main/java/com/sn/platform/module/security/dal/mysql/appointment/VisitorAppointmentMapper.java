package com.sn.platform.module.security.dal.mysql.appointment;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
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
                .orderByDesc(VisitorAppointmentDO::getPassivityTime));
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

    /**
     * 批量更新状态为 NOT_VISITED 的方法
     *
     * @param currentState 当前状态，通常为 APPOINTMENT
     * @param newState     新状态，通常为 NOT_VISITED
     * @param currentTime  当前时间，用于比较 passivityTime
     * @return 更新的记录数
     */
    default int expireAppointments(Integer currentState, Integer newState, LocalDateTime currentTime) {
        LambdaQueryWrapper<VisitorAppointmentDO> lqw = Wrappers.lambdaQuery();
        // 修改条件
        lqw.eq(VisitorAppointmentDO::getState, currentState)
                .lt(VisitorAppointmentDO::getPassivityTime, currentTime);
        VisitorAppointmentDO appointmentDO = new VisitorAppointmentDO();
        // 改状态为未到访
        appointmentDO.setState(newState);
        return this.update(appointmentDO, lqw);
    }
}