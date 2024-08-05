package com.sn.platform.module.maintenance.service.patrolplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检计划 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolPlanService {

    /**
     * 创建巡检计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolPlan(@Valid PatrolPlanCreateReqVO createReqVO);

    /**
     * 更新巡检计划
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolPlan(@Valid PatrolPlanUpdateReqVO updateReqVO);

    /**
     * 删除巡检计划
     *
     * @param id 编号
     */
    void deletePatrolPlan(Long id);

    /**
    * 批量删除巡检计划
    * @param ids ids
    */
    void deleteBatchPatrolPlan(Set<Long> ids);

    /**
     * 获得巡检计划
     *
     * @param id 编号
     * @return 巡检计划
     */
    PatrolPlanDO getPatrolPlan(Long id);

    /**
     * 获得巡检计划列表
     *
     * @param ids 编号
     * @return 巡检计划列表
     */
    List<PatrolPlanDO> getPatrolPlanList(Collection<Long> ids);

    /**
     * 获得巡检计划分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检计划分页
     */
    PageResult<PatrolPlanDO> getPatrolPlanPage(PatrolPlanPageReqVO pageReqVO);

    /**
     * 获得巡检计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检计划列表
     */
    List<PatrolPlanDO> getPatrolPlanList(PatrolPlanExportReqVO exportReqVO);
    /**
     * 更新巡检计划
     *
     * @param
     */
    void updateStatusById(Integer status,Long id);

    /**
     * 更新巡检计划超时状态
     */
    public void updateStatus();
}
