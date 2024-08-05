package com.sn.platform.module.rules.dal.mysql.technique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniquePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueMapper extends BaseMapperX<TechniqueDO> {

    default PageResult<TechniqueDO> selectPage(TechniquePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TechniqueDO>()
                .eqIfPresent(TechniqueDO::getCode, reqVO.getCode())
                .likeIfPresent(TechniqueDO::getName, reqVO.getName())
                .eqIfPresent(TechniqueDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(TechniqueDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(TechniqueDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(TechniqueDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(TechniqueDO::getPlanDetailStatus, reqVO.getPlanDetailStatus())
                .eqIfPresent(TechniqueDO::getSeatCode, reqVO.getSeatCode())
                .eqIfPresent(TechniqueDO::getPipeCode, reqVO.getPipeCode())
                .eqIfPresent(TechniqueDO::getPipeJointCode, reqVO.getPipeJointCode())
                .eqIfPresent(TechniqueDO::getProjectTechnology, reqVO.getProjectTechnology())
                .likeIfPresent(TechniqueDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .betweenIfPresent(TechniqueDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(TechniqueDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(TechniqueDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(TechniqueDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(TechniqueDO::getCycle, reqVO.getCycle())
                .likeIfPresent(TechniqueDO::getRespUserName, reqVO.getRespUserName())
                .eqIfPresent(TechniqueDO::getResponsibleDept, reqVO.getResponsibleDept())
                .eqIfPresent(TechniqueDO::getMainVolumeFlag, reqVO.getMainVolumeFlag())
                .eqIfPresent(TechniqueDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .orderByDesc(TechniqueDO::getId));
    }

    default List<TechniqueDO> selectList(TechniqueExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TechniqueDO>()
                .eqIfPresent(TechniqueDO::getCode, reqVO.getCode())
                .likeIfPresent(TechniqueDO::getName, reqVO.getName())
                .eqIfPresent(TechniqueDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(TechniqueDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(TechniqueDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(TechniqueDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(TechniqueDO::getPlanDetailStatus, reqVO.getPlanDetailStatus())
                .eqIfPresent(TechniqueDO::getSeatCode, reqVO.getSeatCode())
                .eqIfPresent(TechniqueDO::getPipeCode, reqVO.getPipeCode())
                .eqIfPresent(TechniqueDO::getPipeJointCode, reqVO.getPipeJointCode())
                .eqIfPresent(TechniqueDO::getProjectTechnology, reqVO.getProjectTechnology())
                .likeIfPresent(TechniqueDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .betweenIfPresent(TechniqueDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(TechniqueDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(TechniqueDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(TechniqueDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(TechniqueDO::getCycle, reqVO.getCycle())
                .likeIfPresent(TechniqueDO::getRespUserName, reqVO.getRespUserName())
                .eqIfPresent(TechniqueDO::getResponsibleDept, reqVO.getResponsibleDept())
                .eqIfPresent(TechniqueDO::getMainVolumeFlag, reqVO.getMainVolumeFlag())
                .eqIfPresent(TechniqueDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .orderByDesc(TechniqueDO::getId));
    }

}
