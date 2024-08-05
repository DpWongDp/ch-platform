package com.sn.platform.module.emergency.dal.mysql.drillplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanExportReqVO;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急演练计划管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface DrillPlanMapper extends BaseMapperX<DrillPlanDO> {

    default PageResult<DrillPlanDO> selectPage(DrillPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrillPlanDO>()
                .likeIfPresent(DrillPlanDO::getEmergencyDrilName, reqVO.getEmergencyDrilName())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilType, reqVO.getEmergencyDrilType())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilFrequencyType, reqVO.getEmergencyDrilFrequencyType())
                .betweenIfPresent(DrillPlanDO::getEmergencyDrilTime, reqVO.getEmergencyDrilTime())
                .eqIfPresent(DrillPlanDO::getEmergencyProposalType, reqVO.getEmergencyProposalType())
                .eqIfPresent(DrillPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DrillPlanDO::getDepartmentId, reqVO.getDepartmentId())
                .eqIfPresent(DrillPlanDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilProject, reqVO.getEmergencyDrilProject())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilWay, reqVO.getEmergencyDrilWay())
                .eqIfPresent(DrillPlanDO::getEmergencyProposalId, reqVO.getEmergencyProposalId())
                .eqIfPresent(DrillPlanDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(DrillPlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DrillPlanDO::getId));
    }

    default List<DrillPlanDO> selectList(DrillPlanExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DrillPlanDO>()
                .likeIfPresent(DrillPlanDO::getEmergencyDrilName, reqVO.getEmergencyDrilName())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilType, reqVO.getEmergencyDrilType())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilFrequencyType, reqVO.getEmergencyDrilFrequencyType())
                .betweenIfPresent(DrillPlanDO::getEmergencyDrilTime, reqVO.getEmergencyDrilTime())
                .eqIfPresent(DrillPlanDO::getEmergencyProposalType, reqVO.getEmergencyProposalType())
                .eqIfPresent(DrillPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DrillPlanDO::getDepartmentId, reqVO.getDepartmentId())
                .eqIfPresent(DrillPlanDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilProject, reqVO.getEmergencyDrilProject())
                .eqIfPresent(DrillPlanDO::getEmergencyDrilWay, reqVO.getEmergencyDrilWay())
                .eqIfPresent(DrillPlanDO::getEmergencyProposalId, reqVO.getEmergencyProposalId())
                .eqIfPresent(DrillPlanDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(DrillPlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DrillPlanDO::getId));
    }

}
