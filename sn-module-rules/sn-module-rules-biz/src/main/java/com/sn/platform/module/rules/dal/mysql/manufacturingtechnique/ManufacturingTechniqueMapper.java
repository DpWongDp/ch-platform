package com.sn.platform.module.rules.dal.mysql.manufacturingtechnique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniquePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * MES生产工艺 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ManufacturingTechniqueMapper extends BaseMapperX<ManufacturingTechniqueDO> {

    default PageResult<ManufacturingTechniqueDO> selectPage(ManufacturingTechniquePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ManufacturingTechniqueDO>()
                .eqIfPresent(ManufacturingTechniqueDO::getCode, reqVO.getCode())
                .likeIfPresent(ManufacturingTechniqueDO::getName, reqVO.getName())
                .eqIfPresent(ManufacturingTechniqueDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(ManufacturingTechniqueDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(ManufacturingTechniqueDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(ManufacturingTechniqueDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(ManufacturingTechniqueDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(ManufacturingTechniqueDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(ManufacturingTechniqueDO::getPlanDetailStatus, reqVO.getPlanDetailStatus())
                .eqIfPresent(ManufacturingTechniqueDO::getSeatCode, reqVO.getSeatCode())
                .eqIfPresent(ManufacturingTechniqueDO::getPipeCode, reqVO.getPipeCode())
                .eqIfPresent(ManufacturingTechniqueDO::getPipeJointCode, reqVO.getPipeJointCode())
                .eqIfPresent(ManufacturingTechniqueDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(ManufacturingTechniqueDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .likeIfPresent(ManufacturingTechniqueDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .eqIfPresent(ManufacturingTechniqueDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(ManufacturingTechniqueDO::getAttributeCode, reqVO.getAttributeCode())
                .likeIfPresent(ManufacturingTechniqueDO::getAttributeName, reqVO.getAttributeName())
                .eqIfPresent(ManufacturingTechniqueDO::getDeviceDataType, reqVO.getDeviceDataType())
                .eqIfPresent(ManufacturingTechniqueDO::getUnit, reqVO.getUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getAttribute, reqVO.getAttribute())
                .betweenIfPresent(ManufacturingTechniqueDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(ManufacturingTechniqueDO::getCycle, reqVO.getCycle())
                .likeIfPresent(ManufacturingTechniqueDO::getRespUserName, reqVO.getRespUserName())
                .eqIfPresent(ManufacturingTechniqueDO::getResponsibleDept, reqVO.getResponsibleDept())
                .eqIfPresent(ManufacturingTechniqueDO::getVolume, reqVO.getVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getVolumeType, reqVO.getVolumeType())
                .eqIfPresent(ManufacturingTechniqueDO::getMainVolumeFlag, reqVO.getMainVolumeFlag())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolume, reqVO.getFeedbackVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolumeUnit, reqVO.getFeedbackVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolumeType, reqVO.getFeedbackVolumeType())
                .betweenIfPresent(ManufacturingTechniqueDO::getFeedbackTime, reqVO.getFeedbackTime())
                .likeIfPresent(ManufacturingTechniqueDO::getFeedbackUserName, reqVO.getFeedbackUserName())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolume, reqVO.getLeftVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolumeUnit, reqVO.getLeftVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolumeType, reqVO.getLeftVolumeType())
                .orderByDesc(ManufacturingTechniqueDO::getId));
    }

    default List<ManufacturingTechniqueDO> selectList(ManufacturingTechniqueExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ManufacturingTechniqueDO>()
                .eqIfPresent(ManufacturingTechniqueDO::getCode, reqVO.getCode())
                .likeIfPresent(ManufacturingTechniqueDO::getName, reqVO.getName())
                .eqIfPresent(ManufacturingTechniqueDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(ManufacturingTechniqueDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(ManufacturingTechniqueDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(ManufacturingTechniqueDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(ManufacturingTechniqueDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(ManufacturingTechniqueDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(ManufacturingTechniqueDO::getPlanDetailStatus, reqVO.getPlanDetailStatus())
                .eqIfPresent(ManufacturingTechniqueDO::getSeatCode, reqVO.getSeatCode())
                .eqIfPresent(ManufacturingTechniqueDO::getPipeCode, reqVO.getPipeCode())
                .eqIfPresent(ManufacturingTechniqueDO::getPipeJointCode, reqVO.getPipeJointCode())
                .eqIfPresent(ManufacturingTechniqueDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(ManufacturingTechniqueDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .likeIfPresent(ManufacturingTechniqueDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .eqIfPresent(ManufacturingTechniqueDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(ManufacturingTechniqueDO::getAttributeCode, reqVO.getAttributeCode())
                .likeIfPresent(ManufacturingTechniqueDO::getAttributeName, reqVO.getAttributeName())
                .eqIfPresent(ManufacturingTechniqueDO::getDeviceDataType, reqVO.getDeviceDataType())
                .eqIfPresent(ManufacturingTechniqueDO::getUnit, reqVO.getUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getAttribute, reqVO.getAttribute())
                .betweenIfPresent(ManufacturingTechniqueDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(ManufacturingTechniqueDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(ManufacturingTechniqueDO::getCycle, reqVO.getCycle())
                .likeIfPresent(ManufacturingTechniqueDO::getRespUserName, reqVO.getRespUserName())
                .eqIfPresent(ManufacturingTechniqueDO::getResponsibleDept, reqVO.getResponsibleDept())
                .eqIfPresent(ManufacturingTechniqueDO::getVolume, reqVO.getVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getVolumeType, reqVO.getVolumeType())
                .eqIfPresent(ManufacturingTechniqueDO::getMainVolumeFlag, reqVO.getMainVolumeFlag())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolume, reqVO.getFeedbackVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolumeUnit, reqVO.getFeedbackVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getFeedbackVolumeType, reqVO.getFeedbackVolumeType())
                .betweenIfPresent(ManufacturingTechniqueDO::getFeedbackTime, reqVO.getFeedbackTime())
                .likeIfPresent(ManufacturingTechniqueDO::getFeedbackUserName, reqVO.getFeedbackUserName())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolume, reqVO.getLeftVolume())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolumeUnit, reqVO.getLeftVolumeUnit())
                .eqIfPresent(ManufacturingTechniqueDO::getLeftVolumeType, reqVO.getLeftVolumeType())
                .orderByDesc(ManufacturingTechniqueDO::getId));
    }

}
