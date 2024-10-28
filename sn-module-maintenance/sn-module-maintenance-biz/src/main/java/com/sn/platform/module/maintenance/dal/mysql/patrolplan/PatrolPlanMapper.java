package com.sn.platform.module.maintenance.dal.mysql.patrolplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 巡检计划 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolPlanMapper extends BaseMapperX<PatrolPlanDO> {

    default PageResult<PatrolPlanDO> selectPage(PatrolPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolPlanDO>()
                .likeIfPresent(PatrolPlanDO::getPatrolName, reqVO.getPatrolName())
                .eqIfPresent(PatrolPlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(PatrolPlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(PatrolPlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .betweenIfPresent(PatrolPlanDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(PatrolPlanDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(PatrolPlanDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(PatrolPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PatrolPlanDO::getPatrolUserId, reqVO.getPatrolUserId())
                .eqIfPresent(PatrolPlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(PatrolPlanDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(PatrolPlanDO::getPatrolUserName, reqVO.getPatrolUserName())
                .eqIfPresent(PatrolPlanDO::getDispatchStatus, reqVO.getDispatchStatus())
                .orderByDesc(PatrolPlanDO::getId));
    }

    default List<PatrolPlanDO> selectList(PatrolPlanExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolPlanDO>()
                .likeIfPresent(PatrolPlanDO::getPatrolName, reqVO.getPatrolName())
                .eqIfPresent(PatrolPlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(PatrolPlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(PatrolPlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .betweenIfPresent(PatrolPlanDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(PatrolPlanDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(PatrolPlanDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(PatrolPlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PatrolPlanDO::getPatrolUserId, reqVO.getPatrolUserId())
                .eqIfPresent(PatrolPlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(PatrolPlanDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(PatrolPlanDO::getPatrolUserName, reqVO.getPatrolUserName())
                .eqIfPresent(PatrolPlanDO::getDispatchStatus, reqVO.getDispatchStatus())
                .orderByDesc(PatrolPlanDO::getId));
    }

    /**
     * 查询所有租户下的巡检计划
     * @param now 标准时间(大部分情况是当前时间)
     * @return 所有在有效期内且已启动的巡检计划
     */
    @TenantIgnore
    default List<PatrolPlanDO> selectList(LocalDateTime now){
        return selectList(new LambdaQueryWrapperX<PatrolPlanDO>()
                .eqIfPresent(PatrolPlanDO::getStatus,1)
                .leIfPresent(PatrolPlanDO::getPeriodStartTime, now)
                .geIfPresent(PatrolPlanDO::getPeriodEndTime,now));
    }

}
