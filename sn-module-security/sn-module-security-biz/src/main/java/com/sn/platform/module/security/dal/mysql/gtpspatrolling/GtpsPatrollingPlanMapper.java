package com.sn.platform.module.security.dal.mysql.gtpspatrolling;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingPlanPageReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPersonDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanTimeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GtpsPatrollingPlanMapper extends BaseMapperX<GtpsPatrollingPlanDO> {
    default PageResult<GtpsPatrollingPlanDO> selectPage(GtpsPatrollingPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GtpsPatrollingPlanDO>()
                .likeIfPresent(GtpsPatrollingPlanDO::getPlanName, reqVO.getPlanName())
                .betweenIfPresent(GtpsPatrollingPlanDO::getBeginDate, reqVO.getBeginDateQuery())
                .betweenIfPresent(GtpsPatrollingPlanDO::getEndDate, reqVO.getEndDateQuery())
                .eqIfPresent(GtpsPatrollingPlanDO::getRouteId, reqVO.getRouteId())
                .likeIfPresent(GtpsPatrollingPlanDO::getRouteName, reqVO.getRouteName())
                .eqIfPresent(GtpsPatrollingPlanDO::getCycle, reqVO.getCycle())
                .eqIfPresent(GtpsPatrollingPlanDO::getCycleContent, reqVO.getCycleContent())
                .eqIfPresent(GtpsPatrollingPlanDO::getIsPermanent, reqVO.getIsPermanent())
                .eqIfPresent(GtpsPatrollingPlanDO::getRemark, reqVO.getRemark())
                .orderByDesc(GtpsPatrollingPlanDO::getId));
    }
    void insertPerson(@Param("gtpsPatrollingPerson") GtpsPatrollingPersonDO gtpsPatrollingPerson, @Param("planId") String planId);

    void insertPlanTime(@Param("gtpsPatrollingPlanTime") GtpsPatrollingPlanTimeDO gtpsPatrollingPlanTime, @Param("planId") String planId);
}
