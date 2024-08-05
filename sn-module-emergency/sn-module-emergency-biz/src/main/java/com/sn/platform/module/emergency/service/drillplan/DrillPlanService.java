package com.sn.platform.module.emergency.service.drillplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.*;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 应急演练计划管理 Service 接口
 *
 * @author 广西文船
 */
public interface DrillPlanService {

    /**
     * 创建应急演练计划管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrillPlan(@Valid DrillPlanCreateReqVO createReqVO);

    /**
     * 更新应急演练计划管理
     *
     * @param updateReqVO 更新信息
     */
    void updateDrillPlan(@Valid DrillPlanUpdateReqVO updateReqVO) ;

    /**
     * 删除应急演练计划管理
     *
     * @param id 编号
     */
    void deleteDrillPlan(Long id);

    /**
    * 批量删除应急演练计划管理
    * @param ids ids
    */
    void deleteBatchDrillPlan(Set<Long> ids);

    /**
     * 获得应急演练计划管理
     *
     * @param id 编号
     * @return 应急演练计划管理
     */
    DrillPlanDO getDrillPlan(Long id);

    /**
     * 获得应急演练计划管理列表
     *
     * @param ids 编号
     * @return 应急演练计划管理列表
     */
    List<DrillPlanDO> getDrillPlanList(Collection<Long> ids);

    /**
     * 获得应急演练计划管理分页
     *
     * @param pageReqVO 分页查询
     * @return 应急演练计划管理分页
     */
    PageResult<DrillPlanDO> getDrillPlanPage(DrillPlanPageReqVO pageReqVO);

    /**
     * 获得应急演练计划管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急演练计划管理列表
     */
    List<DrillPlanDO> getDrillPlanList(DrillPlanExportReqVO exportReqVO);

    /**
     * 获得应急演练计划首页统计
     * @param pageVO
     * @return
     */
    DrillPlanCountRespVO getDrillPlanInfo(DrillPlanExportReqVO pageVO);
}
