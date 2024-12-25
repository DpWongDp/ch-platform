package com.sn.platform.module.building.dal.mysql.checkplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanPageReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplan.CheckPlanDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 盘点计划 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface CheckPlanMapper extends BaseMapperX<CheckPlanDO> {

    default PageResult<CheckPlanDO> selectPage(CheckPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckPlanDO>()
                .likeIfPresent(CheckPlanDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(CheckPlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(CheckPlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(CheckPlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .eqIfPresent(CheckPlanDO::getPatrolCycle, reqVO.getPatrolCycle())
                .betweenIfPresent(CheckPlanDO::getPeriodOrderTime, reqVO.getPeriodOrderTime())
                .betweenIfPresent(CheckPlanDO::getProduceOrderTime, reqVO.getProduceOrderTime())
                .eqIfPresent(CheckPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CheckPlanDO::getPatrolStatus, reqVO.getPatrolStatus())
                .eqIfPresent(CheckPlanDO::getPlanUserId, reqVO.getPlanUserId())
                .eqIfPresent(CheckPlanDO::getCycleValue, reqVO.getCycleValue())
                .eqIfPresent(CheckPlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(CheckPlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckPlanDO::getId));
    }

}