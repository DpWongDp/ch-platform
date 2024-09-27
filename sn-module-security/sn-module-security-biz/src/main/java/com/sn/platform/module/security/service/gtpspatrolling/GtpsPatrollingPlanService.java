package com.sn.platform.module.security.service.gtpspatrolling;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingPlanPageReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.PageModel;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPersonDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanTimeDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;

import java.util.List;

public interface GtpsPatrollingPlanService{

    /**
     * 分页查询所有巡更计划
     * @param gtpsPatrollingPlan
     * @return
     */
    PageResult<GtpsPatrollingPlanDO> findListByPage(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan);

    List<GtpsPatrollingPlanDO> findList(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan);

    /**
     * 通过ID查询
     * @param id
     * @return
     */
    GtpsPatrollingRouteDO getById(String id);

    /**
     * 新增巡更计划
     * @param gtpsPatrollingPlan
     */
    void insert(GtpsPatrollingPlanDO gtpsPatrollingPlan);

    /**
     * 更新巡更计划
     * @param gtpsPatrollingPlan
     */
    void update(GtpsPatrollingPlanDO gtpsPatrollingPlan);

    /**
     * 删除巡更计划
     * @param ids
     */
    void delete(String ids);

    void insertPlanTime(GtpsPatrollingPlanTimeDO gtpsPatrollingPlanTime, String planId);
    void insertPerson(GtpsPatrollingPersonDO gtpsPatrollingPerson, String planId);
    /**
     * 同步最近90天巡更结果
     */
    void saveResult();
    void savePlan();
    void saveRoute();
}
