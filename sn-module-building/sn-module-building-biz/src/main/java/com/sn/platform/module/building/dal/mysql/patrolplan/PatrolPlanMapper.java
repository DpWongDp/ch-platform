package com.sn.platform.module.building.dal.mysql.patrolplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplan.PatrolPlanDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产巡更计划 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface PatrolPlanMapper extends BaseMapperX<PatrolPlanDO> {

    default PageResult<PatrolPlanDO> selectPage(PatrolPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolPlanDO>()
                .likeIfPresent(PatrolPlanDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(PatrolPlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(PatrolPlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(PatrolPlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .eqIfPresent(PatrolPlanDO::getPatrolCycle, reqVO.getPatrolCycle())
                .betweenIfPresent(PatrolPlanDO::getPeriodOrderTime, reqVO.getPeriodOrderTime())
                .eqIfPresent(PatrolPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PatrolPlanDO::getCycleValue, reqVO.getCycleValue())
                .eqIfPresent(PatrolPlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(PatrolPlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolPlanDO::getId));
    }

}