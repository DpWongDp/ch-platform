package com.sn.platform.module.building.service.patrolplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplan.PatrolPlanDO;
import jakarta.validation.Valid;

/**
 * 资产巡更计划 Service 接口
 *
 * @author 顺德农商行
 */
public interface PatrolPlanService {

    /**
     * 创建资产巡更计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolPlan(@Valid PatrolPlanSaveReqVO createReqVO);

    /**
     * 创建资产巡更计划-关联资产
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolPlanAndProperty(PatrolPlanSaveReqVO createReqVO);

    /**
     * 更新资产巡更计划
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolPlan(@Valid PatrolPlanSaveReqVO updateReqVO);

    /**
     * 删除资产巡更计划
     *
     * @param id 编号
     */
    void deletePatrolPlan(Long id);

    /**
     * 获得资产巡更计划
     *
     * @param id 编号
     * @return 资产巡更计划
     */
    PatrolPlanDO getPatrolPlan(Long id);

    /**
     * 获得资产巡更计划分页
     *
     * @param pageReqVO 分页查询
     * @return 资产巡更计划分页
     */
    PageResult<PatrolPlanDO> getPatrolPlanPage(PatrolPlanPageReqVO pageReqVO);

    /**
     * 修改资产巡更计划-状态
     */
    void updatePatrolPlanStatus(Long id, Long status);

    // 创建巡更工单
    void createPatrolOrder();

    // 将巡更工单未开始-待处理
    void updatePatrolOrderStatus();

    // 将巡更工单未开始-待处理
    void updatePatrolNoPlanTest();

    // 将巡更工单超时已失效
    void timeoutTest();
}